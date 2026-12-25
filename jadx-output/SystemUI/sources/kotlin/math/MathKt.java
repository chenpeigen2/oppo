package kotlin.math;

import okio.Path$$ExternalSyntheticBUOutline0;

/* loaded from: classes2.dex */
public abstract class MathKt extends MathKt__MathHKt {
    public static int roundToInt(double d) {
        if (Double.isNaN(d)) {
            Path$$ExternalSyntheticBUOutline0.m("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static long roundToLong(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        Path$$ExternalSyntheticBUOutline0.m("Cannot round NaN value.");
        return 0L;
    }

    public static int roundToInt(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        Path$$ExternalSyntheticBUOutline0.m("Cannot round NaN value.");
        return 0;
    }
}
