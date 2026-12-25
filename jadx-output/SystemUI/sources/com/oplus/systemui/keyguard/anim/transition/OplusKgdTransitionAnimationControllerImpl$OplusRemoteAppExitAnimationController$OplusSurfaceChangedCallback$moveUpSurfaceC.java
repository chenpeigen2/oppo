package com.oplus.systemui.keyguard.anim.transition;

import android.util.Log;
import android.view.Choreographer;
import android.view.SurfaceControl;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdTransitionAnimationControllerImpl$OplusRemoteAppExitAnimationController$OplusSurfaceChangedCallback$moveUpSurfaceCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.OplusSurfaceChangedCallback this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        KeyguardAffordanceHelper keyguardAffordanceHelper;
        OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.OplusSurfaceChangedCallback oplusSurfaceChangedCallback = this.this$0;
        AnimatedSurface window = oplusSurfaceChangedCallback.getWindow();
        SurfaceControl surfaceControl = OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this.getTransitionContainer().getViewRootImpl().getSurfaceControl();
        OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = (OplusKeyguardBottomAreaController) OplusKgdTransitionAnimationControllerImpl.this.bottomAreaController.get();
        SurfaceControl quickAffordanceMirrorSurfaceControl = (oplusKeyguardBottomAreaController == null || (keyguardAffordanceHelper = oplusKeyguardBottomAreaController.getKeyguardAffordanceHelper()) == null) ? null : keyguardAffordanceHelper.getQuickAffordanceMirrorSurfaceControl();
        if (!OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this.needMoveUpSurface || !surfaceControl.isValid()) {
            this.this$0.safePostFrameCallback();
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            transaction.setRelativeLayer(window.leash, surfaceControl, 2);
            if (quickAffordanceMirrorSurfaceControl != null) {
                transaction.show(quickAffordanceMirrorSurfaceControl);
                transaction.reparent(quickAffordanceMirrorSurfaceControl, surfaceControl);
                transaction.setRelativeLayer(quickAffordanceMirrorSurfaceControl, surfaceControl, 1);
            }
            transaction.apply();
            CloseableKt.closeFinally(transaction, null);
            OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this.rtAnimator.hasMoveUpAppSc = true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->moveUpSurface");
            }
            OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController oplusRemoteAppExitAnimationController = OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this;
            oplusRemoteAppExitAnimationController.needMoveUpSurface = false;
            OplusKgdTransitionAnimationControllerImpl.this.restoreImmersiveAfterQuickLaunch("unOccludeMovedUp");
            OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.OplusSurfaceChangedCallback oplusSurfaceChangedCallback2 = OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this.oplusSurfaceChangedCallback;
            if (oplusSurfaceChangedCallback2 != null) {
                OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this.getTransitionContainer().getViewRootImpl().removeSurfaceChangedCallback(oplusSurfaceChangedCallback2);
            }
            OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController.this.oplusSurfaceChangedCallback = null;
        } finally {
        }
    }
}
