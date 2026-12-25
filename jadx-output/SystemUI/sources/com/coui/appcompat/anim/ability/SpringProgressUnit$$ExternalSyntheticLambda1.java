package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SpringProgressUnit$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ SpringProgressUnit f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        SpringProgressUnit springProgressUnit = this.f$0;
        COUISpringAnimation cOUISpringAnimation = springProgressUnit.mTransitionSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = springProgressUnit.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.unScheduleAnimation(cOUISpringAnimation);
        }
        if (!z) {
            springProgressUnit.setAnimating(false);
        }
        OnAnimationEndListener onAnimationEndListener = springProgressUnit.mAnimationEndListener;
        if (onAnimationEndListener != null) {
            onAnimationEndListener.onAnimationEnd(springProgressUnit, z, f, f2);
        }
    }
}
