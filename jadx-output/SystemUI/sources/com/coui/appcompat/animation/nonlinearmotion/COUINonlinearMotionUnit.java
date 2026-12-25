package com.coui.appcompat.animation.nonlinearmotion;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUINonlinearMotionUnit implements COUIIComposeMotionUnit {
    public OnAnimationEndListener mAnimationEndListener;
    public COUIComposeMotionAnimator mAnimator;
    public boolean mIsAnimating = false;
    public COUISpringAnimation mSpringAnimation;

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void addEndListener(OnAnimationEndListener onAnimationEndListener) {
        this.mAnimationEndListener = onAnimationEndListener;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void bind(COUIComposeMotionAnimator cOUIComposeMotionAnimator) {
        this.mAnimator = cOUIComposeMotionAnimator;
    }

    public final COUIComposeMotionAnimator getAnimator() {
        return this.mAnimator;
    }

    public final COUISpringAnimation getSpringAnimation() {
        return this.mSpringAnimation;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public abstract /* synthetic */ CharSequence getTag();

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final boolean isAnimationEnded() {
        return !this.mIsAnimating;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void onSizeChanged(int i, int i2) {
    }

    public final void setAnimating(boolean z) {
        this.mIsAnimating = z;
    }

    public final void setSpringAnimation(COUISpringAnimation cOUISpringAnimation) {
        this.mSpringAnimation = cOUISpringAnimation;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void unbind() {
        reset(false);
        this.mAnimator = null;
    }
}
