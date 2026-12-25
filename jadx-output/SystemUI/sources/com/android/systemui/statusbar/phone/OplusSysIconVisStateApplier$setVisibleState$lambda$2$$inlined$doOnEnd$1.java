package com.android.systemui.statusbar.phone;

import androidx.core.animation.Animator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ Runnable $runnableWhenAnimationEnd$inlined;
    public /* synthetic */ OplusSysIconVisStateApplier this$0;

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable = this.$runnableWhenAnimationEnd$inlined;
        if (runnable != null) {
            runnable.run();
        }
        this.this$0.iconAppearAnimator = null;
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
