package com.coui.appcompat.animation;

import android.view.animation.BaseInterpolator;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUISpringInterpolator extends BaseInterpolator {
    public final double mAngularFreq;
    public final float mCutRatio;
    public final double mDampingRatio;
    public float mFinalValue;
    public final double mImpulse;
    public final double mInitialVel;
    public boolean mIsFling;
    public final double mUnDampedAngularFreq;

    public COUISpringInterpolator(double d, double d2, double d3, float f, float f2) {
        this.mFinalValue = -1.0f;
        double dSqrt = Math.sqrt(d <= 0.0d ? 40.0d : d);
        this.mUnDampedAngularFreq = dSqrt;
        d2 = d2 <= 0.0d ? 1.15d : d2;
        this.mDampingRatio = d2;
        double dMin = Math.min(Math.abs(d3), 20000.0d) / (f2 <= 0.0f ? 15000.0f : f2);
        this.mInitialVel = dMin;
        this.mCutRatio = f <= 0.0f ? 1.0f : f;
        if (d2 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d2 * d2)) * dSqrt;
            this.mAngularFreq = dSqrt2;
            this.mImpulse = ((d2 * dSqrt) - dMin) / dSqrt2;
        } else if (Double.compare(1.0d, d2) == 0) {
            this.mImpulse = (-dMin) + dSqrt;
        } else {
            this.mImpulse = (d2 * dSqrt) + (-dMin);
        }
    }

    public float getCutRatio() {
        return this.mCutRatio;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.mFinalValue == -1.0f) {
            float f2 = 1.0f;
            float originInterpolation = getOriginInterpolation(1.0f);
            if (originInterpolation != 0.0f && !Float.isNaN(originInterpolation)) {
                f2 = originInterpolation;
            }
            this.mFinalValue = f2;
        }
        return getOriginInterpolation(f) / this.mFinalValue;
    }

    public final float getOriginInterpolation(float f) {
        double dSinh;
        double dCosh;
        double dCosh2;
        double d = (f >= 0.0f ? f : 0.0f) * this.mCutRatio;
        double dExp = Math.exp((-this.mDampingRatio) * this.mUnDampedAngularFreq * d);
        double d2 = this.mDampingRatio;
        if (d2 >= 1.0d) {
            if (Double.compare(1.0d, d2) == 0) {
                dCosh2 = COUISpringForce$$ExternalSyntheticOutline0.m(-r2, this.mUnDampedAngularFreq, (this.mImpulse * d) + 1.0d);
            } else {
                double d3 = this.mUnDampedAngularFreq;
                double d4 = this.mDampingRatio;
                double dSqrt = Math.sqrt((d4 * d4) - 1.0d) * d3;
                boolean z = this.mIsFling;
                double d5 = this.mInitialVel;
                double d6 = this.mDampingRatio;
                if (z) {
                    dExp /= dSqrt;
                    dSinh = Math.sinh(d6 * d) * ((this.mUnDampedAngularFreq * d6) + (-d5));
                    dCosh = Math.cosh(this.mDampingRatio * d) * dSqrt;
                } else {
                    double d7 = f * dSqrt;
                    dCosh2 = ((Math.cosh(d7) * dSqrt) + (Math.sinh(d7) * ((d6 * this.mUnDampedAngularFreq) + (-d5)))) * (dExp / dSqrt);
                }
            }
            return (float) (1.0d - dCosh2);
        }
        dSinh = Math.cos(this.mAngularFreq * d);
        dCosh = Math.sin(this.mAngularFreq * d) * this.mImpulse;
        dCosh2 = (dCosh + dSinh) * dExp;
        return (float) (1.0d - dCosh2);
    }

    public COUISpringInterpolator(double d, double d2, float f) {
        this(Math.pow(6.283185307179586d / (d == 0.0d ? 1.0d : d), 2.0d), 1.0d - d2, 0.0d, 1.0f, f);
    }

    public COUISpringInterpolator(double d, double d2) {
        this(d, d2, 15000.0f);
    }
}
