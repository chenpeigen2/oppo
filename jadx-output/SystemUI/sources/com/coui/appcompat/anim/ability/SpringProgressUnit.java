package com.coui.appcompat.anim.ability;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.animation.nonlinearmotion.COUINonlinearMotionUnit;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SpringProgressUnit extends COUINonlinearMotionUnit {
    public COUISpringForce mSpringForce;
    public COUISpringAnimation mTransitionSpring;
    public FloatValueHolder mValueHolder;

    public final boolean canSkipToEnd() {
        COUISpringAnimation cOUISpringAnimation = this.mTransitionSpring;
        return cOUISpringAnimation != null && cOUISpringAnimation.canSkipToEnd();
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void cancel() {
        COUISpringAnimation cOUISpringAnimation = this.mTransitionSpring;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        this.mIsAnimating = false;
    }

    public final void ensureSpringAnimation() {
        if (this.mTransitionSpring != null) {
            return;
        }
        this.mValueHolder = new FloatValueHolder(0.0f);
        this.mSpringForce = new COUISpringForce(0.0f);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.mValueHolder);
        this.mTransitionSpring = cOUISpringAnimation;
        cOUISpringAnimation.setSpring(this.mSpringForce);
        COUISpringAnimation cOUISpringAnimation2 = this.mTransitionSpring;
        SpringProgressUnit$$ExternalSyntheticLambda0 springProgressUnit$$ExternalSyntheticLambda0 = new SpringProgressUnit$$ExternalSyntheticLambda0();
        springProgressUnit$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addUpdateListener(springProgressUnit$$ExternalSyntheticLambda0);
        COUISpringAnimation cOUISpringAnimation3 = this.mTransitionSpring;
        SpringProgressUnit$$ExternalSyntheticLambda1 springProgressUnit$$ExternalSyntheticLambda1 = new SpringProgressUnit$$ExternalSyntheticLambda1();
        springProgressUnit$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation3.addEndListener(springProgressUnit$$ExternalSyntheticLambda1);
    }

    public float getCurrentProgressValue() {
        FloatValueHolder floatValueHolder = this.mValueHolder;
        if (floatValueHolder != null) {
            return floatValueHolder.getValue();
        }
        return 0.0f;
    }

    @Override // com.coui.appcompat.animation.nonlinearmotion.COUINonlinearMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public abstract /* synthetic */ CharSequence getTag();

    public abstract void onProgressUpdate(float f);

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void reset(boolean z) {
        FloatValueHolder floatValueHolder;
        COUISpringAnimation cOUISpringAnimation;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null && (cOUISpringAnimation = this.mSpringAnimation) != null) {
            cOUIComposeMotionAnimator.unScheduleAnimation(cOUISpringAnimation);
        }
        this.mIsAnimating = false;
        COUISpringAnimation cOUISpringAnimation2 = this.mSpringAnimation;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.reset();
        }
        if (z || (floatValueHolder = this.mValueHolder) == null) {
            return;
        }
        floatValueHolder.setValue(0.0f);
    }

    public void setStartValue(float f) {
        ensureSpringAnimation();
        this.mTransitionSpring.setStartValue(f);
    }

    public final void skipToEnd() {
        COUISpringAnimation cOUISpringAnimation = this.mTransitionSpring;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.canSkipToEnd()) {
            return;
        }
        this.mTransitionSpring.skipToEnd();
    }

    public final void startAnimation(float f) {
        ensureSpringAnimation();
        this.mSpringForce.setBounce(0.0f);
        this.mSpringForce.setResponse(0.35f);
        setAnimating(true);
        COUISpringAnimation cOUISpringAnimation = this.mTransitionSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.scheduleAnimation(cOUISpringAnimation);
        }
        this.mTransitionSpring.animateToFinalPosition(f);
    }
}
