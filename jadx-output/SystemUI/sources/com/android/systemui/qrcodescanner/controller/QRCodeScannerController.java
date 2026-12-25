package com.android.systemui.qrcodescanner.controller;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.provider.DeviceConfig;
import android.text.TextUtils;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QRCodeScannerController implements CallbackController {
    public final boolean mConfigEnableLockScreenButton;
    public final Context mContext;
    public final DeviceConfigProxy mDeviceConfigProxy;
    public final Executor mExecutor;
    public boolean mQRCodeScannerEnabled;
    public final SecureSettings mSecureSettings;
    public final UserTracker mUserTracker;
    public final ArrayList mCallbacks = new ArrayList();
    public HashMap mQRCodeScannerPreferenceObserver = new HashMap();
    public QRCodeScannerController$$ExternalSyntheticLambda3 mOnDefaultQRCodeScannerChangedListener = null;
    public UserTracker.Callback mUserChangedListener = null;
    public Intent mIntent = null;
    public String mQRCodeScannerActivity = null;
    public final AtomicInteger mQRCodeScannerPreferenceChangeEvents = new AtomicInteger(0);
    public final AtomicInteger mDefaultQRCodeScannerChangeEvents = new AtomicInteger(0);
    public Boolean mIsCameraAvailable = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qrcodescanner.controller.QRCodeScannerController$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 extends ContentObserver {
        public AnonymousClass1() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Executor executor = QRCodeScannerController.this.mExecutor;
            QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(3);
            qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Callback {
        void onQRCodeScannerActivityChanged();

        default void onQRCodeScannerPreferenceChanged() {
        }
    }

    public QRCodeScannerController(Context context, Executor executor, SecureSettings secureSettings, DeviceConfigProxy deviceConfigProxy, UserTracker userTracker) {
        this.mContext = context;
        this.mExecutor = executor;
        this.mSecureSettings = secureSettings;
        this.mDeviceConfigProxy = deviceConfigProxy;
        this.mUserTracker = userTracker;
        this.mConfigEnableLockScreenButton = context.getResources().getBoolean(R.bool.config_enableQrCodeScannerOnLockScreen);
        QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(0);
        qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
    }

    private String getDefaultScannerActivity() {
        return this.mContext.getResources().getString(R.string.config_secondaryBuiltInDisplayCutout);
    }

    private String getDefaultScannerIntentAction() {
        return this.mContext.getResources().getString(R.string.config_secondaryBuiltInDisplayCutoutRectApproximation);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(Callback callback) {
        if (isCameraAvailable()) {
            synchronized (this.mCallbacks) {
                this.mCallbacks.add(callback);
            }
        }
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    public final boolean isAbleToLaunchScannerActivity() {
        Intent intent = this.mIntent;
        if (intent != null) {
            if (intent.getComponent() == null ? false : !this.mContext.getPackageManager().queryIntentActivities(intent, 819200).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isCameraAvailable() {
        if (this.mIsCameraAvailable == null) {
            this.mIsCameraAvailable = Boolean.valueOf(this.mContext.getPackageManager().hasSystemFeature("android.hardware.camera"));
        }
        return this.mIsCameraAvailable.booleanValue();
    }

    public final void registerQRCodePreferenceObserver() {
        if (this.mConfigEnableLockScreenButton) {
            int userId = this.mUserTracker.getUserId();
            if (this.mQRCodeScannerPreferenceObserver.getOrDefault(Integer.valueOf(userId), null) != null) {
                return;
            }
            Executor executor = this.mExecutor;
            QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(1);
            qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
            this.mQRCodeScannerPreferenceObserver.put(Integer.valueOf(userId), new AnonymousClass1());
            SecureSettings secureSettings = this.mSecureSettings;
            secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor("lock_screen_show_qr_code_scanner"), false, (ContentObserver) this.mQRCodeScannerPreferenceObserver.get(Integer.valueOf(userId)), userId);
        }
    }

    public final void registerQRCodeScannerChangeObservers(int... iArr) {
        if (isCameraAvailable()) {
            for (int i : iArr) {
                if (i == 0) {
                    this.mDefaultQRCodeScannerChangeEvents.incrementAndGet();
                    if (this.mOnDefaultQRCodeScannerChangedListener == null) {
                        Executor executor = this.mExecutor;
                        QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(2);
                        qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
                        QRCodeScannerController$$ExternalSyntheticLambda3 qRCodeScannerController$$ExternalSyntheticLambda3 = new QRCodeScannerController$$ExternalSyntheticLambda3();
                        qRCodeScannerController$$ExternalSyntheticLambda3.f$0 = this;
                        VarHandle.storeStoreFence();
                        this.mOnDefaultQRCodeScannerChangedListener = qRCodeScannerController$$ExternalSyntheticLambda3;
                        Executor executor2 = this.mExecutor;
                        this.mDeviceConfigProxy.getClass();
                        DeviceConfig.addOnPropertiesChangedListener("systemui", executor2, qRCodeScannerController$$ExternalSyntheticLambda3);
                    }
                } else if (i != 1) {
                    WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Unrecognised event: ", "QRCodeScannerController");
                } else {
                    this.mQRCodeScannerPreferenceChangeEvents.incrementAndGet();
                    registerQRCodePreferenceObserver();
                    if (this.mUserChangedListener == null) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.this$0 = this;
                        VarHandle.storeStoreFence();
                        this.mUserChangedListener = anonymousClass2;
                        this.mUserTracker.addCallback(anonymousClass2, this.mExecutor);
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(Callback callback) {
        if (isCameraAvailable()) {
            synchronized (this.mCallbacks) {
                this.mCallbacks.remove(callback);
            }
        }
    }

    public final void unregisterQRCodeScannerChangeObservers(int... iArr) {
        if (isCameraAvailable()) {
            for (int i : iArr) {
                if (i != 0) {
                    if (i != 1) {
                        WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Unrecognised event: ", "QRCodeScannerController");
                    } else {
                        UserTracker userTracker = this.mUserTracker;
                        if (userTracker != null && this.mQRCodeScannerPreferenceChangeEvents.decrementAndGet() == 0) {
                            if (this.mConfigEnableLockScreenButton) {
                                HashMap map = this.mQRCodeScannerPreferenceObserver;
                                QRCodeScannerController$$ExternalSyntheticLambda4 qRCodeScannerController$$ExternalSyntheticLambda4 = new QRCodeScannerController$$ExternalSyntheticLambda4();
                                qRCodeScannerController$$ExternalSyntheticLambda4.f$0 = this;
                                VarHandle.storeStoreFence();
                                map.forEach(qRCodeScannerController$$ExternalSyntheticLambda4);
                                this.mQRCodeScannerPreferenceObserver = new HashMap();
                                this.mSecureSettings.putStringForUser("show_qr_code_scanner_setting", "", userTracker.getUserId());
                            }
                            userTracker.removeCallback(this.mUserChangedListener);
                            this.mUserChangedListener = null;
                            this.mQRCodeScannerEnabled = false;
                        }
                    }
                } else if (this.mOnDefaultQRCodeScannerChangedListener != null && this.mDefaultQRCodeScannerChangeEvents.decrementAndGet() == 0) {
                    QRCodeScannerController$$ExternalSyntheticLambda3 qRCodeScannerController$$ExternalSyntheticLambda3 = this.mOnDefaultQRCodeScannerChangedListener;
                    this.mDeviceConfigProxy.getClass();
                    DeviceConfig.removeOnPropertiesChangedListener(qRCodeScannerController$$ExternalSyntheticLambda3);
                    this.mOnDefaultQRCodeScannerChangedListener = null;
                }
            }
        }
    }

    public final void updateQRCodeScannerActivityDetails() {
        ArrayList arrayList;
        this.mDeviceConfigProxy.getClass();
        String string = DeviceConfig.getString("systemui", "default_qr_code_scanner", "");
        this.mDeviceConfigProxy.getClass();
        String string2 = DeviceConfig.getString("systemui", "default_qr_code_scanner_intent_action", "");
        if (Objects.equals(string, "")) {
            string = getDefaultScannerActivity();
            string2 = getDefaultScannerIntentAction();
        }
        String str = this.mQRCodeScannerActivity;
        Intent intent = new Intent();
        if (string != null) {
            intent.setComponent(ComponentName.unflattenFromString(string));
            intent.addFlags(335544320);
            if (!TextUtils.isEmpty(string2)) {
                intent.setAction(string2);
            }
        }
        if (intent.getComponent() == null ? false : !this.mContext.getPackageManager().queryIntentActivities(intent, 537698816).isEmpty()) {
            this.mQRCodeScannerActivity = string;
            this.mIntent = intent;
        } else {
            this.mQRCodeScannerActivity = null;
            this.mIntent = null;
        }
        if (Objects.equals(this.mQRCodeScannerActivity, str)) {
            return;
        }
        synchronized (this.mCallbacks) {
            arrayList = (ArrayList) this.mCallbacks.clone();
        }
        arrayList.forEach(new QRCodeScannerController$$ExternalSyntheticLambda5(0));
    }

    public final void updateQRCodeScannerPreferenceDetails(boolean z) {
        ArrayList arrayList;
        if (this.mConfigEnableLockScreenButton) {
            boolean z2 = this.mQRCodeScannerEnabled;
            this.mQRCodeScannerEnabled = this.mSecureSettings.getIntForUser("lock_screen_show_qr_code_scanner", 0, this.mUserTracker.getUserId()) != 0;
            if (z) {
                this.mSecureSettings.putStringForUser("show_qr_code_scanner_setting", this.mQRCodeScannerActivity, this.mUserTracker.getUserId());
            }
            if (Boolean.valueOf(this.mQRCodeScannerEnabled).equals(Boolean.valueOf(z2))) {
                return;
            }
            synchronized (this.mCallbacks) {
                arrayList = (ArrayList) this.mCallbacks.clone();
            }
            arrayList.forEach(new QRCodeScannerController$$ExternalSyntheticLambda5(1));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qrcodescanner.controller.QRCodeScannerController$2, reason: invalid class name */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ QRCodeScannerController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            QRCodeScannerController qRCodeScannerController = this.this$0;
            qRCodeScannerController.registerQRCodePreferenceObserver();
            qRCodeScannerController.updateQRCodeScannerPreferenceDetails(true);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
