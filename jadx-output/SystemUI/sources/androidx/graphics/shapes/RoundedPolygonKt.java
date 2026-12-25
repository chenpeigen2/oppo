package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.graphics.shapes.Feature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RoundedPolygonKt {
    public static final RoundedPolygon RoundedPolygon(float[] fArr, CornerRounding cornerRounding, List<CornerRounding> list, float f, float f2) {
        CornerRounding cornerRounding2;
        Float fValueOf = Float.valueOf(1.0f);
        if (fArr.length < 6) {
            Path$$ExternalSyntheticBUOutline0.m("Polygons must have at least 3 vertices");
            return null;
        }
        if (fArr.length % 2 == 1) {
            Path$$ExternalSyntheticBUOutline0.m("The vertices array should have even size");
            return null;
        }
        if (list != null && list.size() * 2 != fArr.length) {
            Path$$ExternalSyntheticBUOutline0.m("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = fArr.length / 2;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            CornerRounding cornerRounding3 = (list == null || (cornerRounding2 = list.get(i2)) == null) ? cornerRounding : cornerRounding2;
            int i3 = (((i2 + length) - 1) % length) * 2;
            int i4 = i2 + 1;
            int i5 = (i4 % length) * 2;
            int i6 = i2 * 2;
            arrayList2.add(new RoundedCorner(FloatFloatPair.m25constructorimpl(fArr[i3], fArr[i3 + 1]), FloatFloatPair.m25constructorimpl(fArr[i6], fArr[i6 + 1]), FloatFloatPair.m25constructorimpl(fArr[i5], fArr[i5 + 1]), cornerRounding3));
            i2 = i4;
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, length);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        IntIterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            int i7 = (iNextInt + 1) % length;
            float expectedRoundCut = ((RoundedCorner) arrayList2.get(i7)).getExpectedRoundCut() + ((RoundedCorner) arrayList2.get(iNextInt)).getExpectedRoundCut();
            float expectedCut = ((RoundedCorner) arrayList2.get(i7)).getExpectedCut() + ((RoundedCorner) arrayList2.get(iNextInt)).getExpectedCut();
            int i8 = iNextInt * 2;
            float f3 = fArr[i8];
            float f4 = fArr[i8 + 1];
            int i9 = i7 * 2;
            float f5 = f3 - fArr[i9];
            float f6 = f4 - fArr[i9 + 1];
            float f7 = Utils.FloatPi;
            float fSqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
            arrayList3.add(expectedRoundCut > fSqrt ? TuplesKt.to(Float.valueOf(fSqrt / expectedRoundCut), Float.valueOf(0.0f)) : expectedCut > fSqrt ? TuplesKt.to(fValueOf, Float.valueOf((fSqrt - expectedRoundCut) / (expectedCut - expectedRoundCut))) : TuplesKt.to(fValueOf, fValueOf));
        }
        for (int i10 = 0; i10 < length; i10++) {
            float[] fArrCopyOf = new float[2];
            int i11 = 0;
            int i12 = 0;
            while (i11 < 2) {
                Pair pair = (Pair) arrayList3.get((((i10 + length) - 1) + i11) % length);
                float expectedCut2 = ((((RoundedCorner) arrayList2.get(i10)).getExpectedCut() - ((RoundedCorner) arrayList2.get(i10)).getExpectedRoundCut()) * ((Number) pair.component2()).floatValue()) + (((RoundedCorner) arrayList2.get(i10)).getExpectedRoundCut() * ((Number) pair.component1()).floatValue());
                int i13 = i12 + 1;
                if (fArrCopyOf.length < i13) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i13, (fArrCopyOf.length * 3) / 2));
                }
                fArrCopyOf[i12] = expectedCut2;
                i11++;
                i12 = i13;
            }
            RoundedCorner roundedCorner = (RoundedCorner) arrayList2.get(i10);
            if (i12 <= 0) {
                RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
            }
            float f8 = fArrCopyOf[0];
            if (1 >= i12) {
                RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
            }
            arrayList.add(roundedCorner.getCubics(f8, fArrCopyOf[1]));
        }
        ArrayList arrayList4 = new ArrayList();
        while (i < length) {
            int i14 = i + 1;
            int i15 = i14 % length;
            int i16 = i * 2;
            long jM25constructorimpl = FloatFloatPair.m25constructorimpl(fArr[i16], fArr[i16 + 1]);
            int i17 = (((i + length) - 1) % length) * 2;
            long jM25constructorimpl2 = FloatFloatPair.m25constructorimpl(fArr[i17], fArr[i17 + 1]);
            int i18 = i15 * 2;
            arrayList4.add(new Feature.Corner((List) arrayList.get(i), Utils.m4660convexb22R3LQ(jM25constructorimpl2, jM25constructorimpl, FloatFloatPair.m25constructorimpl(fArr[i18], fArr[i18 + 1]))));
            arrayList4.add(new Feature.Edge(CollectionsKt__CollectionsJVMKt.listOf(Cubic.Companion.straightLine(((Cubic) CollectionsKt___CollectionsKt.last((List) arrayList.get(i))).getAnchor1X(), ((Cubic) CollectionsKt___CollectionsKt.last((List) arrayList.get(i))).getAnchor1Y(), ((Cubic) CollectionsKt___CollectionsKt.first((List) arrayList.get(i15))).getAnchor0X(), ((Cubic) CollectionsKt___CollectionsKt.first((List) arrayList.get(i15))).getAnchor0Y()))));
            i = i14;
        }
        long jCalculateCenter = (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) ? calculateCenter(fArr) : FloatFloatPair.m25constructorimpl(f, f2);
        return RoundedPolygon(arrayList4, Float.intBitsToFloat((int) (jCalculateCenter >> 32)), Float.intBitsToFloat((int) (jCalculateCenter & 4294967295L)));
    }

    public static /* synthetic */ RoundedPolygon RoundedPolygon$default(int i, float f, float f2, float f3, CornerRounding cornerRounding, List list, int i2) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        float f4 = f;
        float f5 = (i2 & 4) != 0 ? 0.0f : f2;
        float f6 = (i2 & 8) != 0 ? 0.0f : f3;
        if ((i2 & 16) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        CornerRounding cornerRounding2 = cornerRounding;
        if ((i2 & 32) != 0) {
            list = null;
        }
        return RoundedPolygon(i, f4, f5, f6, cornerRounding2, list);
    }

    public static final long calculateCenter(float[] fArr) {
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        return FloatFloatPair.m25constructorimpl(f / (fArr.length / 2), f2 / (fArr.length / 2));
    }

    public static /* synthetic */ RoundedPolygon RoundedPolygon$default(float[] fArr, CornerRounding cornerRounding, List list, float f, float f2, int i) {
        if ((i & 2) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            f = Float.MIN_VALUE;
        }
        if ((i & 16) != 0) {
            f2 = Float.MIN_VALUE;
        }
        return RoundedPolygon(fArr, cornerRounding, (List<CornerRounding>) list, f, f2);
    }

    public static final RoundedPolygon RoundedPolygon(int i, float f) {
        return RoundedPolygon$default(i, f, 0.0f, 0.0f, null, null, 60);
    }

    public static final RoundedPolygon RoundedPolygon(int i, float f, float f2) {
        return RoundedPolygon$default(i, f, f2, 0.0f, null, null, 56);
    }

    public static final RoundedPolygon RoundedPolygon(int i, float f, float f2, float f3) {
        return RoundedPolygon$default(i, f, f2, f3, null, null, 48);
    }

    public static final RoundedPolygon RoundedPolygon(int i, float f, float f2, float f3, CornerRounding cornerRounding) {
        return RoundedPolygon$default(i, f, f2, f3, cornerRounding, null, 32);
    }

    public static final RoundedPolygon RoundedPolygon(float[] fArr) {
        return RoundedPolygon$default(fArr, null, null, 0.0f, 0.0f, 30);
    }

    public static final RoundedPolygon RoundedPolygon(float[] fArr, CornerRounding cornerRounding) {
        return RoundedPolygon$default(fArr, cornerRounding, null, 0.0f, 0.0f, 28);
    }

    public static final RoundedPolygon RoundedPolygon(float[] fArr, CornerRounding cornerRounding, List<CornerRounding> list) {
        return RoundedPolygon$default(fArr, cornerRounding, list, 0.0f, 0.0f, 24);
    }

    public static final RoundedPolygon RoundedPolygon(float[] fArr, CornerRounding cornerRounding, List<CornerRounding> list, float f) {
        return RoundedPolygon$default(fArr, cornerRounding, list, f, 0.0f, 16);
    }

    public static final RoundedPolygon RoundedPolygon(RoundedPolygon roundedPolygon) {
        return new RoundedPolygon(roundedPolygon.m4659getCenter1ufDz9w$graphics_shapes(), roundedPolygon.getFeatures());
    }

    public static final RoundedPolygon RoundedPolygon(int i) {
        return RoundedPolygon$default(i, 0.0f, 0.0f, 0.0f, null, null, 62);
    }

    public static final RoundedPolygon RoundedPolygon(List<? extends Feature> list) {
        return RoundedPolygon(list, Float.NaN, Float.NaN);
    }

    public static final RoundedPolygon RoundedPolygon(List<? extends Feature> list, float f) {
        return RoundedPolygon(list, f, Float.NaN);
    }

    public static final RoundedPolygon RoundedPolygon(List<? extends Feature> list, float f, float f2) {
        if (list.size() >= 2) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            Iterator<? extends Feature> it = list.iterator();
            while (it.hasNext()) {
                for (Cubic cubic : it.next().getCubics()) {
                    listCreateListBuilder.add(Float.valueOf(cubic.getAnchor0X()));
                    listCreateListBuilder.add(Float.valueOf(cubic.getAnchor0Y()));
                }
            }
            float[] floatArray = CollectionsKt___CollectionsKt.toFloatArray(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
            if (Float.isNaN(f)) {
                f = Float.intBitsToFloat((int) (calculateCenter(floatArray) >> 32));
            }
            if (Float.isNaN(f2)) {
                f2 = Float.intBitsToFloat((int) (calculateCenter(floatArray) & 4294967295L));
            }
            return new RoundedPolygon(FloatFloatPair.m25constructorimpl(f, f2), list);
        }
        Path$$ExternalSyntheticBUOutline0.m("Polygons must have at least 2 features");
        return null;
    }

    public static final RoundedPolygon RoundedPolygon(int i, float f, float f2, float f3, CornerRounding cornerRounding, List<CornerRounding> list) {
        float[] fArr = new float[i * 2];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long jM4648plusybeJwSQ = PointKt.m4648plusybeJwSQ(Utils.m4661radialToCartesianL6JJ3z0$default(f, (Utils.getFloatPi() / i) * 2.0f * i3), FloatFloatPair.m25constructorimpl(f2, f3));
            int i4 = i2 + 1;
            fArr[i2] = PointKt.m4645getXDnnuFBc(jM4648plusybeJwSQ);
            i2 += 2;
            fArr[i4] = PointKt.m4646getYDnnuFBc(jM4648plusybeJwSQ);
        }
        return RoundedPolygon(fArr, cornerRounding, list, f2, f3);
    }
}
