package com.coui.appcompat.animation.dynamicanimation;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SpringMotion extends COUIDynamicAnimation {
    public boolean mEndRequested;
    public float mPendingPosition;
    public COUISpringForce mSpring;

    public COUISpringForce getSpring() {
        return this.mSpring;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final boolean isLogicEnd(long j) {
        return ((float) j) >= (getSpring().getFinalResponse() * 1000.0f) + 50.0f;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final void onAnimate(long j) {
        this.mElapsedTime += j;
        float blendDuration = getSpring().getBlendDuration();
        if (blendDuration > 0.0f) {
            float f = j;
            setStartValue(this.mValue);
            setStartVelocity(this.mVelocity);
            if (f >= blendDuration) {
                getSpring().updateResponse(getSpring().getFinalResponse());
                getSpring().setBlendDuration(0.0f);
                return;
            }
            float response = getSpring().getResponse();
            getSpring().updateResponse(((getSpring().getFinalResponse() - response) * (f / blendDuration)) + response);
            getSpring().setBlendDuration(blendDuration - f);
        }
    }

    public SpringMotion setSpring(COUISpringForce cOUISpringForce) {
        this.mSpring = cOUISpringForce;
        return this;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public void setValueThreshold(float f) {
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final void start() {
        COUISpringForce cOUISpringForce = this.mSpring;
        if (cOUISpringForce == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double finalPosition = cOUISpringForce.getFinalPosition();
        if (finalPosition > this.mMaxValue) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Final position of the spring cannot be greater than the max value.");
        } else if (finalPosition < this.mMinValue) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Final position of the spring cannot be less than the min value.");
        } else {
            this.mSpring.setValueThreshold(getValueThreshold());
            super.start();
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final boolean updateValueAndVelocity(long j) {
        boolean z = this.mEndRequested;
        float f = this.mPendingPosition;
        if (z) {
            if (f != Float.MAX_VALUE) {
                this.mSpring.setFinalPosition(f);
                this.mPendingPosition = Float.MAX_VALUE;
            }
            this.mValue = this.mSpring.getFinalPosition();
            this.mVelocity = 0.0f;
            this.mEndRequested = false;
            return true;
        }
        COUISpringForce cOUISpringForce = this.mSpring;
        if (f != Float.MAX_VALUE) {
            cOUISpringForce.getFinalPosition();
            long j2 = j / 2;
            COUIDynamicAnimation.MassState massStateUpdateValues = this.mSpring.updateValues(this.mValue, this.mVelocity, j2);
            this.mSpring.setFinalPosition(this.mPendingPosition);
            this.mPendingPosition = Float.MAX_VALUE;
            COUIDynamicAnimation.MassState massStateUpdateValues2 = this.mSpring.updateValues(massStateUpdateValues.mValue, massStateUpdateValues.mVelocity, j2);
            this.mValue = massStateUpdateValues2.mValue;
            this.mVelocity = massStateUpdateValues2.mVelocity;
        } else {
            COUIDynamicAnimation.MassState massStateUpdateValues3 = cOUISpringForce.updateValues(this.mValue, this.mVelocity, j);
            this.mValue = massStateUpdateValues3.mValue;
            this.mVelocity = massStateUpdateValues3.mVelocity;
        }
        float fMax = Math.max(this.mValue, this.mMinValue);
        this.mValue = fMax;
        float fMin = Math.min(fMax, this.mMaxValue);
        this.mValue = fMin;
        if (!this.mSpring.isAtEquilibrium(fMin, this.mVelocity)) {
            return false;
        }
        this.mValue = this.mSpring.getFinalPosition();
        this.mVelocity = 0.0f;
        return true;
    }
}
