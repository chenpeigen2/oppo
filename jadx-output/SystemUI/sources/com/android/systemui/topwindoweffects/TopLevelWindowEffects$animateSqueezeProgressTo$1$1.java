package com.android.systemui.topwindoweffects;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TopLevelWindowEffects$animateSqueezeProgressTo$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ TopLevelWindowEffects this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        this.this$0.setSqueezeProgress(((Float) this.$this_apply.getAnimatedValue()).floatValue());
    }
}
