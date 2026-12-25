package com.android.systemui.keyguard.ui.binder;

import android.widget.ImageView;
import androidx.core.animation.Animator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ ImageView $view$inlined;

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$view$inlined.setTranslationX(0.0f);
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
