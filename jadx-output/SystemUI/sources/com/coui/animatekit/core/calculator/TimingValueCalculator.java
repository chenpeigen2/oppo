package com.coui.animatekit.core.calculator;

import android.animation.TimeInterpolator;
import com.coui.animatekit.core.calculator.ValueCalculator;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TimingValueCalculator implements ValueCalculator {
    public final long durationNanos;
    public long elapsedNanos;
    public final float finalValue;
    private final TimeInterpolator interpolator;
    private final CalculateResult result = new CalculateResult();
    public final float startValue;

    public TimingValueCalculator(float f, float f2, long j, TimeInterpolator timeInterpolator) {
        this.startValue = f;
        this.finalValue = f2;
        this.durationNanos = j;
        this.interpolator = timeInterpolator;
    }

    @Override // com.coui.animatekit.core.calculator.ValueCalculator
    public CalculateResult calculate(long j) {
        long j2 = this.elapsedNanos + j;
        this.elapsedNanos = j2;
        float f = j2;
        long j3 = this.durationNanos;
        float interpolation = this.interpolator.getInterpolation(RangesKt___RangesKt.coerceIn(f / j3, 0.0f, 1.0f));
        CalculateResult calculateResult = this.result;
        float f2 = this.finalValue;
        float f3 = this.startValue;
        calculateResult.setValue(((f2 - f3) * interpolation) + f3);
        this.result.setFinished(this.elapsedNanos >= j3);
        CalculateResult calculateResult2 = this.result;
        calculateResult2.setVelocity(calculateResult2.isFinished ? 0.0f : (f2 - f3) / (j3 / 1.0E9f));
        return this.result;
    }

    @Override // com.coui.animatekit.core.calculator.ValueCalculator
    public final boolean isFinished() {
        return ValueCalculator.DefaultImpls.isFinished(this);
    }
}
