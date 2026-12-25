package androidx.graphics.path;

import androidx.collection.FloatFloatPair;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Conic {
    private final FloatFloatPair[] points;
    public final float weight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SplitResult {
        private final Conic a;
        private final Conic b;

        public SplitResult(Conic conic, Conic conic2) {
            this.a = conic;
            this.b = conic2;
        }

        public final Conic getA() {
            return this.a;
        }

        public final Conic getB() {
            return this.b;
        }
    }

    public Conic(FloatFloatPair[] floatFloatPairArr, float f) {
        this.points = floatFloatPairArr;
        this.weight = f;
    }

    public final int commonFinitePointCheck(ArrayList<Float> arrayList, int i) {
        int i2 = 1 << i;
        Iterator<Float> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Math.abs(it.next().floatValue()) > Float.MAX_VALUE) {
                int size = arrayList.size() / 2;
                long j = this.points[1].packedValue;
                for (int i3 = 1; i3 < size; i3++) {
                    int i4 = i3 * 2;
                    arrayList.set(i4, Float.valueOf(ConicsImplKt.m4638getXDnnuFBc(j)));
                    arrayList.set(i4 + 1, Float.valueOf(ConicsImplKt.m4639getYDnnuFBc(j)));
                }
            }
        }
        return i2;
    }

    public final int computeQuadraticCount(float f) {
        float f2 = this.weight - 1.0f;
        float f3 = f2 / ((f2 + 2.0f) * 4.0f);
        int i = 0;
        float fM4638getXDnnuFBc = (ConicsImplKt.m4638getXDnnuFBc(this.points[2].packedValue) + (ConicsImplKt.m4638getXDnnuFBc(this.points[0].packedValue) - (ConicsImplKt.m4638getXDnnuFBc(this.points[1].packedValue) * 2.0f))) * f3;
        float fM4639getYDnnuFBc = (ConicsImplKt.m4639getYDnnuFBc(this.points[2].packedValue) + (ConicsImplKt.m4639getYDnnuFBc(this.points[0].packedValue) - (ConicsImplKt.m4639getYDnnuFBc(this.points[1].packedValue) * 2.0f))) * f3;
        float fSqrt = (float) Math.sqrt((fM4639getYDnnuFBc * fM4639getYDnnuFBc) + (fM4638getXDnnuFBc * fM4638getXDnnuFBc));
        while (i < 5 && fSqrt > f) {
            fSqrt *= 0.25f;
            i++;
        }
        return i;
    }

    public final FloatFloatPair[] getPoints() {
        return this.points;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final SplitResult split() {
        float f = this.weight;
        long jM25constructorimpl = FloatFloatPair.m25constructorimpl(1.0f / (f + 1.0f), 1.0f / (f + 1.0f));
        float fSqrt = (float) Math.sqrt((f * 0.5f) + 0.5f);
        FloatFloatPair[] floatFloatPairArr = this.points;
        long j = floatFloatPairArr[0].packedValue;
        long j2 = floatFloatPairArr[1].packedValue;
        long j3 = floatFloatPairArr[2].packedValue;
        long jM25constructorimpl2 = FloatFloatPair.m25constructorimpl(f, f);
        long jM25constructorimpl3 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(j2) * ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl2), ConicsImplKt.m4639getYDnnuFBc(j2) * ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl2));
        long jM25constructorimpl4 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl3) + ConicsImplKt.m4638getXDnnuFBc(j), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl3) + ConicsImplKt.m4639getYDnnuFBc(j));
        long jM25constructorimpl5 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl3) + ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl4), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl3) + ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl4));
        long jM25constructorimpl6 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(j3) + ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl5), ConicsImplKt.m4639getYDnnuFBc(j3) + ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl5));
        long jM25constructorimpl7 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl) * ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl6), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl) * ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl6));
        long jM25constructorimpl8 = FloatFloatPair.m25constructorimpl(0.5f, 0.5f);
        long jM25constructorimpl9 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl8) * ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl7), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl8) * ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl7));
        if (Math.abs(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl9)) > Float.MAX_VALUE || Math.abs(ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl9)) > Float.MAX_VALUE) {
            double d = f;
            double d2 = 2.0d * d;
            double d3 = (1.0d / (d + 1.0d)) * 0.5d;
            jM25constructorimpl9 = FloatFloatPair.m25constructorimpl((float) (((ConicsImplKt.m4638getXDnnuFBc(j2) * d2) + ConicsImplKt.m4638getXDnnuFBc(j) + ConicsImplKt.m4638getXDnnuFBc(j3)) * d3), (float) (((ConicsImplKt.m4639getYDnnuFBc(j2) * d2) + ConicsImplKt.m4639getYDnnuFBc(j) + ConicsImplKt.m4639getYDnnuFBc(j3)) * d3));
        }
        FloatFloatPair floatFloatPairM24boximpl = FloatFloatPair.m24boximpl(j);
        long jM25constructorimpl10 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl3) + ConicsImplKt.m4638getXDnnuFBc(j), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl3) + ConicsImplKt.m4639getYDnnuFBc(j));
        Conic conic = new Conic(new FloatFloatPair[]{floatFloatPairM24boximpl, FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl) * ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl10), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl) * ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl10))), FloatFloatPair.m24boximpl(jM25constructorimpl9)}, fSqrt);
        FloatFloatPair floatFloatPairM24boximpl2 = FloatFloatPair.m24boximpl(jM25constructorimpl9);
        long jM25constructorimpl11 = FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(j3) + ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl3), ConicsImplKt.m4639getYDnnuFBc(j3) + ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl3));
        return new SplitResult(conic, new Conic(new FloatFloatPair[]{floatFloatPairM24boximpl2, FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl) * ConicsImplKt.m4638getXDnnuFBc(jM25constructorimpl11), ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl) * ConicsImplKt.m4639getYDnnuFBc(jM25constructorimpl11))), FloatFloatPair.m24boximpl(j3)}, fSqrt));
    }

    public final int splitIntoQuadratics(ArrayList<Float> arrayList, int i) {
        ConicsImplKt.m4637addHiPawso(arrayList, this.points[0].packedValue);
        ConicsImplKt.subdivide(this, arrayList, i);
        return commonFinitePointCheck(arrayList, i);
    }
}
