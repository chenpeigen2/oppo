package com.oplus.systemui.keyguard.frontcamera;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.Looper;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView;
import com.oplus.systemui.keyguard.frontcamera.view.BoldFrontCameraAnimView;
import com.oplus.systemui.keyguard.frontcamera.view.FrontCameraDoublePinholeAnimView;
import com.oplus.systemui.keyguard.frontcamera.view.FrontCameraPinholeAnimView;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.notification.aon.AonAuthManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FrontCameraAnimController {
    public static volatile FrontCameraAnimController sInstance;
    public final String mAttentionPackage;
    public final Context mContext;
    public final Handler mMainHandler = new Handler(Looper.getMainLooper());
    public FrontCameraAnimController$$ExternalSyntheticLambda0 mShowRunnable;
    public WeakReference mWeakAnimView;
    public final Handler mWorkHandler;

    public FrontCameraAnimController(Context context) {
        this.mAttentionPackage = null;
        this.mContext = context;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            this.mAttentionPackage = packageManager.getAttentionServicePackageName();
        }
        this.mWorkHandler = new Handler(OplusThreadFactoryImpl.INSTANCE.buildNewThread("Pinhole Animation SurfaceView WorkThread", -8).getLooper());
    }

    public static String getFrontCameraCategory() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return (KeyguardFeatureOption.isSupportPinholeFrontCameraAnim() || KeyguardFeatureOption.isSupportDoublePinholeFrontCameraAnim()) ? "oplusBrEx@oplus.intent.action.camerastate@EXTRA=frontCamera#boolean#true" : "";
    }

    public static FrontCameraAnimController getInstance(Context context) {
        if (sInstance == null) {
            synchronized (FrontCameraAnimController.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FrontCameraAnimController(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static String getNewAnimAction() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return (KeyguardFeatureOption.isSupportPinholeFrontCameraAnim() || KeyguardFeatureOption.isSupportDoublePinholeFrontCameraAnim()) ? "oplus.intent.action.camerastate" : "";
    }

    public static String getStartAnimAction() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportMotorHardware()) {
            return "oplus.intent.action.MOTOR_UPING";
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        return (KeyguardFeatureOption.isSupportPinholeFrontCameraAnim() || KeyguardFeatureOption.isSupportDoublePinholeFrontCameraAnim()) ? "oplus.intent.action.start.PINHOLE" : "";
    }

    public static String getStopAnimAction() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return (KeyguardFeatureOption.isSupportPinholeFrontCameraAnim() || KeyguardFeatureOption.isSupportDoublePinholeFrontCameraAnim()) ? "oplus.intent.action.stop.PINHOLE" : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isSupportFrontCameraAnim() {
        /*
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportMotorHardware()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L16
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isNotUseCameraMotorUpAnimation
            if (r0 == 0) goto L2a
        L16:
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportPinholeFrontCameraAnim()
            if (r0 != 0) goto L2a
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportDoublePinholeFrontCameraAnim()
            if (r0 == 0) goto L28
            goto L2a
        L28:
            r0 = r2
            goto L2b
        L2a:
            r0 = r1
        L2b:
            com.oplusos.systemui.common.feature.FlavorOneFeatureOption r3 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.isFlavorOneDevice()
            if (r3 == 0) goto L45
            if (r0 == 0) goto L44
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isRmScreenHoleNotchSupport()
            if (r0 != 0) goto L44
            return r1
        L44:
            return r2
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.frontcamera.FrontCameraAnimController.isSupportFrontCameraAnim():boolean");
    }

    public Handler getWorkHandler() {
        return this.mWorkHandler;
    }

    public final void showFrontCameraAnim(String str) {
        BaseFrontCameraAnimView frontCameraDoublePinholeAnimView;
        BaseFrontCameraAnimView baseFrontCameraAnimView;
        AonAuthManager aonAuthManager;
        if (!isSupportFrontCameraAnim() || "com.oplus.engineercamera".equals(str)) {
            return;
        }
        if (str != null && !str.isEmpty()) {
            KeyguardStateController keyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLightOs() && str.startsWith("client.pid") && ((KeyguardStateControllerImpl) keyguardStateController).mShowing && !((KeyguardStateControllerImpl) keyguardStateController).mOccluded) {
                KgdLogUtil.i("FrontCameraAnimController", "lightOs, client.pid, return");
                return;
            }
        }
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isHardwareAonEnable() && NotificationFeatureOption.isSoftwareAonSubCamEnable() && (aonAuthManager = (AonAuthManager) DependencyEx.sDependency.getDependency(AonAuthManager.class)) != null && aonAuthManager.getCameraOpening()) {
            KgdLogUtil.i("FrontCameraAnimController", "aon camera is opening return");
            return;
        }
        KgdLogUtil.i("FrontCameraAnimController", "showFrontCameraAnim");
        WeakReference weakReference = this.mWeakAnimView;
        if (weakReference != null && (baseFrontCameraAnimView = (BaseFrontCameraAnimView) weakReference.get()) != null) {
            if (baseFrontCameraAnimView.isAttachedToWindow()) {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isSupportMotorHardware()) {
                    return;
                }
            }
            KgdLogUtil.i("FrontCameraAnimController", "showFrontCameraAnim, anim view not null and stop");
            baseFrontCameraAnimView.stopAnimation(true);
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportPinholeFrontCameraAnim()) {
            StringBuilder sb = new StringBuilder("isHideScreenHoleBorder: ");
            StatusBarFeatureOption.INSTANCE.getClass();
            sb.append(StatusBarFeatureOption.isHideScreenHoleBorder);
            KgdLogUtil.i("FrontCameraAnimController", sb.toString());
            if (!KeyguardFeatureOption.isBoldPinholeFrontCamera() || "android".equals(str) || StatusBarFeatureOption.isHideScreenHoleBorder) {
                frontCameraDoublePinholeAnimView = new FrontCameraPinholeAnimView(this.mContext);
            } else {
                Context context = this.mContext;
                FrontCameraPinholeAnimView frontCameraPinholeAnimView = new FrontCameraPinholeAnimView(this.mContext, false);
                frontCameraPinholeAnimView.mAnnulusRadius = 9.0f;
                frontCameraPinholeAnimView.mMatrix = new Matrix();
                frontCameraDoublePinholeAnimView = new BoldFrontCameraAnimView(context, frontCameraPinholeAnimView);
            }
        } else {
            frontCameraDoublePinholeAnimView = KeyguardFeatureOption.isSupportDoublePinholeFrontCameraAnim() ? (!KeyguardFeatureOption.isBoldPinholeFrontCamera() || "android".equals(str)) ? new FrontCameraDoublePinholeAnimView(this.mContext) : new BoldFrontCameraAnimView(this.mContext, new FrontCameraDoublePinholeAnimView(this.mContext, false)) : null;
        }
        if (frontCameraDoublePinholeAnimView != null) {
            this.mMainHandler.removeCallbacks(this.mShowRunnable);
            int foldMode = SystemFoldModeObserver.Companion.getInstance().getFoldMode();
            frontCameraDoublePinholeAnimView.initView(this.mContext);
            frontCameraDoublePinholeAnimView.setFoldMode(foldMode);
            this.mWeakAnimView = new WeakReference(frontCameraDoublePinholeAnimView);
            FrontCameraAnimController$$ExternalSyntheticLambda0 frontCameraAnimController$$ExternalSyntheticLambda0 = new FrontCameraAnimController$$ExternalSyntheticLambda0();
            frontCameraAnimController$$ExternalSyntheticLambda0.f$0 = frontCameraDoublePinholeAnimView;
            VarHandle.storeStoreFence();
            this.mShowRunnable = frontCameraAnimController$$ExternalSyntheticLambda0;
            boolean z = AodData.getInstance(this.mContext).mAodIsInShow;
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("showFrontCameraAnim: needDelay= ", "FrontCameraAnimController", z);
            this.mMainHandler.postDelayed(this.mShowRunnable, z ? 200L : 0L);
        }
    }
}
