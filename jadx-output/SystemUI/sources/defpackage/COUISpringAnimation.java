package defpackage;

import android.animation.TimeInterpolator;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class COUISpringAnimation implements TimeInterpolator {
    public float defaultStartVelocity;
    public float lastTime;
    public final float maxValue;
    public final float minValue;
    public float pendingPosition;
    private COUISpringForce spring;
    public float value;
    public float velocity;

    public COUISpringAnimation(Float f) {
        this.spring = f != null ? new COUISpringForce(f.floatValue()) : null;
        this.pendingPosition = Float.MAX_VALUE;
        this.minValue = -3.4028235E38f;
        this.maxValue = Float.MAX_VALUE;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        MassState massStateUpdateValues;
        float f2 = f - this.lastTime;
        float f3 = this.pendingPosition;
        COUISpringForce cOUISpringForce = this.spring;
        if (f3 == Float.MAX_VALUE) {
            cOUISpringForce.getClass();
            massStateUpdateValues = cOUISpringForce.updateValues(this.value, this.velocity, f2);
        } else {
            cOUISpringForce.getClass();
            float f4 = f2 / 2.0f;
            MassState massStateUpdateValues2 = cOUISpringForce.updateValues(this.value, this.velocity, f4);
            COUISpringForce cOUISpringForce2 = this.spring;
            cOUISpringForce2.getClass();
            cOUISpringForce2.setFinalPosition(this.pendingPosition);
            this.pendingPosition = Float.MAX_VALUE;
            COUISpringForce cOUISpringForce3 = this.spring;
            cOUISpringForce3.getClass();
            massStateUpdateValues = cOUISpringForce3.updateValues(massStateUpdateValues2.getMValue(), massStateUpdateValues2.getMVelocity(), f4);
        }
        this.value = RangesKt___RangesKt.coerceIn(massStateUpdateValues.getMValue(), this.minValue, this.maxValue);
        float mVelocity = massStateUpdateValues.getMVelocity();
        this.velocity = mVelocity;
        float f5 = this.value;
        COUISpringForce cOUISpringForce4 = this.spring;
        cOUISpringForce4.getClass();
        if (Math.abs(mVelocity) < cOUISpringForce4.velocityThreshold && Math.abs(f5 - cOUISpringForce4.getFinalPosition()) < cOUISpringForce4.valueThreshold) {
            COUISpringForce cOUISpringForce5 = this.spring;
            cOUISpringForce5.getClass();
            this.value = cOUISpringForce5.getFinalPosition();
            this.velocity = 0.0f;
        }
        this.lastTime = f;
        return this.value / 100.0f;
    }

    public final COUISpringForce getSpring() {
        return this.spring;
    }

    public final float getSpringDuration() {
        COUISpringForce cOUISpringForce;
        float f = 0.0f;
        do {
            f += 16.0f;
            cOUISpringForce = this.spring;
            cOUISpringForce.getClass();
        } while (!cOUISpringForce.updateValues(0.0f, 0.0f, f).getDone());
        return f;
    }

    public final float getValue() {
        return this.value;
    }

    public final double getValueThreshold() {
        return 1.0d;
    }

    public final float getVelocity() {
        return this.velocity;
    }

    public final COUISpringAnimation setSpring(COUISpringForce cOUISpringForce) {
        this.spring = cOUISpringForce;
        return this;
    }

    public final COUISpringAnimation setStartValue(float f) {
        this.value = f;
        return this;
    }

    public final COUISpringAnimation setStartVelocity(float f) {
        this.velocity = f;
        this.defaultStartVelocity = f;
        return this;
    }

    public final void start() {
        COUISpringForce cOUISpringForce = this.spring;
        if (cOUISpringForce == null) {
            Path$$ExternalSyntheticBUOutline0.m("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        cOUISpringForce.getClass();
        float finalPosition = cOUISpringForce.getFinalPosition();
        if (finalPosition > this.maxValue) {
            Path$$ExternalSyntheticBUOutline0.m("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (finalPosition < this.minValue) {
            Path$$ExternalSyntheticBUOutline0.m("Final position of the spring cannot be less than the min value.");
            return;
        }
        COUISpringForce cOUISpringForce2 = this.spring;
        cOUISpringForce2.getClass();
        if (cOUISpringForce2.getDampingRatio() < 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Damping ratio must be non-negative");
        } else {
            this.lastTime = 0.0f;
            setStartValue(0.0f);
        }
    }
}
