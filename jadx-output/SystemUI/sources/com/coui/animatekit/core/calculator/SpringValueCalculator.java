package com.coui.animatekit.core.calculator;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SpringValueCalculator implements ValueCalculator {
    private static final Companion Companion = new Companion();
    public float currentResponse;
    public double dampedFrequency;
    public final double dampingRatioValue;
    public final float finalResponse;
    public double gammaHigh;
    public double gammaLow;
    public final float minimumVisibleChange;
    public double naturalFrequency;
    public double position;
    private Regime regime;
    public long remainingBlendNanos;
    public final double restPosition;
    private final CalculateResult result;
    public double velocity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Regime {
        public static final /* synthetic */ Regime[] $VALUES;
        public static final Regime OVERDAMPED;
        public static final Regime UNDERDAMPED;

        static {
            Regime regime = new Regime("OVERDAMPED", 0);
            OVERDAMPED = regime;
            Regime regime2 = new Regime("UNDERDAMPED", 1);
            UNDERDAMPED = regime2;
            $VALUES = new Regime[]{regime, regime2};
        }

        public static Regime valueOf(String str) {
            return (Regime) Enum.valueOf(Regime.class, str);
        }

        public static Regime[] values() {
            return (Regime[]) $VALUES.clone();
        }
    }

    public SpringValueCalculator(float f, float f2, float f3, float f4, float f5, float f6, long j, Float f7) {
        this.minimumVisibleChange = f6;
        this.position = f;
        this.velocity = f3;
        this.restPosition = f2;
        f4 = f4 < 0.01f ? 0.01f : f4;
        this.currentResponse = f7 != null ? f7.floatValue() : f4;
        this.finalResponse = f4;
        this.remainingBlendNanos = (f7 == null || Intrinsics.areEqual(f7, f4) || j <= 0) ? 0L : j;
        this.dampingRatioValue = 1.0f - f5 < 0.01f ? 0.01f : r4;
        this.regime = Regime.UNDERDAMPED;
        updateSpringParameters((float) Math.pow(6.283185307179586d / (this.currentResponse >= 0.01f ? r4 : 0.01f), 2.0d));
        this.result = new CalculateResult();
    }

    public final SpringBlendState blendStateSnapshot() {
        return new SpringBlendState(this.currentResponse, this.finalResponse, this.remainingBlendNanos);
    }

    @Override // com.coui.animatekit.core.calculator.ValueCalculator
    public CalculateResult calculate(long j) {
        double d;
        Pair pair;
        double d2 = j / 1.0E9d;
        double d3 = this.restPosition;
        if (d2 > 0.0d) {
            long j2 = this.remainingBlendNanos;
            if (j2 > 0) {
                float f = this.finalResponse;
                if (j < j2) {
                    float f2 = this.currentResponse;
                    this.currentResponse = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f, f2, j / j2, f2);
                    this.remainingBlendNanos = j2 - j;
                } else {
                    this.currentResponse = f;
                    this.remainingBlendNanos = 0L;
                }
                float f3 = this.currentResponse;
                if (f3 < 0.01f) {
                    f3 = 0.01f;
                }
                updateSpringParameters((float) Math.pow(6.283185307179586d / f3, 2.0d));
            }
            double d4 = this.position - d3;
            double d5 = this.velocity;
            int iOrdinal = this.regime.ordinal();
            if (iOrdinal == 0) {
                d = d3;
                double d6 = this.gammaLow;
                double d7 = ((d6 * d4) - d5) / (d6 - this.gammaHigh);
                double d8 = d4 - d7;
                double dExp = Math.exp(d6 * d2);
                double dExp2 = Math.exp(this.gammaHigh * d2);
                pair = new Pair(Double.valueOf((d7 * dExp2) + (d8 * dExp)), Double.valueOf(Cam$$ExternalSyntheticOutline0.m(d7, this.gammaHigh, dExp2, d8 * this.gammaLow * dExp)));
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                double d9 = this.dampedFrequency * d2;
                double dSin = Math.sin(d9);
                double dCos = Math.cos(d9);
                double d10 = this.dampedFrequency;
                double d11 = d10 < 1.0E-9d ? d2 : dSin / d10;
                double d12 = this.dampingRatioValue;
                double d13 = -d12;
                d = d3;
                double dExp3 = Math.exp(this.naturalFrequency * d13 * d2);
                double d14 = this.naturalFrequency;
                double dM = Cam$$ExternalSyntheticOutline0.m(d12, d14, d4, d5);
                double d15 = ((d11 * dM) + (d4 * dCos)) * dExp3;
                pair = new Pair(Double.valueOf(d15), Double.valueOf((((dM * dCos) + ((-this.dampedFrequency) * dSin * d4)) * dExp3) + (d14 * d13 * d15)));
            }
            double dDoubleValue = ((Number) pair.component1()).doubleValue();
            double dDoubleValue2 = ((Number) pair.component2()).doubleValue();
            this.position = dDoubleValue + d;
            this.velocity = dDoubleValue2;
        } else {
            d = d3;
        }
        this.result.setValue((float) this.position);
        this.result.setVelocity((float) this.velocity);
        double d16 = this.position - d;
        CalculateResult calculateResult = this.result;
        double dAbs = Math.abs(d16);
        double d17 = this.minimumVisibleChange;
        calculateResult.setFinished(dAbs < d17 && Math.abs(this.velocity) < d17);
        return this.result;
    }

    @Override // com.coui.animatekit.core.calculator.ValueCalculator
    public final boolean isFinished() {
        return this.position == this.restPosition && this.velocity == 0.0d;
    }

    public final void updateSpringParameters(float f) {
        double dSqrt = Math.sqrt(f);
        this.naturalFrequency = dSqrt;
        double d = this.dampingRatioValue;
        if (d <= 1.0d) {
            this.regime = Regime.UNDERDAMPED;
            this.gammaHigh = 0.0d;
            this.gammaLow = 0.0d;
            double d2 = 1.0d - (d * d);
            this.dampedFrequency = Math.sqrt(d2 >= 0.0d ? d2 : 0.0d) * dSqrt;
            return;
        }
        this.regime = Regime.OVERDAMPED;
        double dSqrt2 = Math.sqrt((d * d) - 1.0d);
        double d3 = this.naturalFrequency;
        this.gammaHigh = (d3 * dSqrt2) + ((-d) * d3);
        this.gammaLow = ((-d) * d3) - (d3 * dSqrt2);
        this.dampedFrequency = 0.0d;
    }
}
