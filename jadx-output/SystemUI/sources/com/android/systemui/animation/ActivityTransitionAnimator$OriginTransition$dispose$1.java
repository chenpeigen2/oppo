package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActivityTransitionAnimator$OriginTransition$dispose$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityTransitionAnimator.OriginTransition this$0;

    public /* synthetic */ ActivityTransitionAnimator$OriginTransition$dispose$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.this$0.cleanUp;
                if (function0 != null) {
                    function0.invoke();
                }
                if (!this.this$0.isLongLived) {
                    this.this$0.setCreateController(null);
                }
                this.this$0.delegate = null;
                this.this$0.cancelled = false;
                this.this$0.timedOut = false;
                break;
            case 1:
                this.this$0.cancelled = true;
                ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate = this.this$0.delegate;
                if (transitionAnimationDelegate != null) {
                    transitionAnimationDelegate.onAnimationCancelled();
                    break;
                }
                break;
            case 2:
                this.this$0.onAnimationTimedOut();
                break;
            default:
                this.this$0.cancelled = true;
                ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate2 = this.this$0.delegate;
                if (transitionAnimationDelegate2 != null) {
                    transitionAnimationDelegate2.onAnimationCancelled();
                    break;
                }
                break;
        }
    }
}
