package com.android.systemui.volume.dialog.ui.utils;

import android.animation.Animator;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$2$1 implements Animator.AnimatorListener {
    public /* synthetic */ Animator.AnimatorListener $animationListener;
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
        Animator.AnimatorListener animatorListener = this.$animationListener;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
        Animator.AnimatorListener animatorListener = this.$animationListener;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.$animationListener;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Animator.AnimatorListener animatorListener = this.$animationListener;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animator);
        }
    }
}
