package com.coui.animatekit.core.calculator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ValueCalculator {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultImpls {
        public static boolean isFinished(ValueCalculator valueCalculator) {
            return false;
        }
    }

    CalculateResult calculate(long j);

    boolean isFinished();
}
