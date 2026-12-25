package com.oplus.systemui.keyguard;

import android.animation.ValueAnimator;
import android.hardware.camera2.IOplusCameraManager;
import android.hardware.camera2.OplusCameraManager;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$preNotifyCamera$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ KeyguardAffordanceHelper$preNotifyCamera$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OplusCameraManager oplusCameraManager;
        switch (this.$r8$classId) {
            case 0:
                boolean zIsCameraTargetedView = ((KeyguardAffordanceHelper) this.this$0).isCameraTargetedView();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("preNotifyCamera isCameraTargetedView: ", "KeyguardAffordanceHelper-->", "SystemUi--Keyguard", zIsCameraTargetedView);
                }
                if (((KeyguardAffordanceHelper) this.this$0).isCameraTargetedView() && (oplusCameraManager = OplusCameraManager.getInstance()) != null) {
                    oplusCameraManager.sendOplusExtCamCmd(((KeyguardAffordanceHelper) this.this$0).context, IOplusCameraManager.Cmd.CMD_PRE_OPEN, (int[]) null);
                    break;
                }
                break;
            case 1:
                ((KeyguardAffordanceHelper) this.this$0).cancelSurfaceFadeOut();
                ValueAnimator valueAnimator = ((KeyguardAffordanceHelper) this.this$0).showAlphaAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ((KeyguardAffordanceHelper) this.this$0).showAlphaAnimator = null;
                break;
            case 2:
                KeyguardAffordanceHelper keyguardAffordanceHelper = (KeyguardAffordanceHelper) this.this$0;
                if (keyguardAffordanceHelper.isActiveQuickAffordanceSession(keyguardAffordanceHelper.activeQuickAffordanceSessionId, null)) {
                    KeyguardAffordanceHelper keyguardAffordanceHelper2 = (KeyguardAffordanceHelper) this.this$0;
                    if (!keyguardAffordanceHelper2.isTouching) {
                        keyguardAffordanceHelper2.showOriginalTargetView(true);
                        break;
                    }
                }
                break;
            case 3:
                COUISpringAnimation cOUISpringAnimation = ((KeyguardAffordanceHelper) this.this$0).launchBlurRatioSpring;
                if (cOUISpringAnimation != null) {
                    cOUISpringAnimation.cancel();
                }
                ((KeyguardAffordanceHelper) this.this$0).launchBlurRatioSpring = null;
                break;
            case 4:
                ((KeyguardAffordanceHelper) this.this$0).mTargetedView = null;
                KeyguardAffordanceHelper.Callback callback = ((KeyguardAffordanceHelper) this.this$0).callback;
                if (callback != null) {
                    ((OplusKeyguardBottomAreaController.InnerKeyguardAffordanceCallback) callback).reset();
                    break;
                }
                break;
            case 5:
                ((KeyguardAffordanceHelper) this.this$0).hideOriginalTargetView();
                break;
            default:
                SurfaceControlViewHost.SurfacePackage surfacePackage = ((SurfaceControlViewHost) this.this$0).getSurfacePackage();
                SurfaceControl surfaceControl = surfacePackage != null ? surfacePackage.getSurfaceControl() : null;
                if (surfaceControl != null && surfaceControl.isValid()) {
                    new SurfaceControl.Transaction().hide(surfaceControl).remove(surfaceControl).apply();
                }
                ((SurfaceControlViewHost) this.this$0).release();
                break;
        }
    }
}
