package com.coui.animatekit.core.calculator;

import com.coui.animatekit.core.calculator.ValueCalculator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlingValueCalculator implements ValueCalculator {
    public long elapsedNanos;
    public final float friction;
    public final float minimumVisibleChange;
    private final CalculateResult result = new CalculateResult();
    public final float startValue;
    public final float startVelocity;

    public FlingValueCalculator(float f, float f2, float f3, float f4) {
        this.startValue = f;
        this.startVelocity = f2;
        this.friction = f3;
        this.minimumVisibleChange = f4;
    }

    @Override // com.coui.animatekit.core.calculator.ValueCalculator
    public CalculateResult calculate(long j) {
        this.elapsedNanos = this.elapsedNanos + j;
        float f = this.friction;
        float fExp = (float) Math.exp((-f) * (r0 / 1.0E9f));
        CalculateResult calculateResult = this.result;
        float f2 = this.startVelocity;
        calculateResult.setValue(((1.0f - fExp) * (f2 / f)) + this.startValue);
        this.result.setVelocity(f2 * fExp);
        CalculateResult calculateResult2 = this.result;
        calculateResult2.setFinished(Math.abs(calculateResult2.getVelocity()) < this.minimumVisibleChange);
        return this.result;
    }

    @Override // com.coui.animatekit.core.calculator.ValueCalculator
    public final boolean isFinished() {
        return ValueCalculator.DefaultImpls.isFinished(this);
    }
}
