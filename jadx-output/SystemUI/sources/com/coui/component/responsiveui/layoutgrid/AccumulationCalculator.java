package com.coui.component.responsiveui.layoutgrid;

import com.coui.component.responsiveui.unit.Dp;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccumulationCalculator implements IColumnsWidthCalculator {
    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public Dp[] calculate(Dp dp, Dp dp2, Dp dp3, int i) {
        Dp[] dpArr = new Dp[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            dpArr[i3] = new Dp(0.0f);
        }
        float f = i - 1;
        if ((dp2.getValue() * 2.0d) + (dp3.getValue() * f) <= dp.getValue()) {
            double value = ((dp.getValue() - (dp2.getValue() * 2.0d)) - (dp3.getValue() * f)) / i;
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(dpArr);
            if (lastIndex >= 0) {
                double d = 0.0d;
                while (true) {
                    int i4 = i2 + 1;
                    int iRoundToInt = MathKt.roundToInt((i4 * value) - d);
                    dpArr[i2] = new Dp(iRoundToInt);
                    d += iRoundToInt;
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2 = i4;
                }
            }
        }
        return dpArr;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public int[] calculate(int i, int i2, int i3, int i4) {
        int[] iArr = new int[i4];
        double d = (i4 - 1) * i3;
        double d2 = i2 * 2.0d;
        double d3 = i;
        if (d + d2 <= d3) {
            double d4 = ((d3 - d2) - d) / i4;
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
            if (lastIndex >= 0) {
                double d5 = 0.0d;
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    int iRoundToInt = MathKt.roundToInt((i6 * d4) - d5);
                    iArr[i5] = iRoundToInt;
                    d5 += iRoundToInt;
                    if (i5 == lastIndex) {
                        break;
                    }
                    i5 = i6;
                }
            }
        }
        return iArr;
    }
}
