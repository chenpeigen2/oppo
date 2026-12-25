package com.oplus.keyguard;

import android.animation.Animator;
import com.oplus.anim.EffectiveAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2 implements Animator.AnimatorListener {
    public /* synthetic */ EffectiveAnimationView $view;
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.$view.setAlpha(1.0f);
        this.this$0.currentAnimator = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.this$0.currentAnimator = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
