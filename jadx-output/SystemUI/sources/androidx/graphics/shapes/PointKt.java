package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PointKt {
    /* renamed from: div-so9K2fw, reason: not valid java name */
    public static final long m4642divso9K2fw(float f, long j) {
        return FloatFloatPair.m25constructorimpl(m4645getXDnnuFBc(j) / f, m4646getYDnnuFBc(j) / f);
    }

    /* renamed from: dotProduct-ybeJwSQ, reason: not valid java name */
    public static final float m4643dotProductybeJwSQ(long j, long j2) {
        return (m4646getYDnnuFBc(j2) * m4646getYDnnuFBc(j)) + (m4645getXDnnuFBc(j2) * m4645getXDnnuFBc(j));
    }

    /* renamed from: getDistance-DnnuFBc, reason: not valid java name */
    public static final float m4644getDistanceDnnuFBc(long j) {
        return (float) Math.sqrt((m4646getYDnnuFBc(j) * m4646getYDnnuFBc(j)) + (m4645getXDnnuFBc(j) * m4645getXDnnuFBc(j)));
    }

    /* renamed from: getX-DnnuFBc, reason: not valid java name */
    public static final float m4645getXDnnuFBc(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: getY-DnnuFBc, reason: not valid java name */
    public static final float m4646getYDnnuFBc(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: minus-ybeJwSQ, reason: not valid java name */
    public static final long m4647minusybeJwSQ(long j, long j2) {
        return FloatFloatPair.m25constructorimpl(m4645getXDnnuFBc(j) - m4645getXDnnuFBc(j2), m4646getYDnnuFBc(j) - m4646getYDnnuFBc(j2));
    }

    /* renamed from: plus-ybeJwSQ, reason: not valid java name */
    public static final long m4648plusybeJwSQ(long j, long j2) {
        return FloatFloatPair.m25constructorimpl(m4645getXDnnuFBc(j2) + m4645getXDnnuFBc(j), m4646getYDnnuFBc(j2) + m4646getYDnnuFBc(j));
    }

    /* renamed from: times-so9K2fw, reason: not valid java name */
    public static final long m4649timesso9K2fw(float f, long j) {
        return FloatFloatPair.m25constructorimpl(m4645getXDnnuFBc(j) * f, m4646getYDnnuFBc(j) * f);
    }

    /* renamed from: transformed-so9K2fw, reason: not valid java name */
    public static final long m4650transformedso9K2fw(long j, PointTransformer pointTransformer) {
        long jMo1937transformXgqJiTY = pointTransformer.mo1937transformXgqJiTY(m4645getXDnnuFBc(j), m4646getYDnnuFBc(j));
        return FloatFloatPair.m25constructorimpl(Float.intBitsToFloat((int) (jMo1937transformXgqJiTY >> 32)), Float.intBitsToFloat((int) (jMo1937transformXgqJiTY & 4294967295L)));
    }
}
