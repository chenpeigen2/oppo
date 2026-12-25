package com.oplus.systemui.keyguard.anim;

import android.animation.Animator;
import android.view.IRemoteAnimationFinishedCallback;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 implements Runnable {
    public /* synthetic */ Object $finishedCallback;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl this$0;

    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = this.this$0;
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = (IRemoteAnimationFinishedCallback) this.$finishedCallback;
                OplusKeyguardAppearAnimControllerImpl.Companion companion = OplusKeyguardAppearAnimControllerImpl.Companion;
                oplusKeyguardAppearAnimControllerImpl.handleAppearAnimationEndInner(iRemoteAnimationFinishedCallback);
                break;
            case 1:
                if (!((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).cancelled) {
                    ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).cancelled = true;
                    Runnable runnable = ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).startTask;
                    boolean z = runnable != null && this.this$0.mainHandler.hasCallbacks(runnable);
                    Runnable runnable2 = ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).startTask;
                    if (runnable2 != null) {
                        this.this$0.mainHandler.removeCallbacks(runnable2);
                    }
                    ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).startTask = null;
                    Runnable runnable3 = ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).endTask;
                    boolean z2 = runnable3 != null && this.this$0.mainHandler.hasCallbacks(runnable3);
                    Runnable runnable4 = ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).endTask;
                    if (runnable4 != null) {
                        this.this$0.mainHandler.removeCallbacks(runnable4);
                    }
                    ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).endTask = null;
                    Animator animator = ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).panoramicAnimator;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusKeyguardAppearAnimControllerImpl-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("PanoramicAodAppearAnimRunner cancel startPending=", " cutPending=", " animatorStarted=", z, z2), animator != null && animator.isStarted());
                    }
                    if (animator != null && animator.isStarted()) {
                        animator.cancel();
                        break;
                    } else if (z || animator == null) {
                        ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).finishCancelledStart();
                        break;
                    }
                }
                break;
            default:
                Animator animator2 = ((OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner) this.$finishedCallback).panoramicAnimator;
                if (animator2 != null && animator2.isRunning()) {
                    SmoothTransitionController.Companion.getInstance(this.this$0.context).setPowerOffUiStateFromRemoteTransition();
                    break;
                }
                break;
        }
    }
}
