package androidx.compose.ui.geometry;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SizeKt {
    /* renamed from: getCenter-uvyYCjk, reason: not valid java name */
    public static final long m2880getCenteruvyYCjk(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* renamed from: takeOrElse-TmRCtEA, reason: not valid java name */
    public static final long m2881takeOrElseTmRCtEA(long j, Function0 function0) {
        return j != 9205357640488583168L ? j : ((Size) function0.invoke()).packedValue;
    }

    /* renamed from: toRect-uvyYCjk, reason: not valid java name */
    public static final Rect m2882toRectuvyYCjk(long j) {
        return RectKt.m2861Recttz77jQw(Offset.Companion.m2843getZeroF1C5BW0(), j);
    }
}
