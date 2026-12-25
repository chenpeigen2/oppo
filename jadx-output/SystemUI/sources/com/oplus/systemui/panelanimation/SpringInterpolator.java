package com.oplus.systemui.panelanimation;

import android.view.animation.BaseInterpolator;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SpringInterpolator extends BaseInterpolator {
    public final double mAngularFreq;
    public final float mCutRatio;
    public final double mDampingRatio;
    public float mFinalValue = -1.0f;
    public final double mImpulse;
    public final double mInitialVel;
    public final double mUnDampedAngularFreq;

    public SpringInterpolator(double d, double d2, double d3, float f) {
        double dPow = Math.pow(6.283185307179586d / d, 2.0d);
        double d4 = 1.0d - d2;
        double dSqrt = Math.sqrt(dPow <= 0.0d ? 40.0d : dPow);
        this.mUnDampedAngularFreq = dSqrt;
        d4 = d4 <= 0.0d ? 1.15d : d4;
        this.mDampingRatio = d4;
        double dAbs = Math.abs(d3) / (f <= 0.0f ? 15000.0f : f);
        this.mInitialVel = dAbs;
        this.mCutRatio = 1.0f;
        if (d4 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d4 * d4)) * dSqrt;
            this.mAngularFreq = dSqrt2;
            this.mImpulse = ((d4 * dSqrt) - dAbs) / dSqrt2;
        } else if (Double.compare(1.0d, d4) == 0) {
            this.mImpulse = (-dAbs) + dSqrt;
        } else {
            this.mImpulse = (d4 * dSqrt) + (-dAbs);
        }
    }

    public float getCutRatio() {
        return this.mCutRatio;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.mFinalValue == -1.0f) {
            float originInterpolation = getOriginInterpolation(1.0f);
            this.mFinalValue = originInterpolation != 0.0f ? originInterpolation : 1.0f;
        }
        return getOriginInterpolation(f) / this.mFinalValue;
    }

    public final float getOriginInterpolation(float f) {
        double dCosh;
        double d = (f >= 0.0f ? f : 0.0f) * this.mCutRatio;
        double dExp = Math.exp((-this.mDampingRatio) * this.mUnDampedAngularFreq * d);
        double d2 = this.mDampingRatio;
        if (d2 < 1.0d) {
            dCosh = ((Math.sin(this.mAngularFreq * d) * this.mImpulse) + Math.cos(this.mAngularFreq * d)) * dExp;
        } else if (Double.compare(1.0d, d2) == 0) {
            dCosh = COUISpringForce$$ExternalSyntheticOutline0.m(-r2, this.mUnDampedAngularFreq, (this.mImpulse * d) + 1.0d);
        } else {
            double d3 = this.mUnDampedAngularFreq;
            double d4 = this.mDampingRatio;
            double dSqrt = Math.sqrt((d4 * d4) - 1.0d) * d3;
            double d5 = f * dSqrt;
            dCosh = ((Math.cosh(d5) * dSqrt) + (Math.sinh(d5) * ((this.mDampingRatio * this.mUnDampedAngularFreq) + (-this.mInitialVel)))) * (dExp / dSqrt);
        }
        return (float) (1.0d - dCosh);
    }
}
