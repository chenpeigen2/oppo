package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LengthMeasurer implements Measurer {
    /* renamed from: closestProgressTo-XgqJiTY, reason: not valid java name */
    public static long m4641closestProgressToXgqJiTY(Cubic cubic, float f) {
        long jM25constructorimpl = FloatFloatPair.m25constructorimpl(cubic.getAnchor0X(), cubic.getAnchor0Y());
        float f2 = 0.0f;
        int i = 1;
        float f3 = f;
        while (true) {
            float f4 = i / 3.0f;
            long jM4640pointOnCurveOOQOV4g$graphics_shapes = cubic.m4640pointOnCurveOOQOV4g$graphics_shapes(f4);
            float fM4644getDistanceDnnuFBc = PointKt.m4644getDistanceDnnuFBc(PointKt.m4647minusybeJwSQ(jM4640pointOnCurveOOQOV4g$graphics_shapes, jM25constructorimpl));
            if (fM4644getDistanceDnnuFBc >= f3) {
                return FloatFloatPair.m25constructorimpl(f4 - ((1.0f - (f3 / fM4644getDistanceDnnuFBc)) / 3.0f), f);
            }
            f3 -= fM4644getDistanceDnnuFBc;
            f2 += fM4644getDistanceDnnuFBc;
            if (i == 3) {
                return FloatFloatPair.m25constructorimpl(1.0f, f2);
            }
            i++;
            jM25constructorimpl = jM4640pointOnCurveOOQOV4g$graphics_shapes;
        }
    }

    @Override // androidx.graphics.shapes.Measurer
    public float findCubicCutPoint(Cubic cubic, float f) {
        return Float.intBitsToFloat((int) (m4641closestProgressToXgqJiTY(cubic, f) >> 32));
    }

    @Override // androidx.graphics.shapes.Measurer
    public float measureCubic(Cubic cubic) {
        return Float.intBitsToFloat((int) (m4641closestProgressToXgqJiTY(cubic, Float.POSITIVE_INFINITY) & 4294967295L));
    }
}
