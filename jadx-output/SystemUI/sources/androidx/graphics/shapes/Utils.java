package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Utils {
    public static final long Zero = FloatFloatPair.m25constructorimpl(0.0f, 0.0f);
    public static final float FloatPi = 3.1415927f;
    public static final float TwoPi = 6.2831855f;

    /* renamed from: convex-b22R3LQ, reason: not valid java name */
    public static final boolean m4660convexb22R3LQ(long j, long j2, long j3) {
        long jM4647minusybeJwSQ = PointKt.m4647minusybeJwSQ(j2, j);
        long jM4647minusybeJwSQ2 = PointKt.m4647minusybeJwSQ(j3, j2);
        return (PointKt.m4646getYDnnuFBc(jM4647minusybeJwSQ2) * PointKt.m4645getXDnnuFBc(jM4647minusybeJwSQ)) - (PointKt.m4645getXDnnuFBc(jM4647minusybeJwSQ2) * PointKt.m4646getYDnnuFBc(jM4647minusybeJwSQ)) > 0.0f;
    }

    public static final void debugLog(String str, Function0 function0) {
    }

    public static final long directionVector(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (fSqrt > 0.0f) {
            return FloatFloatPair.m25constructorimpl(f / fSqrt, f2 / fSqrt);
        }
        Path$$ExternalSyntheticBUOutline0.m("Required distance greater than zero");
        return 0L;
    }

    public static final float findMinimum(float f, float f2, float f3, FindMinimumFunction findMinimumFunction) {
        while (f2 - f > f3) {
            float f4 = ((2.0f * f) + f2) / 3.0f;
            float f5 = ((2.0f * f2) + f) / 3.0f;
            if (findMinimumFunction.invoke() < findMinimumFunction.invoke()) {
                f2 = f5;
            } else {
                f = f4;
            }
        }
        return (f + f2) / 2.0f;
    }

    public static final float getFloatPi() {
        return FloatPi;
    }

    public static final float getTwoPi() {
        return TwoPi;
    }

    public static final long getZero() {
        return Zero;
    }

    public static final float interpolate(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static final float positiveModulo(float f) {
        return ((f % 1.0f) + 1.0f) % 1.0f;
    }

    /* renamed from: radialToCartesian-L6JJ3z0$default, reason: not valid java name */
    public static long m4661radialToCartesianL6JJ3z0$default(float f, float f2) {
        double d = f2;
        return PointKt.m4648plusybeJwSQ(PointKt.m4649timesso9K2fw(f, FloatFloatPair.m25constructorimpl((float) Math.cos(d), (float) Math.sin(d))), Zero);
    }
}
