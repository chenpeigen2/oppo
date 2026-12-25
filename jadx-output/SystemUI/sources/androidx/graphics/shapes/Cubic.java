package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class Cubic {
    public static final Companion Companion = new Companion();
    private final float[] points;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Cubic circularArc(float f, float f2, float f3, float f4, float f5, float f6) {
            long jDirectionVector = Utils.directionVector(f3 - f, f4 - f2);
            float f7 = f5 - f;
            float f8 = f6 - f2;
            long jDirectionVector2 = Utils.directionVector(f7, f8);
            long jM25constructorimpl = FloatFloatPair.m25constructorimpl(-PointKt.m4646getYDnnuFBc(jDirectionVector), PointKt.m4645getXDnnuFBc(jDirectionVector));
            long jM25constructorimpl2 = FloatFloatPair.m25constructorimpl(-PointKt.m4646getYDnnuFBc(jDirectionVector2), PointKt.m4645getXDnnuFBc(jDirectionVector2));
            boolean z = (PointKt.m4646getYDnnuFBc(jM25constructorimpl) * f8) + (PointKt.m4645getXDnnuFBc(jM25constructorimpl) * f7) >= 0.0f;
            float fM4643dotProductybeJwSQ = PointKt.m4643dotProductybeJwSQ(jDirectionVector, jDirectionVector2);
            if (fM4643dotProductybeJwSQ > 0.999f) {
                return straightLine(f3, f4, f5, f6);
            }
            float fSqrt = (((((float) Math.sqrt(2.0f * r5)) - ((float) Math.sqrt(1.0f - (fM4643dotProductybeJwSQ * fM4643dotProductybeJwSQ)))) * ((((float) Math.sqrt((r3 * r3) + (r2 * r2))) * 4.0f) / 3.0f)) / (1.0f - fM4643dotProductybeJwSQ)) * (z ? 1.0f : -1.0f);
            return CubicKt.Cubic(f3, f4, (PointKt.m4645getXDnnuFBc(jM25constructorimpl) * fSqrt) + f3, (PointKt.m4646getYDnnuFBc(jM25constructorimpl) * fSqrt) + f4, f5 - (PointKt.m4645getXDnnuFBc(jM25constructorimpl2) * fSqrt), f6 - (PointKt.m4646getYDnnuFBc(jM25constructorimpl2) * fSqrt), f5, f6);
        }

        public final Cubic empty$graphics_shapes(float f, float f2) {
            return CubicKt.Cubic(f, f2, f, f2, f, f2, f, f2);
        }

        public final Cubic straightLine(float f, float f2, float f3, float f4) {
            return CubicKt.Cubic(f, f2, Utils.interpolate(f, f3, 0.33333334f), Utils.interpolate(f2, f4, 0.33333334f), Utils.interpolate(f, f3, 0.6666667f), Utils.interpolate(f2, f4, 0.6666667f), f3, f4);
        }
    }

    public Cubic(float[] fArr) {
        this.points = fArr;
        if (fArr.length == 8) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Points array size should be 8");
        throw null;
    }

    public static final Cubic circularArc(float f, float f2, float f3, float f4, float f5, float f6) {
        return Companion.circularArc(f, f2, f3, f4, f5, f6);
    }

    public static final Cubic straightLine(float f, float f2, float f3, float f4) {
        return Companion.straightLine(f, f2, f3, f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c9  */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void calculateBounds$graphics_shapes(float[] r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.Cubic.calculateBounds$graphics_shapes(float[], boolean):void");
    }

    public final boolean convexTo$graphics_shapes(Cubic cubic) {
        return Utils.m4660convexb22R3LQ(FloatFloatPair.m25constructorimpl(getAnchor0X(), getAnchor0Y()), FloatFloatPair.m25constructorimpl(getAnchor1X(), getAnchor1Y()), FloatFloatPair.m25constructorimpl(cubic.getAnchor1X(), cubic.getAnchor1Y()));
    }

    public final Cubic div(float f) {
        return times(1.0f / f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Cubic) {
            return Arrays.equals(this.points, ((Cubic) obj).points);
        }
        return false;
    }

    public final float getAnchor0X() {
        return this.points[0];
    }

    public final float getAnchor0Y() {
        return this.points[1];
    }

    public final float getAnchor1X() {
        return this.points[6];
    }

    public final float getAnchor1Y() {
        return this.points[7];
    }

    public final float getControl0X() {
        return this.points[2];
    }

    public final float getControl0Y() {
        return this.points[3];
    }

    public final float getControl1X() {
        return this.points[4];
    }

    public final float getControl1Y() {
        return this.points[5];
    }

    public final float[] getPoints$graphics_shapes() {
        return this.points;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.points);
    }

    public final Cubic plus(Cubic cubic) {
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = this.points[i] + cubic.points[i];
        }
        return new Cubic(fArr);
    }

    /* renamed from: pointOnCurve-OOQOV4g$graphics_shapes, reason: not valid java name */
    public final long m4640pointOnCurveOOQOV4g$graphics_shapes(float f) {
        float f2 = 1.0f - f;
        float f3 = f2 * f2 * f2;
        float f4 = 3.0f * f;
        float f5 = f4 * f2 * f2;
        float f6 = f4 * f * f2;
        float control1X = (getControl1X() * f6) + (getControl0X() * f5) + (getAnchor0X() * f3);
        float f7 = f * f * f;
        return FloatFloatPair.m25constructorimpl((getAnchor1X() * f7) + control1X, (getAnchor1Y() * f7) + (getControl1Y() * f6) + (getControl0Y() * f5) + (getAnchor0Y() * f3));
    }

    public final Cubic reverse() {
        return CubicKt.Cubic(getAnchor1X(), getAnchor1Y(), getControl1X(), getControl1Y(), getControl0X(), getControl0Y(), getAnchor0X(), getAnchor0Y());
    }

    public final Pair<Cubic, Cubic> split(float f) {
        float f2 = 1.0f - f;
        long jM4640pointOnCurveOOQOV4g$graphics_shapes = m4640pointOnCurveOOQOV4g$graphics_shapes(f);
        float f3 = f2 * f2;
        float f4 = 2.0f * f2 * f;
        float f5 = f * f;
        return TuplesKt.to(CubicKt.Cubic(getAnchor0X(), getAnchor0Y(), (getAnchor0X() * f2) + (getControl0X() * f), (getAnchor0Y() * f2) + (getControl0Y() * f), (getControl1X() * f5) + (getControl0X() * f4) + (getAnchor0X() * f3), (getControl1Y() * f5) + (getControl0Y() * f4) + (getAnchor0Y() * f3), PointKt.m4645getXDnnuFBc(jM4640pointOnCurveOOQOV4g$graphics_shapes), PointKt.m4646getYDnnuFBc(jM4640pointOnCurveOOQOV4g$graphics_shapes)), CubicKt.Cubic(PointKt.m4645getXDnnuFBc(jM4640pointOnCurveOOQOV4g$graphics_shapes), PointKt.m4646getYDnnuFBc(jM4640pointOnCurveOOQOV4g$graphics_shapes), (getAnchor1X() * f5) + (getControl1X() * f4) + (getControl0X() * f3), (getAnchor1Y() * f5) + (getControl1Y() * f4) + (getControl0Y() * f3), (getAnchor1X() * f) + (getControl1X() * f2), (getAnchor1Y() * f) + (getControl1Y() * f2), getAnchor1X(), getAnchor1Y()));
    }

    public final Cubic times(float f) {
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = this.points[i] * f;
        }
        return new Cubic(fArr);
    }

    public String toString() {
        return "anchor0: (" + getAnchor0X() + ", " + getAnchor0Y() + ") control0: (" + getControl0X() + ", " + getControl0Y() + "), control1: (" + getControl1X() + ", " + getControl1Y() + "), anchor1: (" + getAnchor1X() + ", " + getAnchor1Y() + ')';
    }

    public final Cubic transformed(PointTransformer pointTransformer) {
        MutableCubic mutableCubic = new MutableCubic();
        ArraysKt___ArraysJvmKt.copyInto$default(0, 14, this.points, mutableCubic.getPoints$graphics_shapes());
        mutableCubic.transform(pointTransformer);
        return mutableCubic;
    }

    public final boolean zeroLength$graphics_shapes() {
        return Math.abs(getAnchor0X() - getAnchor1X()) < 1.0E-4f && Math.abs(getAnchor0Y() - getAnchor1Y()) < 1.0E-4f;
    }

    public final Cubic div(int i) {
        return div(i);
    }

    public final Cubic times(int i) {
        return times(i);
    }
}
