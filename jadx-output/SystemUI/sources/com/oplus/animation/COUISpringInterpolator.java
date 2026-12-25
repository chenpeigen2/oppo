package com.oplus.animation;

import android.view.animation.BaseInterpolator;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUISpringInterpolator extends BaseInterpolator {
    private static final double DEFAULT_DAMPINGRATIO = 1.15d;
    private static final double DEFAULT_STIFFNESS = 40.0d;
    private static final float DEFAULT_VELOCITY_UNIT = 15000.0f;
    private double mAngularFreq;
    private final float mCutRatio;
    private final double mDampingRatio;
    private float mFinalValue = -1.0f;
    private final double mImpulse;
    private final double mInitialVel;
    private final double mUnDampedAngularFreq;

    public COUISpringInterpolator(double d, double d2, double d3, float f, float f2) {
        double dSqrt = Math.sqrt(d <= 0.0d ? DEFAULT_STIFFNESS : d);
        this.mUnDampedAngularFreq = dSqrt;
        d2 = d2 <= 0.0d ? DEFAULT_DAMPINGRATIO : d2;
        this.mDampingRatio = d2;
        double dAbs = Math.abs(d3) / (f2 <= 0.0f ? DEFAULT_VELOCITY_UNIT : f2);
        this.mInitialVel = dAbs;
        this.mCutRatio = f <= 0.0f ? 1.0f : f;
        if (d2 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d2 * d2)) * dSqrt;
            this.mAngularFreq = dSqrt2;
            this.mImpulse = ((d2 * dSqrt) - dAbs) / dSqrt2;
        } else if (Double.compare(1.0d, d2) == 0) {
            this.mImpulse = (-dAbs) + dSqrt;
        } else {
            this.mImpulse = (d2 * dSqrt) + (-dAbs);
        }
    }

    private float getOriginInterpolation(float f) {
        double dSqrt;
        double dSinh;
        double dCosh;
        double dM;
        if (f < 0.0f) {
            f = 0.0f;
        }
        double d = f * this.mCutRatio;
        double dExp = Math.exp((-this.mDampingRatio) * this.mUnDampedAngularFreq * d);
        double d2 = this.mDampingRatio;
        if (d2 < 1.0d) {
            dSinh = Math.cos(this.mAngularFreq * d);
            dSqrt = this.mImpulse;
            dCosh = Math.sin(this.mAngularFreq * d);
        } else {
            if (Double.compare(1.0d, d2) == 0) {
                dM = COUISpringForce$$ExternalSyntheticOutline0.m(-r15, this.mUnDampedAngularFreq, (this.mImpulse * d) + 1.0d);
                return (float) (1.0d - dM);
            }
            double d3 = this.mUnDampedAngularFreq;
            double d4 = this.mDampingRatio;
            dSqrt = Math.sqrt((d4 * d4) - 1.0d) * d3;
            dExp /= dSqrt;
            double d5 = -this.mInitialVel;
            double d6 = this.mDampingRatio;
            dSinh = Math.sinh(d6 * d) * ((this.mUnDampedAngularFreq * d6) + d5);
            dCosh = Math.cosh(this.mDampingRatio * d);
        }
        dM = ((dCosh * dSqrt) + dSinh) * dExp;
        return (float) (1.0d - dM);
    }

    public float getCutRatio() {
        return this.mCutRatio;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.mFinalValue == -1.0f) {
            float originInterpolation = getOriginInterpolation(1.0f);
            this.mFinalValue = originInterpolation != 0.0f ? originInterpolation : 1.0f;
        }
        return getOriginInterpolation(f) / this.mFinalValue;
    }

    public float getSpeed(float f) {
        double dAbs;
        double d = f >= 0.0f ? f : 0.0f;
        double dExp = Math.exp((-this.mCutRatio) * this.mDampingRatio * this.mUnDampedAngularFreq * d);
        double d2 = this.mDampingRatio;
        if (d2 < 1.0d) {
            float f2 = this.mCutRatio;
            double d3 = this.mImpulse;
            double d4 = this.mUnDampedAngularFreq;
            double d5 = this.mAngularFreq;
            dAbs = Math.abs(((Math.cos(this.mCutRatio * this.mAngularFreq * d) * ((d3 * d5) - (d2 * d4)) * f2) + (Math.sin(f2 * d5 * d) * ((d3 * d2 * d4) + d5) * (-f2))) * dExp);
        } else if (Double.compare(1.0d, d2) == 0) {
            float f3 = this.mCutRatio;
            double d6 = this.mImpulse;
            double d7 = this.mUnDampedAngularFreq;
            dAbs = Math.abs(COUISpringForce$$ExternalSyntheticOutline0.m((-f3) * d7, d, ((d6 - d7) - (((d6 * f3) * d7) * d)) * f3));
        } else {
            double d8 = this.mUnDampedAngularFreq;
            double d9 = this.mDampingRatio;
            double dSqrt = Math.sqrt((d9 * d9) - 1.0d) * d8;
            float f4 = this.mCutRatio;
            double d10 = this.mInitialVel;
            double d11 = this.mDampingRatio;
            double d12 = this.mUnDampedAngularFreq;
            dAbs = Math.abs(((Math.cosh(this.mCutRatio * this.mDampingRatio * d) * (((d11 * d12) - d10) - (d12 * dSqrt)) * f4 * d11) + (Math.sinh(f4 * d11 * d) * ((((d10 * d11) * d12) + (dSqrt * dSqrt)) - (((d11 * d11) * d12) * d12)) * f4)) * (dExp / dSqrt));
        }
        return (float) dAbs;
    }
}
