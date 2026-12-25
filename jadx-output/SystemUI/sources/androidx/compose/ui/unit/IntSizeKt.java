package androidx.compose.ui.unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class IntSizeKt {
    /* renamed from: roundToIntSize-uvyYCjk, reason: not valid java name */
    public static final long m4578roundToIntSizeuvyYCjk(long j) {
        return (Math.round(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    /* renamed from: toIntRect-ozmzZPI, reason: not valid java name */
    public static final IntRect m4579toIntRectozmzZPI(long j) {
        return IntRectKt.m4571IntRectVbeCjmY(IntOffset.Companion.m4554getZeronOccac(), j);
    }

    /* renamed from: toIntSize-uvyYCjk, reason: not valid java name */
    public static final long m4580toIntSizeuvyYCjk(long j) {
        return (((int) Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (((int) Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    /* renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m4581toSizeozmzZPI(long j) {
        return (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }
}
