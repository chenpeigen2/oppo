package com.android.systemui.biometrics;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.biometrics.BiometricStateListener;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BiometricNotificationService implements CoreStartable {
    public final BiometricNotificationBroadcastReceiver mBroadcastReceiver;
    public final Context mContext;
    public final FaceManager mFaceManager;
    public boolean mFaceNotificationQueued;
    public final BiometricStateListener mFaceStateListener;
    public final FingerprintManager mFingerprintManager;
    public boolean mFingerprintNotificationQueued;
    public final FingerprintReEnrollNotificationImpl mFingerprintReEnrollNotification;
    public boolean mFingerprintReenrollRequired;
    public final BiometricStateListener mFingerprintStateListener;
    public final Handler mHandler;
    public boolean mIsFingerprintReenrollForced;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass1 mKeyguardStateControllerCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public NotificationChannel mNotificationChannel;
    public final NotificationManager mNotificationManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.BiometricNotificationService$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public boolean mIsShowing;
        public /* synthetic */ BiometricNotificationService this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            BiometricNotificationService biometricNotificationService = this.this$0;
            Handler handler = biometricNotificationService.mHandler;
            boolean z = ((KeyguardStateControllerImpl) biometricNotificationService.mKeyguardStateController).mShowing;
            if (z || z == this.mIsShowing) {
                this.mIsShowing = z;
                return;
            }
            this.mIsShowing = z;
            if (Settings.Secure.getIntForUser(biometricNotificationService.mContext.getContentResolver(), "face_unlock_re_enroll", 0, -2) == 1 && !biometricNotificationService.mFaceNotificationQueued) {
                Log.d("BiometricNotificationService", "Face re-enroll notification queued.");
                biometricNotificationService.mFaceNotificationQueued = true;
                String string = biometricNotificationService.mContext.getString(R.string.face_re_enroll_notification_title);
                String string2 = biometricNotificationService.mContext.getString(R.string.biometric_re_enroll_notification_content);
                String string3 = biometricNotificationService.mContext.getString(R.string.face_re_enroll_notification_name);
                BiometricNotificationService$$ExternalSyntheticLambda0 biometricNotificationService$$ExternalSyntheticLambda0 = new BiometricNotificationService$$ExternalSyntheticLambda0(0);
                biometricNotificationService$$ExternalSyntheticLambda0.f$0 = biometricNotificationService;
                biometricNotificationService$$ExternalSyntheticLambda0.f$1 = string;
                biometricNotificationService$$ExternalSyntheticLambda0.f$2 = string2;
                biometricNotificationService$$ExternalSyntheticLambda0.f$3 = string3;
                VarHandle.storeStoreFence();
                handler.postDelayed(biometricNotificationService$$ExternalSyntheticLambda0, 5000L);
            }
            if (!biometricNotificationService.mFingerprintReenrollRequired || biometricNotificationService.mFingerprintNotificationQueued) {
                return;
            }
            biometricNotificationService.mFingerprintReenrollRequired = false;
            Log.d("BiometricNotificationService", "Fingerprint re-enroll notification queued.");
            biometricNotificationService.mFingerprintNotificationQueued = true;
            String string4 = biometricNotificationService.mContext.getString(R.string.fingerprint_re_enroll_notification_title);
            String string5 = biometricNotificationService.mContext.getString(R.string.biometric_re_enroll_notification_content);
            String string6 = biometricNotificationService.mContext.getString(R.string.fingerprint_re_enroll_notification_name);
            BiometricNotificationService$$ExternalSyntheticLambda0 biometricNotificationService$$ExternalSyntheticLambda02 = new BiometricNotificationService$$ExternalSyntheticLambda0(1);
            biometricNotificationService$$ExternalSyntheticLambda02.f$0 = biometricNotificationService;
            biometricNotificationService$$ExternalSyntheticLambda02.f$1 = string4;
            biometricNotificationService$$ExternalSyntheticLambda02.f$2 = string5;
            biometricNotificationService$$ExternalSyntheticLambda02.f$3 = string6;
            VarHandle.storeStoreFence();
            handler.postDelayed(biometricNotificationService$$ExternalSyntheticLambda02, 5000L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.BiometricNotificationService$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ BiometricNotificationService this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
            if (i == 16 && biometricSourceType == BiometricSourceType.FACE) {
                Settings.Secure.putIntForUser(this.this$0.mContext.getContentResolver(), "face_unlock_re_enroll", 1, -2);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
            BiometricNotificationService biometricNotificationService = this.this$0;
            FingerprintReEnrollNotificationImpl fingerprintReEnrollNotificationImpl = biometricNotificationService.mFingerprintReEnrollNotification;
            if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
                fingerprintReEnrollNotificationImpl.getClass();
                if (i == 12 || i == 13) {
                    biometricNotificationService.mFingerprintReenrollRequired = true;
                    fingerprintReEnrollNotificationImpl.getClass();
                    biometricNotificationService.mIsFingerprintReenrollForced = i == 13;
                }
            }
        }
    }

    public BiometricNotificationService(@NonNull Context context, @NonNull KeyguardUpdateMonitor keyguardUpdateMonitor, @NonNull KeyguardStateController keyguardStateController, @NonNull Handler handler, @NonNull NotificationManager notificationManager, @NonNull BiometricNotificationBroadcastReceiver biometricNotificationBroadcastReceiver, @NonNull Optional<FingerprintReEnrollNotificationImpl> optional, @Nullable FingerprintManager fingerprintManager, @Nullable FaceManager faceManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.mIsShowing = true;
        VarHandle.storeStoreFence();
        this.mKeyguardStateControllerCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass2;
        this.mFaceStateListener = new BiometricStateListener() { // from class: com.android.systemui.biometrics.BiometricNotificationService.3
            public void onEnrollmentsChanged(int i, int i2, boolean z) {
                BiometricNotificationService.this.mNotificationManager.cancelAsUser("BiometricNotificationService", 1, UserHandle.CURRENT);
            }
        };
        this.mFingerprintStateListener = new BiometricStateListener() { // from class: com.android.systemui.biometrics.BiometricNotificationService.4
            public void onEnrollmentsChanged(int i, int i2, boolean z) {
                BiometricNotificationService.this.mNotificationManager.cancelAsUser("BiometricNotificationService", 2, UserHandle.CURRENT);
            }
        };
        this.mContext = context;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        this.mHandler = handler;
        this.mNotificationManager = notificationManager;
        this.mBroadcastReceiver = biometricNotificationBroadcastReceiver;
        this.mFingerprintReEnrollNotification = optional.orElse(new FingerprintReEnrollNotificationImpl());
        this.mFingerprintManager = fingerprintManager;
        this.mFaceManager = faceManager;
    }

    public final void showNotification(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, boolean z) {
        if (i == 1) {
            this.mFaceNotificationQueued = false;
        } else if (i == 2) {
            this.mFingerprintNotificationQueued = false;
        }
        if (this.mNotificationManager == null) {
            Log.e("BiometricNotificationService", "Failed to show notification " + str + ". Notification manager is null!");
            return;
        }
        Intent intent = new Intent(str);
        intent.putExtra("is_reenroll_forced", z);
        Context context = this.mContext;
        UserHandle userHandle = UserHandle.CURRENT;
        Notification notificationBuild = new Notification.Builder(this.mContext, "BiometricHiPriNotificationChannel").setCategory("sys").setSmallIcon(android.R.drawable.ic_media_route_connected_dark_21_mtrl).setContentTitle(charSequence).setContentText(charSequence2).setSubText(charSequence3).setContentIntent(PendingIntent.getBroadcastAsUser(context, 0, intent, 201326592, userHandle)).setAutoCancel(true).setLocalOnly(true).setOnlyAlertOnce(true).setVisibility(-1).build();
        this.mNotificationManager.createNotificationChannel(this.mNotificationChannel);
        this.mNotificationManager.notifyAsUser("BiometricNotificationService", i, notificationBuild, userHandle);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardStateControllerCallback);
        this.mNotificationChannel = new NotificationChannel("BiometricHiPriNotificationChannel", " Biometric Unlock", 4);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("fingerprint_action_show_reenroll_dialog");
        intentFilter.addAction("face_action_show_reenroll_dialog");
        ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(this.mBroadcastReceiver, intentFilter, null, null, 2);
        FingerprintManager fingerprintManager = this.mFingerprintManager;
        if (fingerprintManager != null) {
            fingerprintManager.registerBiometricStateListener(this.mFingerprintStateListener);
        }
        FaceManager faceManager = this.mFaceManager;
        if (faceManager != null) {
            faceManager.registerBiometricStateListener(this.mFaceStateListener);
        }
        Settings.Secure.putIntForUser(this.mContext.getContentResolver(), "face_unlock_re_enroll", 0, -2);
    }
}
