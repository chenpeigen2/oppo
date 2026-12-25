package com.android.systemui.statusbar.phone;

import androidx.core.animation.Animator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnStart$1 implements Animator.AnimatorListener {
    public /* synthetic */ Runnable $runnableWhenAnimationStart$inlined;

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Runnable runnable = this.$runnableWhenAnimationStart$inlined;
        if (runnable != null) {
            runnable.run();
        }
    }
}
