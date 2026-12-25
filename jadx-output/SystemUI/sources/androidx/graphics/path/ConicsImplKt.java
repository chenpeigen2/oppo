package androidx.graphics.path;

import androidx.collection.FloatFloatPair;
import androidx.graphics.path.Conic;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ConicsImplKt {
    /* renamed from: add-HiPawso, reason: not valid java name */
    public static final void m4637addHiPawso(ArrayList arrayList, long j) {
        arrayList.add(Float.valueOf(m4638getXDnnuFBc(j)));
        arrayList.add(Float.valueOf(m4639getYDnnuFBc(j)));
    }

    public static final boolean between(float f, float f2, float f3) {
        return (f3 - f2) * (f - f2) <= 0.0f;
    }

    public static final float[] conicToQuadratics(float[] fArr, int i, float f, float f2) {
        Conic conic = new Conic(new FloatFloatPair[]{FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(fArr[i], fArr[i + 1])), FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(fArr[i + 2], fArr[i + 3])), FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(fArr[i + 4], fArr[i + 5]))}, f);
        int iComputeQuadraticCount = conic.computeQuadraticCount(f2);
        ArrayList<Float> arrayList = new ArrayList<>();
        conic.splitIntoQuadratics(arrayList, iComputeQuadraticCount);
        return CollectionsKt___CollectionsKt.toFloatArray(arrayList);
    }

    /* renamed from: getX-DnnuFBc, reason: not valid java name */
    public static final float m4638getXDnnuFBc(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: getY-DnnuFBc, reason: not valid java name */
    public static final float m4639getYDnnuFBc(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final void subdivide(Conic conic, ArrayList arrayList, int i) {
        if (i == 0) {
            m4637addHiPawso(arrayList, conic.getPoints()[1].packedValue);
            m4637addHiPawso(arrayList, conic.getPoints()[2].packedValue);
            return;
        }
        Conic.SplitResult splitResultSplit = conic.split();
        float fM4639getYDnnuFBc = m4639getYDnnuFBc(conic.getPoints()[0].packedValue);
        float fM4639getYDnnuFBc2 = m4639getYDnnuFBc(conic.getPoints()[2].packedValue);
        if (between(fM4639getYDnnuFBc, m4639getYDnnuFBc(conic.getPoints()[1].packedValue), fM4639getYDnnuFBc2)) {
            float fM4639getYDnnuFBc3 = m4639getYDnnuFBc(splitResultSplit.getA().getPoints()[2].packedValue);
            if (!between(fM4639getYDnnuFBc, fM4639getYDnnuFBc3, fM4639getYDnnuFBc2)) {
                float f = Math.abs(fM4639getYDnnuFBc3 - fM4639getYDnnuFBc) < Math.abs(fM4639getYDnnuFBc3 - fM4639getYDnnuFBc2) ? fM4639getYDnnuFBc : fM4639getYDnnuFBc2;
                splitResultSplit.getA().getPoints()[2] = FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(m4638getXDnnuFBc(splitResultSplit.getA().getPoints()[2].packedValue), f));
                splitResultSplit.getB().getPoints()[0] = FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(m4638getXDnnuFBc(splitResultSplit.getB().getPoints()[0].packedValue), f));
            }
            if (!between(fM4639getYDnnuFBc, m4639getYDnnuFBc(splitResultSplit.getA().getPoints()[1].packedValue), m4639getYDnnuFBc(splitResultSplit.getA().getPoints()[2].packedValue))) {
                splitResultSplit.getA().getPoints()[1] = FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(m4638getXDnnuFBc(splitResultSplit.getA().getPoints()[1].packedValue), fM4639getYDnnuFBc));
            }
            if (!between(m4639getYDnnuFBc(splitResultSplit.getB().getPoints()[0].packedValue), m4639getYDnnuFBc(splitResultSplit.getB().getPoints()[1].packedValue), fM4639getYDnnuFBc2)) {
                splitResultSplit.getB().getPoints()[1] = FloatFloatPair.m24boximpl(FloatFloatPair.m25constructorimpl(m4638getXDnnuFBc(splitResultSplit.getB().getPoints()[1].packedValue), fM4639getYDnnuFBc2));
            }
        }
        int i2 = i - 1;
        subdivide(splitResultSplit.getA(), arrayList, i2);
        subdivide(splitResultSplit.getB(), arrayList, i2);
    }
}
