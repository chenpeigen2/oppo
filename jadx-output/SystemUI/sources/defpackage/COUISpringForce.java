package defpackage;

import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class COUISpringForce {
    private Float dampedFreq;
    public float finalPosition;
    private Float gammaMinus;
    private Float gammaPlus;
    public boolean initialized;
    private Float response;
    public float valueThreshold = 0.2f;
    public float naturalFreq = (float) Math.sqrt(1500.0d);
    public float dampingRatio = 0.5f;
    public float velocityThreshold = this.valueThreshold * 62.5f;
    private final MassState massState = new MassState();

    public COUISpringForce(float f) {
        this.finalPosition = f;
    }

    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    public final float getFinalPosition() {
        return this.finalPosition;
    }

    public final COUISpringForce setBounce(float f) {
        this.dampingRatio = 1.0f - f;
        this.initialized = false;
        return this;
    }

    public final COUISpringForce setDampingRatio(float f) {
        if (f < 0.0f) {
            throw new Error("Damping ratio must be non-negative");
        }
        this.dampingRatio = f;
        this.initialized = false;
        return this;
    }

    public final COUISpringForce setFinalPosition(float f) {
        this.finalPosition = f;
        return this;
    }

    public final COUISpringForce setMinimumVisibleChange(double d) {
        setValueThreshold(((float) Math.abs(d)) * 0.75f);
        return this;
    }

    public final COUISpringForce setResponse(float f) {
        this.naturalFreq = (float) Math.sqrt(Math.pow(6.283185307179586d / f, 2.0d));
        this.response = Float.valueOf(f);
        this.initialized = false;
        return this;
    }

    public final COUISpringForce setStiffness(double d) {
        if (d <= 0.0d) {
            throw new Error("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = (float) Math.sqrt(d);
        this.initialized = false;
        return this;
    }

    public final void setValueThreshold(float f) {
        float fAbs = Math.abs(f);
        this.valueThreshold = fAbs;
        this.velocityThreshold = fAbs * 62.5f;
    }

    public final MassState updateValues(float f, float f2, float f3) {
        Pair pair;
        if (!this.initialized) {
            if (this.finalPosition == Float.MAX_VALUE) {
                throw new Error("Error: Final position of the spring must be set before the animation starts");
            }
            float f4 = this.dampingRatio;
            if (f4 > 1.0f) {
                float f5 = this.naturalFreq;
                this.gammaPlus = Float.valueOf((f5 * ((float) Math.sqrt((f4 * f4) - 1.0f))) + ((-f4) * f5));
                float f6 = this.dampingRatio;
                float f7 = this.naturalFreq;
                this.gammaMinus = Float.valueOf(((-f6) * f7) - (f7 * ((float) Math.sqrt((f6 * f6) - 1.0f))));
            } else if (f4 >= 0.0f && f4 < 1.0f) {
                this.dampedFreq = Float.valueOf(this.naturalFreq * ((float) Math.sqrt(1.0f - (f4 * f4))));
            }
            this.initialized = true;
        }
        double d = f3 / 1000.0d;
        float f8 = f - this.finalPosition;
        float f9 = this.dampingRatio;
        if (f9 > 1.0f) {
            Float f10 = this.gammaMinus;
            f10.getClass();
            float fFloatValue = (f10.floatValue() * f8) - f2;
            Float f11 = this.gammaMinus;
            f11.getClass();
            float fFloatValue2 = f11.floatValue();
            Float f12 = this.gammaPlus;
            f12.getClass();
            float fFloatValue3 = f8 - (fFloatValue / (fFloatValue2 - f12.floatValue()));
            Float f13 = this.gammaMinus;
            f13.getClass();
            float fFloatValue4 = (f13.floatValue() * f8) - f2;
            Float f14 = this.gammaMinus;
            f14.getClass();
            float fFloatValue5 = f14.floatValue();
            Float f15 = this.gammaPlus;
            f15.getClass();
            float fFloatValue6 = fFloatValue4 / (fFloatValue5 - f15.floatValue());
            this.gammaMinus.getClass();
            double dM = COUISpringForce$$ExternalSyntheticOutline0.m(r1.floatValue(), d, fFloatValue3);
            this.gammaPlus.getClass();
            Double dValueOf = Double.valueOf((Math.exp(r1.floatValue() * d) * fFloatValue6) + dM);
            Float f16 = this.gammaMinus;
            f16.getClass();
            double dFloatValue = f16.floatValue() * fFloatValue3;
            this.gammaMinus.getClass();
            double dM2 = COUISpringForce$$ExternalSyntheticOutline0.m(r4.floatValue(), d, dFloatValue);
            Float f17 = this.gammaPlus;
            f17.getClass();
            double dFloatValue2 = f17.floatValue() * fFloatValue6;
            this.gammaPlus.getClass();
            pair = TuplesKt.to(dValueOf, Double.valueOf((Math.exp(r8.floatValue() * d) * dFloatValue2) + dM2));
        } else if (f9 == 1.0f) {
            double d2 = (this.naturalFreq * f8) + f2;
            double d3 = (d2 * d) + f8;
            Double dValueOf2 = Double.valueOf(COUISpringForce$$ExternalSyntheticOutline0.m(-r4, d, d3));
            double dM3 = COUISpringForce$$ExternalSyntheticOutline0.m(-this.naturalFreq, d, d3);
            double d4 = -this.naturalFreq;
            pair = TuplesKt.to(dValueOf2, Double.valueOf((Math.exp(d4 * d) * d2) + (dM3 * d4)));
        } else {
            Float f18 = this.dampedFreq;
            f18.getClass();
            float fFloatValue7 = ((this.dampingRatio * this.naturalFreq * f8) + f2) * (1.0f / f18.floatValue());
            double dExp = Math.exp((-r5) * r6 * d);
            this.dampedFreq.getClass();
            double dCos = Math.cos(r6.floatValue() * d) * f8;
            this.dampedFreq.getClass();
            Double dValueOf3 = Double.valueOf(((Math.sin(r6.floatValue() * d) * fFloatValue7) + dCos) * dExp);
            double dExp2 = Math.exp((-this.dampingRatio) * this.naturalFreq * d);
            double d5 = (-this.dampingRatio) * this.naturalFreq * f8;
            this.dampedFreq.getClass();
            double dCos2 = Math.cos(r8.floatValue() * d) * d5;
            double d6 = this.dampingRatio * this.naturalFreq * fFloatValue7;
            this.dampedFreq.getClass();
            double dSin = dCos2 - (Math.sin(r13.floatValue() * d) * d6);
            Float f19 = this.dampedFreq;
            f19.getClass();
            double dFloatValue3 = f19.floatValue() * fFloatValue7;
            this.dampedFreq.getClass();
            double dCos3 = (Math.cos(r7.floatValue() * d) * dFloatValue3) + dSin;
            Float f20 = this.dampedFreq;
            f20.getClass();
            double dFloatValue4 = f20.floatValue() * f8;
            this.dampedFreq.getClass();
            pair = TuplesKt.to(dValueOf3, Double.valueOf((dCos3 - (Math.sin(r1.floatValue() * d) * dFloatValue4)) * dExp2));
        }
        double dDoubleValue = ((Number) pair.component1()).doubleValue();
        double dDoubleValue2 = ((Number) pair.component2()).doubleValue();
        this.massState.setMValue((float) (this.finalPosition + dDoubleValue));
        float f21 = (float) dDoubleValue2;
        this.massState.setMVelocity(f21);
        this.massState.setDone(Math.abs(f21) < this.velocityThreshold && Math.abs((((float) dDoubleValue) + this.finalPosition) - getFinalPosition()) < this.valueThreshold);
        if (this.massState.getDone()) {
            this.massState.setMValue(this.finalPosition);
            this.massState.setMVelocity(0.0f);
        }
        return this.massState;
    }
}
