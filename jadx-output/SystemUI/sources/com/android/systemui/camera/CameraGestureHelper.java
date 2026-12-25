package com.android.systemui.camera;

import android.app.ActivityManager;
import android.app.IActivityTaskManager;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Messenger;
import android.os.UserHandle;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.camera.domain.interactor.CameraNotifyWarmUpInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.ActivityManagerKt;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CameraGestureHelper {
    public static final Companion Companion = new Companion();
    public static final String START_EXTRA_KEY = "StartFromKeyguard";
    public static final String TAG = "CameraGestureHelper";
    private final String TAG$1 = TAG;
    private final ActivityIntentHelper activityIntentHelper;
    private final ActivityManager activityManager;
    private final ActivityStarter activityStarter;
    private final IActivityTaskManager activityTaskManager;
    private final Handler bgHandler;
    private final CameraIntentsWrapper cameraIntents;
    private final CameraNotifyWarmUpInteractor cameraNotifyWarmUpInteractor;
    private final CentralSurfaces centralSurfaces;
    private final ContentResolver contentResolver;
    private final Context context;
    private final DevicePolicyManager devicePolicyManager;
    private final DisplayTracker displayTracker;
    private final KeyguardStateController keyguardStateController;
    private final Lazy keyguardViewMediator;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    public boolean mPrewarmBound;
    private final ServiceConnection mPrewarmConnection;
    private Messenger mPrewarmMessenger;
    private final CameraGestureHelper$packageChangedReceiver$1 packageChangedReceiver;
    private final PackageManager packageManager;
    private volatile String resolvedInsecureCameraPackage;
    private volatile String resolvedSecureCameraPackage;
    private final SelectedUserInteractor selectedUserInteractor;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final Executor uiExecutor;
    private final CameraGestureHelper$userChangedCallback$1 userChangedCallback;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.camera.CameraGestureHelper$launchCamera$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $runnable;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((CameraGestureHelper$launchCamera$runnable$1) this.$runnable).run();
                    break;
                default:
                    ((CameraGestureHelper) this.$runnable).updateResolvedCameraPackages();
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.content.BroadcastReceiver, com.android.systemui.camera.CameraGestureHelper$packageChangedReceiver$1] */
    public CameraGestureHelper(Context context, CentralSurfaces centralSurfaces, KeyguardStateController keyguardStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, PackageManager packageManager, ActivityManager activityManager, ActivityStarter activityStarter, ActivityIntentHelper activityIntentHelper, IActivityTaskManager iActivityTaskManager, CameraIntentsWrapper cameraIntentsWrapper, CameraNotifyWarmUpInteractor cameraNotifyWarmUpInteractor, ContentResolver contentResolver, Executor executor, SelectedUserInteractor selectedUserInteractor, DevicePolicyManager devicePolicyManager, NotificationLockscreenUserManager notificationLockscreenUserManager, DisplayTracker displayTracker, UserTracker userTracker, Handler handler, Lazy lazy) {
        this.context = context;
        this.centralSurfaces = centralSurfaces;
        this.keyguardStateController = keyguardStateController;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.packageManager = packageManager;
        this.activityManager = activityManager;
        this.activityStarter = activityStarter;
        this.activityIntentHelper = activityIntentHelper;
        this.activityTaskManager = iActivityTaskManager;
        this.cameraIntents = cameraIntentsWrapper;
        this.cameraNotifyWarmUpInteractor = cameraNotifyWarmUpInteractor;
        this.contentResolver = contentResolver;
        this.uiExecutor = executor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.devicePolicyManager = devicePolicyManager;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.displayTracker = displayTracker;
        this.userTracker = userTracker;
        this.bgHandler = handler;
        this.keyguardViewMediator = lazy;
        CameraGestureHelper$mPrewarmConnection$1 cameraGestureHelper$mPrewarmConnection$1 = new CameraGestureHelper$mPrewarmConnection$1();
        cameraGestureHelper$mPrewarmConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPrewarmConnection = cameraGestureHelper$mPrewarmConnection$1;
        ?? r3 = new BroadcastReceiver() { // from class: com.android.systemui.camera.CameraGestureHelper$packageChangedReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent == null) {
                    return;
                }
                Handler handler2 = this.this$0.bgHandler;
                CameraGestureHelper cameraGestureHelper = this.this$0;
                CameraGestureHelper$launchCamera$runnable$1 cameraGestureHelper$launchCamera$runnable$1 = new CameraGestureHelper$launchCamera$runnable$1(1);
                cameraGestureHelper$launchCamera$runnable$1.this$0 = cameraGestureHelper;
                cameraGestureHelper$launchCamera$runnable$1.$intent = intent;
                VarHandle.storeStoreFence();
                handler2.post(cameraGestureHelper$launchCamera$runnable$1);
            }
        };
        this.packageChangedReceiver = r3;
        CameraGestureHelper$userChangedCallback$1 cameraGestureHelper$userChangedCallback$1 = new CameraGestureHelper$userChangedCallback$1();
        cameraGestureHelper$userChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userChangedCallback = cameraGestureHelper$userChangedCallback$1;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        context.registerReceiver(r3, intentFilter, 2);
        CameraGestureHelper$registerCameraAvailabilityObservers$1 cameraGestureHelper$registerCameraAvailabilityObservers$1 = new CameraGestureHelper$registerCameraAvailabilityObservers$1();
        cameraGestureHelper$registerCameraAvailabilityObservers$1.this$0 = this;
        VarHandle.storeStoreFence();
        userTracker.addCallback(cameraGestureHelper$userChangedCallback$1, cameraGestureHelper$registerCameraAvailabilityObservers$1);
        updateResolvedCameraPackages();
    }

    public static final void access$handlePackageChanged(CameraGestureHelper cameraGestureHelper, Intent intent) {
        String schemeSpecificPart;
        Uri data = intent.getData();
        boolean zAreEqual = false;
        if (data != null && (schemeSpecificPart = data.getSchemeSpecificPart()) != null) {
            String str = cameraGestureHelper.resolvedSecureCameraPackage;
            String str2 = cameraGestureHelper.resolvedInsecureCameraPackage;
            if (schemeSpecificPart.equals(str) || schemeSpecificPart.equals(str2) || schemeSpecificPart.equals(CameraIntents.Companion.getOverrideCameraPackage(cameraGestureHelper.context, cameraGestureHelper.selectedUserInteractor.getSelectedUserId()))) {
                zAreEqual = true;
            } else if (str == null && str2 == null) {
                zAreEqual = Intrinsics.areEqual(intent.getAction(), "android.intent.action.PACKAGE_ADDED");
            }
        }
        if (zAreEqual) {
            cameraGestureHelper.updateResolvedCameraPackages();
            return;
        }
        String str3 = cameraGestureHelper.TAG$1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
            String action = intent.getAction();
            Uri data2 = intent.getData();
            sbM16m.append("ignore package broadcast: action=" + action + " package=" + (data2 != null ? data2.getSchemeSpecificPart() : null));
            Log.d("SystemUi--Keyguard", sbM16m.toString());
        }
    }

    private final String getResolvedCameraPackage() {
        return CameraIntents.Companion.isSecureCameraIntent(getStartCameraIntent()) ? this.resolvedSecureCameraPackage : this.resolvedInsecureCameraPackage;
    }

    public final boolean canCameraGestureBeLaunched(int i) {
        if (this.devicePolicyManager.getCameraDisabled(null, this.lockscreenUserManager.getCurrentUserId()) || (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing && this.statusBarKeyguardViewManager.isSecure() && (this.devicePolicyManager.getKeyguardDisabledFeatures(null, this.lockscreenUserManager.getCurrentUserId()) & 2) != 0)) {
            String str = this.TAG$1;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->canCameraGestureBeLaunched isCameraAllowedByAdmin", "SystemUi--Keyguard");
                return false;
            }
        } else {
            if (this.statusBarKeyguardViewManager.needsFullscreenBouncer()) {
                Log.i(this.TAG$1, "Cannot launch camera when SIM bouncer is needed");
                return false;
            }
            String resolvedCameraPackage = getResolvedCameraPackage();
            if (resolvedCameraPackage == null) {
                updateResolvedCameraPackages();
                resolvedCameraPackage = getResolvedCameraPackage();
            }
            String str2 = this.TAG$1;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                sbM16m.append("canCameraGestureBeLaunched resolvedPackage = " + ((Object) resolvedCameraPackage));
                Log.d("SystemUi--Keyguard", sbM16m.toString());
            }
            if (resolvedCameraPackage != null && (i != 0 || !ActivityManagerKt.INSTANCE.isInForeground(this.activityManager, resolvedCameraPackage))) {
                return true;
            }
        }
        return false;
    }

    public final Intent getStartCameraIntent() {
        int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
        return (keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mSecure && !keyguardStateControllerImpl.mCanDismissLockScreen) ? this.cameraIntents.getSecureCameraIntent(selectedUserId) : this.cameraIntents.getInsecureCameraIntent(selectedUserId);
    }

    public final void launchCamera(int i) {
        Intent doubleTapPowerOpAppIntent = this.centralSurfaces.getExt().getDoubleTapPowerOpAppIntent(i, this.selectedUserInteractor.getSelectedUserId());
        if (doubleTapPowerOpAppIntent == null) {
            doubleTapPowerOpAppIntent = getStartCameraIntent();
        }
        doubleTapPowerOpAppIntent.putExtra(CameraIntents.EXTRA_LAUNCH_SOURCE, i);
        if (i == 3) {
            doubleTapPowerOpAppIntent.putExtra("StartFromKeyguard", true);
        }
        int i2 = 0;
        boolean z = this.activityIntentHelper.getTargetActivityInfo(doubleTapPowerOpAppIntent, this.selectedUserInteractor.getSelectedUserId(), false) == null;
        this.cameraNotifyWarmUpInteractor.notifyCameraWarmUp();
        if (!CameraIntents.Companion.isSecureCameraIntent(doubleTapPowerOpAppIntent) || z) {
            boolean z2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen;
            ActivityStarter activityStarter = this.activityStarter;
            if (z2) {
                activityStarter.startActivity(doubleTapPowerOpAppIntent, false);
                return;
            } else {
                activityStarter.startActivity(doubleTapPowerOpAppIntent, true);
                return;
            }
        }
        CameraGestureHelper$launchCamera$runnable$1 cameraGestureHelper$launchCamera$runnable$1 = new CameraGestureHelper$launchCamera$runnable$1(i2);
        cameraGestureHelper$launchCamera$runnable$1.this$0 = this;
        cameraGestureHelper$launchCamera$runnable$1.$intent = doubleTapPowerOpAppIntent;
        VarHandle.storeStoreFence();
        if (ThreadUtils.isMainThread()) {
            cameraGestureHelper$launchCamera$runnable$1.run();
            return;
        }
        Executor executor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.$runnable = cameraGestureHelper$launchCamera$runnable$1;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void onSwipingStarted() {
        Bundle bundle;
        String string;
        ActivityInfo targetActivityInfo = this.activityIntentHelper.getTargetActivityInfo(getStartCameraIntent(), this.selectedUserInteractor.getSelectedUserId(), true);
        if (targetActivityInfo == null || (bundle = targetActivityInfo.metaData) == null || (string = bundle.getString("android.media.still_image_camera_preview_service")) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(targetActivityInfo.packageName, string);
        intent.setAction("android.service.media.CameraPrewarmService.ACTION_PREWARM");
        try {
            if (this.context.bindServiceAsUser(intent, this.mPrewarmConnection, 67108865, new UserHandle(-2))) {
                this.mPrewarmBound = true;
            }
        } catch (SecurityException e) {
            Log.w(this.TAG$1, CursorUtil$$ExternalSyntheticOutline0.m("Unable to bind to prewarm service package=", targetActivityInfo.packageName, " class=", string), e);
        }
    }

    public final void unbindCameraPrewarmService() {
        if (this.mPrewarmBound) {
            this.context.unbindService(this.mPrewarmConnection);
            this.mPrewarmBound = false;
        }
    }

    public final void updateResolvedCameraPackages() {
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
        ResolveInfo resolveInfoResolveActivityAsUser = this.packageManager.resolveActivityAsUser(this.cameraIntents.getSecureCameraIntent(selectedUserId), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, selectedUserId);
        String str = null;
        this.resolvedSecureCameraPackage = (resolveInfoResolveActivityAsUser == null || (activityInfo2 = resolveInfoResolveActivityAsUser.activityInfo) == null) ? null : activityInfo2.packageName;
        ResolveInfo resolveInfoResolveActivityAsUser2 = this.packageManager.resolveActivityAsUser(this.cameraIntents.getInsecureCameraIntent(selectedUserId), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, selectedUserId);
        if (resolveInfoResolveActivityAsUser2 != null && (activityInfo = resolveInfoResolveActivityAsUser2.activityInfo) != null) {
            str = activityInfo.packageName;
        }
        this.resolvedInsecureCameraPackage = str;
        String str2 = this.TAG$1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
            sbM16m.append("updateResolvedCameraPackages secure=" + this.resolvedSecureCameraPackage + " insecure=" + this.resolvedInsecureCameraPackage);
            Log.d("SystemUi--Keyguard", sbM16m.toString());
        }
    }
}
