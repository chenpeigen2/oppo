package kotlin.ranges;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class RangesKt__RangesKt {
    public static final void checkStepIsPositive(boolean z, Number number) {
        if (z) {
            return;
        }
        RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(number, "Step must be positive, was: ");
    }

    public static final ClosedFloatingPointRange rangeTo(double d, double d2) {
        ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange();
        closedDoubleRange._start = d;
        closedDoubleRange._endInclusive = d2;
        VarHandle.storeStoreFence();
        return closedDoubleRange;
    }

    public static final OpenEndRange rangeUntil(double d, double d2) {
        OpenEndDoubleRange openEndDoubleRange = new OpenEndDoubleRange();
        openEndDoubleRange._start = d;
        openEndDoubleRange._endExclusive = d2;
        VarHandle.storeStoreFence();
        return openEndDoubleRange;
    }

    public static <T extends Comparable<? super T>> ClosedRange rangeTo(T t, T t2) {
        return new ComparableRange(t, t2);
    }

    public static final <T extends Comparable<? super T>> OpenEndRange rangeUntil(T t, T t2) {
        return new ComparableOpenEndRange(t, t2);
    }

    public static ClosedFloatingPointRange rangeTo(float f, float f2) {
        ClosedFloatRange closedFloatRange = new ClosedFloatRange();
        closedFloatRange._start = f;
        closedFloatRange._endInclusive = f2;
        VarHandle.storeStoreFence();
        return closedFloatRange;
    }

    public static final OpenEndRange rangeUntil(float f, float f2) {
        OpenEndFloatRange openEndFloatRange = new OpenEndFloatRange();
        openEndFloatRange._start = f;
        openEndFloatRange._endExclusive = f2;
        VarHandle.storeStoreFence();
        return openEndFloatRange;
    }
}
