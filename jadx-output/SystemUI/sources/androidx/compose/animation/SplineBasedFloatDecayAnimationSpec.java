package androidx.compose.animation;

import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.ui.unit.Density;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {
    private final FlingCalculator flingCalculator;

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.flingCalculator = new FlingCalculator(SplineBasedFloatDecayAnimationSpec_androidKt.getPlatformFlingScrollFriction(), density);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final long getDurationNanos(float f) {
        return ((long) (Math.exp(this.flingCalculator.getSplineDeceleration(f) / (FlingCalculatorKt.DecelerationRate - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float getTargetValue(float f, float f2) {
        double splineDeceleration = this.flingCalculator.getSplineDeceleration(f2);
        double d = FlingCalculatorKt.DecelerationRate;
        return (Math.signum(f2) * ((float) COUISpringForce$$ExternalSyntheticOutline0.m(d / (d - 1.0d), splineDeceleration, r8.friction * r8.magicPhysicalCoefficient))) + f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float getValueFromNanos(float f, float f2, long j) {
        long j2 = j / 1000000;
        FlingCalculator.FlingInfo flingInfo = this.flingCalculator.flingInfo(f2);
        long j3 = flingInfo.duration;
        return (AndroidFlingSpline.INSTANCE.flingPosition(j3 > 0 ? j2 / j3 : 1.0f).getDistanceCoefficient() * Math.signum(flingInfo.initialVelocity) * flingInfo.distance) + f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float getVelocityFromNanos(float f, long j) {
        long j2 = j / 1000000;
        FlingCalculator.FlingInfo flingInfo = this.flingCalculator.flingInfo(f);
        long j3 = flingInfo.duration;
        return (((Math.signum(flingInfo.initialVelocity) * AndroidFlingSpline.INSTANCE.flingPosition(j3 > 0 ? j2 / j3 : 1.0f).getVelocityCoefficient()) * flingInfo.distance) / j3) * 1000.0f;
    }
}
