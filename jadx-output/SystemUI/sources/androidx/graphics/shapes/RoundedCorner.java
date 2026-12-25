package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RoundedCorner {
    public long center;
    public final float cornerRadius;
    public final float cosAngle;
    public final long d1;
    public final long d2;
    public final float expectedRoundCut;
    public final long p0;
    public final long p1;
    public final long p2;
    private final CornerRounding rounding;
    public final float sinAngle;
    public final float smoothing;

    public RoundedCorner(long j, long j2, long j3, CornerRounding cornerRounding) {
        this.p0 = j;
        this.p1 = j2;
        this.p2 = j3;
        this.rounding = cornerRounding;
        long jM4647minusybeJwSQ = PointKt.m4647minusybeJwSQ(j, j2);
        long jM4647minusybeJwSQ2 = PointKt.m4647minusybeJwSQ(j3, j2);
        float fM4644getDistanceDnnuFBc = PointKt.m4644getDistanceDnnuFBc(jM4647minusybeJwSQ);
        float fM4644getDistanceDnnuFBc2 = PointKt.m4644getDistanceDnnuFBc(jM4647minusybeJwSQ2);
        if (fM4644getDistanceDnnuFBc <= 0.0f || fM4644getDistanceDnnuFBc2 <= 0.0f) {
            this.d1 = FloatFloatPair.m25constructorimpl(0.0f, 0.0f);
            this.d2 = FloatFloatPair.m25constructorimpl(0.0f, 0.0f);
            this.cornerRadius = 0.0f;
            this.smoothing = 0.0f;
            this.cosAngle = 0.0f;
            this.sinAngle = 0.0f;
            this.expectedRoundCut = 0.0f;
        } else {
            long jM4642divso9K2fw = PointKt.m4642divso9K2fw(fM4644getDistanceDnnuFBc, jM4647minusybeJwSQ);
            this.d1 = jM4642divso9K2fw;
            long jM4642divso9K2fw2 = PointKt.m4642divso9K2fw(fM4644getDistanceDnnuFBc2, jM4647minusybeJwSQ2);
            this.d2 = jM4642divso9K2fw2;
            float radius = cornerRounding != null ? cornerRounding.getRadius() : 0.0f;
            this.cornerRadius = radius;
            this.smoothing = cornerRounding != null ? cornerRounding.getSmoothing() : 0.0f;
            float fM4643dotProductybeJwSQ = PointKt.m4643dotProductybeJwSQ(jM4642divso9K2fw, jM4642divso9K2fw2);
            this.cosAngle = fM4643dotProductybeJwSQ;
            float f = Utils.FloatPi;
            float fSqrt = (float) Math.sqrt(1.0f - (fM4643dotProductybeJwSQ * fM4643dotProductybeJwSQ));
            this.sinAngle = fSqrt;
            this.expectedRoundCut = ((double) fSqrt) > 0.001d ? ((fM4643dotProductybeJwSQ + 1.0f) * radius) / fSqrt : 0.0f;
        }
        this.center = FloatFloatPair.m25constructorimpl(0.0f, 0.0f);
    }

    /* renamed from: computeFlankingCurve-oAJzIJU, reason: not valid java name */
    public static Cubic m4651computeFlankingCurveoAJzIJU(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        long jM4647minusybeJwSQ = PointKt.m4647minusybeJwSQ(j2, j);
        float fM4644getDistanceDnnuFBc = PointKt.m4644getDistanceDnnuFBc(jM4647minusybeJwSQ);
        FloatFloatPair floatFloatPairM24boximpl = null;
        if (fM4644getDistanceDnnuFBc <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Can't get the direction of a 0-length vector");
            return null;
        }
        long jM4642divso9K2fw = PointKt.m4642divso9K2fw(fM4644getDistanceDnnuFBc, jM4647minusybeJwSQ);
        long jM4648plusybeJwSQ = PointKt.m4648plusybeJwSQ(j, PointKt.m4649timesso9K2fw(1.0f + f2, PointKt.m4649timesso9K2fw(f, jM4642divso9K2fw)));
        long jM4642divso9K2fw2 = PointKt.m4642divso9K2fw(2.0f, PointKt.m4648plusybeJwSQ(j3, j4));
        long jM25constructorimpl = FloatFloatPair.m25constructorimpl(Utils.interpolate(PointKt.m4645getXDnnuFBc(j3), PointKt.m4645getXDnnuFBc(jM4642divso9K2fw2), f2), Utils.interpolate(PointKt.m4646getYDnnuFBc(j3), PointKt.m4646getYDnnuFBc(jM4642divso9K2fw2), f2));
        long jM4648plusybeJwSQ2 = PointKt.m4648plusybeJwSQ(j5, PointKt.m4649timesso9K2fw(f3, Utils.directionVector(PointKt.m4645getXDnnuFBc(jM25constructorimpl) - PointKt.m4645getXDnnuFBc(j5), PointKt.m4646getYDnnuFBc(jM25constructorimpl) - PointKt.m4646getYDnnuFBc(j5))));
        long jM4647minusybeJwSQ2 = PointKt.m4647minusybeJwSQ(jM4648plusybeJwSQ2, j5);
        long jM25constructorimpl2 = FloatFloatPair.m25constructorimpl(-PointKt.m4646getYDnnuFBc(jM4647minusybeJwSQ2), PointKt.m4645getXDnnuFBc(jM4647minusybeJwSQ2));
        long jM25constructorimpl3 = FloatFloatPair.m25constructorimpl(-PointKt.m4646getYDnnuFBc(jM25constructorimpl2), PointKt.m4645getXDnnuFBc(jM25constructorimpl2));
        float fM4643dotProductybeJwSQ = PointKt.m4643dotProductybeJwSQ(jM4642divso9K2fw, jM25constructorimpl3);
        if (Math.abs(fM4643dotProductybeJwSQ) >= 1.0E-4f) {
            float fM4643dotProductybeJwSQ2 = PointKt.m4643dotProductybeJwSQ(PointKt.m4647minusybeJwSQ(jM4648plusybeJwSQ2, j2), jM25constructorimpl3);
            if (Math.abs(fM4643dotProductybeJwSQ) >= Math.abs(fM4643dotProductybeJwSQ2) * 1.0E-4f) {
                floatFloatPairM24boximpl = FloatFloatPair.m24boximpl(PointKt.m4648plusybeJwSQ(j2, PointKt.m4649timesso9K2fw(fM4643dotProductybeJwSQ2 / fM4643dotProductybeJwSQ, jM4642divso9K2fw)));
            }
        }
        long j6 = floatFloatPairM24boximpl != null ? floatFloatPairM24boximpl.packedValue : j3;
        long jM4642divso9K2fw3 = PointKt.m4642divso9K2fw(3.0f, PointKt.m4648plusybeJwSQ(jM4648plusybeJwSQ, PointKt.m4649timesso9K2fw(2.0f, j6)));
        return new Cubic(new float[]{PointKt.m4645getXDnnuFBc(jM4648plusybeJwSQ), PointKt.m4646getYDnnuFBc(jM4648plusybeJwSQ), PointKt.m4645getXDnnuFBc(jM4642divso9K2fw3), PointKt.m4646getYDnnuFBc(jM4642divso9K2fw3), PointKt.m4645getXDnnuFBc(j6), PointKt.m4646getYDnnuFBc(j6), PointKt.m4645getXDnnuFBc(jM4648plusybeJwSQ2), PointKt.m4646getYDnnuFBc(jM4648plusybeJwSQ2)});
    }

    public final float calculateActualSmoothingValue(float f) {
        float expectedCut = getExpectedCut();
        float f2 = this.smoothing;
        if (f > expectedCut) {
            return f2;
        }
        float f3 = this.expectedRoundCut;
        if (f > f3) {
            return ((f - f3) * f2) / (getExpectedCut() - f3);
        }
        return 0.0f;
    }

    /* renamed from: getCenter-1ufDz9w, reason: not valid java name */
    public final long m4652getCenter1ufDz9w() {
        return this.center;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getCosAngle() {
        return this.cosAngle;
    }

    public final List<Cubic> getCubics(float f, float f2) {
        float fMin = Math.min(f, f2);
        float f3 = this.expectedRoundCut;
        long j = this.p1;
        if (f3 >= 1.0E-4f && fMin >= 1.0E-4f) {
            float f4 = this.cornerRadius;
            if (f4 >= 1.0E-4f) {
                float fMin2 = Math.min(fMin, f3);
                float fCalculateActualSmoothingValue = calculateActualSmoothingValue(f);
                float fCalculateActualSmoothingValue2 = calculateActualSmoothingValue(f2);
                float f5 = (f4 * fMin2) / f3;
                float f6 = Utils.FloatPi;
                float fSqrt = (float) Math.sqrt((fMin2 * fMin2) + (f5 * f5));
                long j2 = this.d1;
                long j3 = this.d2;
                long jM4642divso9K2fw = PointKt.m4642divso9K2fw(2.0f, PointKt.m4648plusybeJwSQ(j2, j3));
                float fM4644getDistanceDnnuFBc = PointKt.m4644getDistanceDnnuFBc(jM4642divso9K2fw);
                if (fM4644getDistanceDnnuFBc <= 0.0f) {
                    Path$$ExternalSyntheticBUOutline0.m("Can't get the direction of a 0-length vector");
                    return null;
                }
                this.center = PointKt.m4648plusybeJwSQ(j, PointKt.m4649timesso9K2fw(fSqrt, PointKt.m4642divso9K2fw(fM4644getDistanceDnnuFBc, jM4642divso9K2fw)));
                long jM4648plusybeJwSQ = PointKt.m4648plusybeJwSQ(j, PointKt.m4649timesso9K2fw(fMin2, j2));
                long jM4648plusybeJwSQ2 = PointKt.m4648plusybeJwSQ(j, PointKt.m4649timesso9K2fw(fMin2, j3));
                Cubic cubicM4651computeFlankingCurveoAJzIJU = m4651computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue, this.p1, this.p0, jM4648plusybeJwSQ, jM4648plusybeJwSQ2, this.center, f5);
                Cubic cubicReverse = m4651computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue2, this.p1, this.p2, jM4648plusybeJwSQ2, jM4648plusybeJwSQ, this.center, f5).reverse();
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Cubic[]{cubicM4651computeFlankingCurveoAJzIJU, Cubic.Companion.circularArc(PointKt.m4645getXDnnuFBc(this.center), PointKt.m4646getYDnnuFBc(this.center), cubicM4651computeFlankingCurveoAJzIJU.getAnchor1X(), cubicM4651computeFlankingCurveoAJzIJU.getAnchor1Y(), cubicReverse.getAnchor0X(), cubicReverse.getAnchor0Y()), cubicReverse});
            }
        }
        this.center = j;
        return CollectionsKt__CollectionsJVMKt.listOf(Cubic.Companion.straightLine(PointKt.m4645getXDnnuFBc(j), PointKt.m4646getYDnnuFBc(j), PointKt.m4645getXDnnuFBc(j), PointKt.m4646getYDnnuFBc(j)));
    }

    /* renamed from: getD1-1ufDz9w, reason: not valid java name */
    public final long m4653getD11ufDz9w() {
        return this.d1;
    }

    /* renamed from: getD2-1ufDz9w, reason: not valid java name */
    public final long m4654getD21ufDz9w() {
        return this.d2;
    }

    public final float getExpectedCut() {
        return (1.0f + this.smoothing) * this.expectedRoundCut;
    }

    public final float getExpectedRoundCut() {
        return this.expectedRoundCut;
    }

    /* renamed from: getP0-1ufDz9w, reason: not valid java name */
    public final long m4655getP01ufDz9w() {
        return this.p0;
    }

    /* renamed from: getP1-1ufDz9w, reason: not valid java name */
    public final long m4656getP11ufDz9w() {
        return this.p1;
    }

    /* renamed from: getP2-1ufDz9w, reason: not valid java name */
    public final long m4657getP21ufDz9w() {
        return this.p2;
    }

    public final CornerRounding getRounding() {
        return this.rounding;
    }

    public final float getSinAngle() {
        return this.sinAngle;
    }

    public final float getSmoothing() {
        return this.smoothing;
    }

    /* renamed from: setCenter-DnnuFBc, reason: not valid java name */
    public final void m4658setCenterDnnuFBc(long j) {
        this.center = j;
    }

    public final List<Cubic> getCubics(float f) {
        return getCubics(f, f);
    }
}
