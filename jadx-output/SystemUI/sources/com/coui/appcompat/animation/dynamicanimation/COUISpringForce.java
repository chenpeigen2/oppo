package com.coui.appcompat.animation.dynamicanimation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUISpringForce {
    public float mBlendDuration;
    public double mDampedFreq;
    public double mDampingRatio;
    public double mFinalPosition;
    public float mFinalResponse;
    public double mGammaMinus;
    public double mGammaPlus;
    public boolean mInitialized;
    public final COUIDynamicAnimation.MassState mMassState;
    public double mNaturalFreq;
    public float mResponse;
    public double mValueThreshold;
    public double mVelocityThreshold;

    public COUISpringForce() {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = Double.MAX_VALUE;
        this.mMassState = new COUIDynamicAnimation.MassState();
        this.mResponse = 0.0f;
        this.mFinalResponse = 0.0f;
        this.mBlendDuration = 0.0f;
    }

    public float getBlendDuration() {
        return this.mBlendDuration;
    }

    public float getDampingRatio() {
        return (float) this.mDampingRatio;
    }

    public float getFinalPosition() {
        return (float) this.mFinalPosition;
    }

    public float getFinalResponse() {
        return this.mFinalResponse;
    }

    public float getResponse() {
        return this.mResponse;
    }

    public float getStiffness() {
        double d = this.mNaturalFreq;
        return (float) (d * d);
    }

    public final boolean isAtEquilibrium(float f, float f2) {
        return ((double) Math.abs(f2)) < this.mVelocityThreshold && ((double) Math.abs(f - getFinalPosition())) < this.mValueThreshold;
    }

    public COUISpringForce setBlendDuration(float f) {
        this.mBlendDuration = f;
        return this;
    }

    public COUISpringForce setBounce(float f) {
        float f2 = 1.0f - f;
        if (f2 >= 0.0f) {
            return setDampingRatio(f2);
        }
        Path$$ExternalSyntheticBUOutline0.m("Damping ratio must be non-negative");
        return null;
    }

    public COUISpringForce setDampingRatio(float f) {
        if (f < 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Damping ratio must be non-negative");
            return null;
        }
        this.mDampingRatio = f;
        this.mInitialized = false;
        return this;
    }

    public COUISpringForce setFinalPosition(float f) {
        this.mFinalPosition = f;
        return this;
    }

    public COUISpringForce setResponse(float f) {
        if (f == 0.0f) {
            f = 1.0f;
        }
        float fPow = (float) Math.pow(6.283185307179586d / f, 2.0d);
        if (fPow > 0.0f) {
            return setStiffness(fPow);
        }
        Path$$ExternalSyntheticBUOutline0.m("Spring stiffness constant must be positive.");
        return null;
    }

    public COUISpringForce setStiffness(float f) {
        if (f <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Spring stiffness constant must be positive.");
            return null;
        }
        double d = f;
        this.mNaturalFreq = Math.sqrt(d);
        float fSqrt = (float) (6.283185307179586d / Math.sqrt(d));
        this.mResponse = fSqrt;
        this.mFinalResponse = fSqrt;
        this.mInitialized = false;
        return this;
    }

    public void setValueThreshold(double d) {
        double dAbs = Math.abs(d);
        this.mValueThreshold = dAbs;
        this.mVelocityThreshold = dAbs * 62.5d;
    }

    public final void updateResponse(float f) {
        this.mResponse = f;
        this.mNaturalFreq = Math.sqrt((float) Math.pow(6.283185307179586d / f, 2.0d));
        this.mInitialized = false;
    }

    public final COUIDynamicAnimation.MassState updateValues(double d, double d2, long j) {
        double dSin;
        double dCos;
        if (!this.mInitialized) {
            if (this.mFinalPosition == Double.MAX_VALUE) {
                Path$$ExternalSyntheticBUOutline0.m$1("Error: Final position of the spring must be set before the animation starts");
                return null;
            }
            double d3 = this.mDampingRatio;
            if (d3 > 1.0d) {
                double d4 = this.mNaturalFreq;
                this.mGammaPlus = (Math.sqrt((d3 * d3) - 1.0d) * d4) + ((-d3) * d4);
                double d5 = this.mDampingRatio;
                double d6 = this.mNaturalFreq;
                this.mGammaMinus = ((-d5) * d6) - (Math.sqrt((d5 * d5) - 1.0d) * d6);
            } else if (d3 >= 0.0d && d3 < 1.0d) {
                this.mDampedFreq = Math.sqrt(1.0d - (d3 * d3)) * this.mNaturalFreq;
            }
            this.mInitialized = true;
        }
        double d7 = j / 1000.0d;
        double d8 = d - this.mFinalPosition;
        double d9 = this.mDampingRatio;
        if (d9 > 1.0d) {
            double d10 = this.mGammaMinus;
            double d11 = ((d10 * d8) - d2) / (d10 - this.mGammaPlus);
            double d12 = d8 - d11;
            dSin = (Math.pow(2.718281828459045d, this.mGammaPlus * d7) * d11) + (Math.pow(2.718281828459045d, d10 * d7) * d12);
            double d13 = this.mGammaMinus;
            double dPow = Math.pow(2.718281828459045d, d13 * d7) * d12 * d13;
            double d14 = this.mGammaPlus;
            dCos = (Math.pow(2.718281828459045d, d14 * d7) * d11 * d14) + dPow;
        } else if (d9 == 1.0d) {
            double d15 = this.mNaturalFreq;
            double d16 = (d15 * d8) + d2;
            double d17 = (d16 * d7) + d8;
            double dPow2 = Math.pow(2.718281828459045d, (-d15) * d7) * d17;
            double dPow3 = Math.pow(2.718281828459045d, (-this.mNaturalFreq) * d7) * d17;
            double d18 = -this.mNaturalFreq;
            dCos = (Math.pow(2.718281828459045d, d18 * d7) * d16) + (dPow3 * d18);
            dSin = dPow2;
        } else {
            double d19 = 1.0d / this.mDampedFreq;
            double d20 = this.mNaturalFreq;
            double d21 = ((d9 * d20 * d8) + d2) * d19;
            dSin = ((Math.sin(this.mDampedFreq * d7) * d21) + (Math.cos(this.mDampedFreq * d7) * d8)) * Math.pow(2.718281828459045d, (-d9) * d20 * d7);
            double d22 = this.mNaturalFreq;
            double d23 = this.mDampingRatio;
            double d24 = (-d22) * dSin * d23;
            double dPow4 = Math.pow(2.718281828459045d, (-d23) * d22 * d7);
            double d25 = this.mDampedFreq;
            double dSin2 = Math.sin(d25 * d7) * (-d25) * d8;
            double d26 = this.mDampedFreq;
            dCos = (((Math.cos(d26 * d7) * d21 * d26) + dSin2) * dPow4) + d24;
        }
        float f = (float) (dSin + this.mFinalPosition);
        COUIDynamicAnimation.MassState massState = this.mMassState;
        massState.mValue = f;
        massState.mVelocity = (float) dCos;
        return massState;
    }

    public COUISpringForce(float f) {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mMassState = new COUIDynamicAnimation.MassState();
        this.mResponse = 0.0f;
        this.mFinalResponse = 0.0f;
        this.mBlendDuration = 0.0f;
        this.mFinalPosition = f;
    }
}
