package com.oplus.systemui.keyguard.anim.transition;

import com.android.systemui.animation.ActivityTransitionAnimator;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityTransitionAnimator.Controller this$0;

    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KgdLogUtil.i("OplusKgdTransitionAnimationControllerImpl", "onAnimationCancelled by endAnimation");
                ((OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper) this.this$0).remoteRunner.onAnimationCancelled();
                break;
            default:
                KgdLogUtil.i("OplusKgdTransitionAnimationControllerImpl", "onAnimationCancelled by endAnimation");
                ((OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController) this.this$0).remoteRunner.onAnimationCancelled();
                break;
        }
    }
}
