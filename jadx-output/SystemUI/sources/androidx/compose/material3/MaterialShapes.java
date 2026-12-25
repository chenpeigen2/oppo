package androidx.compose.material3;

import androidx.compose.material3.internal.ShapeUtilKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Matrix;
import androidx.graphics.shapes.CornerRounding;
import androidx.graphics.shapes.RoundedPolygon;
import androidx.graphics.shapes.RoundedPolygonKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MaterialShapes {
    private static RoundedPolygon _arch;
    private static RoundedPolygon _arrow;
    private static RoundedPolygon _boom;
    private static RoundedPolygon _bun;
    private static RoundedPolygon _burst;
    private static RoundedPolygon _circle;
    private static RoundedPolygon _clamShell;
    private static RoundedPolygon _clover4Leaf;
    private static RoundedPolygon _clover8Leaf;
    private static RoundedPolygon _cookie12Sided;
    private static RoundedPolygon _cookie4Sided;
    private static RoundedPolygon _cookie6Sided;
    private static RoundedPolygon _cookie7Sided;
    private static RoundedPolygon _cookie9Sided;
    private static RoundedPolygon _diamond;
    private static RoundedPolygon _fan;
    private static RoundedPolygon _flower;
    private static RoundedPolygon _gem;
    private static RoundedPolygon _ghostish;
    private static RoundedPolygon _heart;
    private static RoundedPolygon _oval;
    private static RoundedPolygon _pentagon;
    private static RoundedPolygon _pill;
    private static RoundedPolygon _pixelCircle;
    private static RoundedPolygon _pixelTriangle;
    private static RoundedPolygon _puffy;
    private static RoundedPolygon _puffyDiamond;
    private static RoundedPolygon _semiCircle;
    private static RoundedPolygon _slanted;
    private static RoundedPolygon _softBoom;
    private static RoundedPolygon _softBurst;
    private static RoundedPolygon _square;
    private static RoundedPolygon _sunny;
    private static RoundedPolygon _triangle;
    private static RoundedPolygon _verySunny;
    private static final float[] rotateNeg135;
    private static final float[] rotateNeg45;
    private static final float[] rotateNeg90;
    public static final Companion Companion = new Companion();
    private static final CornerRounding cornerRound15 = new CornerRounding(0.15f, 2);
    private static final CornerRounding cornerRound20 = new CornerRounding(0.2f, 2);
    private static final CornerRounding cornerRound30 = new CornerRounding(0.3f, 2);
    private static final CornerRounding cornerRound50 = new CornerRounding(0.5f, 2);
    private static final CornerRounding cornerRound100 = new CornerRounding(1.0f, 2);

    static {
        float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Matrix.m3099rotateZimpl(-45.0f, fArrM3091constructorimpl);
        rotateNeg45 = fArrM3091constructorimpl;
        float[] fArrM3091constructorimpl2 = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Matrix.m3099rotateZimpl(-90.0f, fArrM3091constructorimpl2);
        rotateNeg90 = fArrM3091constructorimpl2;
        float[] fArrM3091constructorimpl3 = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Matrix.m3099rotateZimpl(-135.0f, fArrM3091constructorimpl3);
        rotateNeg135 = fArrM3091constructorimpl3;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: customPolygon-Rg1IO4c$default, reason: not valid java name */
        public static RoundedPolygon m1472customPolygonRg1IO4c$default(Companion companion, List list, int i, int i2) {
            char c;
            long j;
            List listBuild;
            char c2;
            float f;
            int i3;
            int i4 = i;
            char c3 = ' ';
            long j2 = 4294967295L;
            long jFloatToRawIntBits = (Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L);
            float f2 = 360.0f;
            if ((i2 & 8) == 0) {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                ArrayList arrayList = new ArrayList(list.size());
                List list2 = list;
                int size = list2.size();
                int i5 = 0;
                while (i5 < size) {
                    PointNRound pointNRound = (PointNRound) list.get(i5);
                    Companion companion2 = MaterialShapes.Companion;
                    long j3 = j2;
                    long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(pointNRound.m1474getOF1C5BW0(), jFloatToRawIntBits);
                    companion2.getClass();
                    arrayList.add(Float.valueOf((((float) Math.atan2(Float.intBitsToFloat((int) (jM2834minusMKHz9U & j3)), Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32)))) * 180.0f) / 3.1415927f));
                    i5++;
                    j2 = j3;
                }
                j = j2;
                ArrayList arrayList2 = new ArrayList(list.size());
                int size2 = list2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList2.add(Float.valueOf(Offset.m2832getDistanceimpl(Offset.m2834minusMKHz9U(((PointNRound) list.get(i6)).m1474getOF1C5BW0(), jFloatToRawIntBits))));
                }
                int i7 = i4 * 2;
                float f3 = 360.0f / i7;
                for (int i8 = 0; i8 < i7; i8++) {
                    IntIterator it = CollectionsKt__CollectionsKt.getIndices(list2).iterator();
                    while (it.hasNext()) {
                        int iNextInt = it.nextInt();
                        int i9 = i8 % 2;
                        if (i9 != 0) {
                            iNextInt = CollectionsKt__CollectionsKt.getLastIndex(list) - iNextInt;
                        }
                        if (iNextInt > 0 || i9 == 0) {
                            Companion companion3 = MaterialShapes.Companion;
                            c2 = c3;
                            float f4 = i8 * f3;
                            float fFloatValue = i9 == 0 ? ((Number) arrayList.get(iNextInt)).floatValue() : (((Number) arrayList.get(0)).floatValue() * 2.0f) + (f3 - ((Number) arrayList.get(iNextInt)).floatValue());
                            companion3.getClass();
                            float f5 = ((f4 + fFloatValue) / f2) * 2.0f * 3.1415927f;
                            f = f2;
                            double d = f5;
                            i3 = i7;
                            listCreateListBuilder.add(new PointNRound(Offset.m2835plusMKHz9U(Offset.m2836timestuRUvjQ(((Number) arrayList2.get(iNextInt)).floatValue(), (Float.floatToRawIntBits((float) Math.sin(d)) & j) | (Float.floatToRawIntBits((float) Math.cos(d)) << c2)), jFloatToRawIntBits), ((PointNRound) list.get(iNextInt)).getR()));
                        } else {
                            i3 = i7;
                            c2 = c3;
                            f = f2;
                        }
                        i7 = i3;
                        f2 = f;
                        c3 = c2;
                    }
                }
                c = c3;
                listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
            } else {
                c = ' ';
                j = 4294967295L;
                int size3 = list.size();
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, size3 * i4);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                IntIterator it2 = intRangeUntil.iterator();
                while (it2.hasNext()) {
                    int iNextInt2 = it2.nextInt();
                    Companion companion4 = MaterialShapes.Companion;
                    int i10 = iNextInt2 % size3;
                    long jM1474getOF1C5BW0 = ((PointNRound) list.get(i10)).m1474getOF1C5BW0();
                    companion4.getClass();
                    long jM2834minusMKHz9U2 = Offset.m2834minusMKHz9U(jM1474getOF1C5BW0, jFloatToRawIntBits);
                    int i11 = (int) (jM2834minusMKHz9U2 >> 32);
                    double d2 = ((((iNextInt2 / size3) * 360.0f) / i4) / 360.0f) * 2.0f * 3.1415927f;
                    int i12 = (int) (jM2834minusMKHz9U2 & 4294967295L);
                    arrayList3.add(new PointNRound(Offset.m2835plusMKHz9U((Float.floatToRawIntBits((Float.intBitsToFloat(i12) * ((float) Math.cos(d2))) + (((float) Math.sin(d2)) * Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits((Float.intBitsToFloat(i11) * ((float) Math.cos(d2))) - (Float.intBitsToFloat(i12) * ((float) Math.sin(d2)))) << 32), jFloatToRawIntBits), ((PointNRound) list.get(i10)).getR()));
                    i4 = i;
                    size3 = size3;
                }
                listBuild = arrayList3;
            }
            int size4 = listBuild.size() * 2;
            float[] fArr = new float[size4];
            for (int i13 = 0; i13 < size4; i13++) {
                long jM1474getOF1C5BW02 = ((PointNRound) listBuild.get(i13 / 2)).m1474getOF1C5BW0();
                fArr[i13] = Float.intBitsToFloat((int) (i13 % 2 == 0 ? jM1474getOF1C5BW02 >> c : jM1474getOF1C5BW02 & j));
            }
            List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
            Iterator it3 = listBuild.iterator();
            while (it3.hasNext()) {
                listCreateListBuilder2.add(((PointNRound) it3.next()).getR());
            }
            return RoundedPolygonKt.RoundedPolygon$default(fArr, null, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2), Float.intBitsToFloat((int) (jFloatToRawIntBits >> c)), Float.intBitsToFloat((int) (jFloatToRawIntBits & j)), 2);
        }

        public final RoundedPolygon arch$material3() {
            return ShapeUtilKt.m1936transformedEL8BTi8(RoundedPolygonKt.RoundedPolygon$default(4, 0.0f, 0.0f, 0.0f, null, CollectionsKt__CollectionsKt.listOf((Object[]) new CornerRounding[]{MaterialShapes.cornerRound100, MaterialShapes.cornerRound100, MaterialShapes.cornerRound20, MaterialShapes.cornerRound20}), 30), MaterialShapes.rotateNeg135);
        }

        public final RoundedPolygon arrow$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.892f) & 4294967295L), new CornerRounding(0.313f, 2)), new PointNRound((Float.floatToRawIntBits(-0.216f) << 32) | (Float.floatToRawIntBits(1.05f) & 4294967295L), new CornerRounding(0.207f, 2)), new PointNRound((Float.floatToRawIntBits(0.499f) << 32) | (Float.floatToRawIntBits(-0.16f) & 4294967295L), new CornerRounding(0.215f, 1.0f)), new PointNRound((Float.floatToRawIntBits(1.225f) << 32) | (4294967295L & Float.floatToRawIntBits(1.06f)), new CornerRounding(0.211f, 2))}), 1, 12);
        }

        public final RoundedPolygon boom$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.457f) << 32) | (Float.floatToRawIntBits(0.296f) & 4294967295L), new CornerRounding(0.007f, 2)), new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(-0.051f) & 4294967295L), new CornerRounding(0.007f, 2))}), 15, 12);
        }

        public final RoundedPolygon bun$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.796f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.853f) << 32) | (Float.floatToRawIntBits(0.518f) & 4294967295L), new CornerRounding(1.0f, 2)), new PointNRound((Float.floatToRawIntBits(0.992f) << 32) | (Float.floatToRawIntBits(0.631f) & 4294967295L), new CornerRounding(1.0f, 2)), new PointNRound((Float.floatToRawIntBits(0.968f) << 32) | (4294967295L & Float.floatToRawIntBits(1.0f)), new CornerRounding(1.0f, 2))}), 2, 4);
        }

        public final RoundedPolygon burst$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(-0.006f) & 4294967295L), new CornerRounding(0.006f, 2)), new PointNRound((Float.floatToRawIntBits(0.592f) << 32) | (Float.floatToRawIntBits(0.158f) & 4294967295L), new CornerRounding(0.006f, 2))}), 12, 12);
        }

        public final RoundedPolygon circle$material3(int i) {
            return androidx.graphics.shapes.ShapesKt.circle$default(RoundedPolygon.Companion, i, 0.0f, 0.0f, 14);
        }

        public final RoundedPolygon clamShell$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.171f) << 32) | (Float.floatToRawIntBits(0.841f) & 4294967295L), new CornerRounding(0.159f, 2)), new PointNRound((Float.floatToRawIntBits(-0.02f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L), new CornerRounding(0.14f, 2)), new PointNRound((Float.floatToRawIntBits(0.159f) & 4294967295L) | (Float.floatToRawIntBits(0.17f) << 32), new CornerRounding(0.159f, 2))}), 2, 12);
        }

        public final RoundedPolygon clover4$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.074f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.725f) << 32) | (Float.floatToRawIntBits(-0.099f) & 4294967295L), new CornerRounding(0.476f, 2))}), 4, 4);
        }

        public final RoundedPolygon clover8$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.036f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.758f) << 32) | (Float.floatToRawIntBits(-0.101f) & 4294967295L), new CornerRounding(0.209f, 2))}), 8, 12);
        }

        public final RoundedPolygon cookie12$material3() {
            return ShapeUtilKt.m1936transformedEL8BTi8(androidx.graphics.shapes.ShapesKt.star$default(RoundedPolygon.Companion, 12, 0.0f, 0.8f, MaterialShapes.cornerRound50, null, null, 0.0f, 242), MaterialShapes.rotateNeg90);
        }

        public final RoundedPolygon cookie4$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(1.237f) << 32) | (Float.floatToRawIntBits(1.236f) & 4294967295L), new CornerRounding(0.258f, 2)), new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.918f) & 4294967295L), new CornerRounding(0.233f, 2))}), 4, 12);
        }

        public final RoundedPolygon cookie6$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.723f) << 32) | (Float.floatToRawIntBits(0.884f) & 4294967295L), new CornerRounding(0.394f, 2)), new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(1.099f) & 4294967295L), new CornerRounding(0.398f, 2))}), 6, 12);
        }

        public final RoundedPolygon cookie7$material3() {
            return ShapeUtilKt.m1936transformedEL8BTi8(androidx.graphics.shapes.ShapesKt.star$default(RoundedPolygon.Companion, 7, 0.0f, 0.75f, MaterialShapes.cornerRound50, null, null, 0.0f, 242), MaterialShapes.rotateNeg90);
        }

        public final RoundedPolygon cookie9$material3() {
            return ShapeUtilKt.m1936transformedEL8BTi8(androidx.graphics.shapes.ShapesKt.star$default(RoundedPolygon.Companion, 9, 0.0f, 0.8f, MaterialShapes.cornerRound50, null, null, 0.0f, 242), MaterialShapes.rotateNeg90);
        }

        public final RoundedPolygon diamond$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(1.096f) & 4294967295L), new CornerRounding(0.151f, 0.524f)), new PointNRound((Float.floatToRawIntBits(0.04f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L), new CornerRounding(0.159f, 2))}), 2, 12);
        }

        public final RoundedPolygon fan$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(1.004f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L), new CornerRounding(0.148f, 0.417f)), new PointNRound((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L), new CornerRounding(0.151f, 2)), new PointNRound((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(-0.003f) & 4294967295L), new CornerRounding(0.148f, 2)), new PointNRound((Float.floatToRawIntBits(0.978f) << 32) | (Float.floatToRawIntBits(0.02f) & 4294967295L), new CornerRounding(0.803f, 2))}), 1, 12);
        }

        public final RoundedPolygon flower$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.37f) << 32) | (Float.floatToRawIntBits(0.187f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.416f) << 32) | (Float.floatToRawIntBits(0.049f) & 4294967295L), new CornerRounding(0.381f, 2)), new PointNRound((Float.floatToRawIntBits(0.479f) << 32) | (Float.floatToRawIntBits(0.001f) & 4294967295L), new CornerRounding(0.095f, 2))}), 8, 4);
        }

        public final RoundedPolygon gem$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.499f) << 32) | (Float.floatToRawIntBits(1.023f) & 4294967295L), new CornerRounding(0.241f, 0.778f)), new PointNRound((Float.floatToRawIntBits(-0.005f) << 32) | (Float.floatToRawIntBits(0.792f) & 4294967295L), new CornerRounding(0.208f, 2)), new PointNRound((Float.floatToRawIntBits(0.073f) << 32) | (Float.floatToRawIntBits(0.258f) & 4294967295L), new CornerRounding(0.228f, 2)), new PointNRound((Float.floatToRawIntBits(0.433f) << 32) | (4294967295L & Float.floatToRawIntBits(-0.0f)), new CornerRounding(0.491f, 2))}), 1, 4);
        }

        public final RoundedPolygon getArch() {
            RoundedPolygon roundedPolygon = MaterialShapes._arch;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = arch$material3().normalized();
            MaterialShapes._arch = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getArrow() {
            RoundedPolygon roundedPolygon = MaterialShapes._arrow;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = arrow$material3().normalized();
            MaterialShapes._arrow = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getBoom() {
            RoundedPolygon roundedPolygon = MaterialShapes._boom;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = boom$material3().normalized();
            MaterialShapes._boom = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getBun() {
            RoundedPolygon roundedPolygon = MaterialShapes._bun;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = bun$material3().normalized();
            MaterialShapes._bun = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getBurst() {
            RoundedPolygon roundedPolygon = MaterialShapes._burst;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = burst$material3().normalized();
            MaterialShapes._burst = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getCircle() {
            RoundedPolygon roundedPolygon = MaterialShapes._circle;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = circle$material3(10).normalized();
            MaterialShapes._circle = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getClamShell() {
            RoundedPolygon roundedPolygon = MaterialShapes._clamShell;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = clamShell$material3().normalized();
            MaterialShapes._clamShell = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getClover4Leaf() {
            RoundedPolygon roundedPolygon = MaterialShapes._clover4Leaf;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = clover4$material3().normalized();
            MaterialShapes._clover4Leaf = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getClover8Leaf() {
            RoundedPolygon roundedPolygon = MaterialShapes._clover8Leaf;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = clover8$material3().normalized();
            MaterialShapes._clover8Leaf = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getCookie12Sided() {
            RoundedPolygon roundedPolygon = MaterialShapes._cookie12Sided;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = cookie12$material3().normalized();
            MaterialShapes._cookie12Sided = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getCookie4Sided() {
            RoundedPolygon roundedPolygon = MaterialShapes._cookie4Sided;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = cookie4$material3().normalized();
            MaterialShapes._cookie4Sided = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getCookie6Sided() {
            RoundedPolygon roundedPolygon = MaterialShapes._cookie6Sided;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = cookie6$material3().normalized();
            MaterialShapes._cookie6Sided = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getCookie7Sided() {
            RoundedPolygon roundedPolygon = MaterialShapes._cookie7Sided;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = cookie7$material3().normalized();
            MaterialShapes._cookie7Sided = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getCookie9Sided() {
            RoundedPolygon roundedPolygon = MaterialShapes._cookie9Sided;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = cookie9$material3().normalized();
            MaterialShapes._cookie9Sided = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getDiamond() {
            RoundedPolygon roundedPolygon = MaterialShapes._diamond;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = diamond$material3().normalized();
            MaterialShapes._diamond = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getFan() {
            RoundedPolygon roundedPolygon = MaterialShapes._fan;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = fan$material3().normalized();
            MaterialShapes._fan = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getFlower() {
            RoundedPolygon roundedPolygon = MaterialShapes._flower;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = flower$material3().normalized();
            MaterialShapes._flower = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getGem() {
            RoundedPolygon roundedPolygon = MaterialShapes._gem;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = gem$material3().normalized();
            MaterialShapes._gem = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getGhostish() {
            RoundedPolygon roundedPolygon = MaterialShapes._ghostish;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = ghostish$material3().normalized();
            MaterialShapes._ghostish = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getHeart() {
            RoundedPolygon roundedPolygon = MaterialShapes._heart;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = heart$material3().normalized();
            MaterialShapes._heart = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getOval() {
            RoundedPolygon roundedPolygon = MaterialShapes._oval;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = oval$material3().normalized();
            MaterialShapes._oval = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getPentagon() {
            RoundedPolygon roundedPolygon = MaterialShapes._pentagon;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = pentagon$material3().normalized();
            MaterialShapes._pentagon = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getPill() {
            RoundedPolygon roundedPolygon = MaterialShapes._pill;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = pill$material3().normalized();
            MaterialShapes._pill = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getPixelCircle() {
            RoundedPolygon roundedPolygon = MaterialShapes._pixelCircle;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = pixelCircle$material3().normalized();
            MaterialShapes._pixelCircle = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getPixelTriangle() {
            RoundedPolygon roundedPolygon = MaterialShapes._pixelTriangle;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = pixelTriangle$material3().normalized();
            MaterialShapes._pixelTriangle = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getPuffy() {
            RoundedPolygon roundedPolygon = MaterialShapes._puffy;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = puffy$material3().normalized();
            MaterialShapes._puffy = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getPuffyDiamond() {
            RoundedPolygon roundedPolygon = MaterialShapes._puffyDiamond;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = puffyDiamond$material3().normalized();
            MaterialShapes._puffyDiamond = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getSemiCircle() {
            RoundedPolygon roundedPolygon = MaterialShapes._semiCircle;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = semiCircle$material3().normalized();
            MaterialShapes._semiCircle = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getSlanted() {
            RoundedPolygon roundedPolygon = MaterialShapes._slanted;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = slanted$material3().normalized();
            MaterialShapes._slanted = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getSoftBoom() {
            RoundedPolygon roundedPolygon = MaterialShapes._softBoom;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = softBoom$material3().normalized();
            MaterialShapes._softBoom = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getSoftBurst() {
            RoundedPolygon roundedPolygon = MaterialShapes._softBurst;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = softBurst$material3().normalized();
            MaterialShapes._softBurst = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getSquare() {
            RoundedPolygon roundedPolygon = MaterialShapes._square;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = square$material3().normalized();
            MaterialShapes._square = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getSunny() {
            RoundedPolygon roundedPolygon = MaterialShapes._sunny;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = sunny$material3().normalized();
            MaterialShapes._sunny = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getTriangle() {
            RoundedPolygon roundedPolygon = MaterialShapes._triangle;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = triangle$material3().normalized();
            MaterialShapes._triangle = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon getVerySunny() {
            RoundedPolygon roundedPolygon = MaterialShapes._verySunny;
            if (roundedPolygon != null) {
                return roundedPolygon;
            }
            RoundedPolygon roundedPolygonNormalized = verySunny$material3().normalized();
            MaterialShapes._verySunny = roundedPolygonNormalized;
            return roundedPolygonNormalized;
        }

        public final RoundedPolygon ghostish$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), new CornerRounding(1.0f, 2)), new PointNRound((Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(1.0f) << 32), new CornerRounding(1.0f, 2)), new PointNRound((Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.14f) & 4294967295L), new CornerRounding(0.254f, 0.106f)), new PointNRound((Float.floatToRawIntBits(0.575f) << 32) | (Float.floatToRawIntBits(0.906f) & 4294967295L), new CornerRounding(0.253f, 2))}), 1, 4);
        }

        public final RoundedPolygon heart$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.268f) & 4294967295L), new CornerRounding(0.016f, 2)), new PointNRound((Float.floatToRawIntBits(0.792f) << 32) | (Float.floatToRawIntBits(-0.066f) & 4294967295L), new CornerRounding(0.958f, 2)), new PointNRound((Float.floatToRawIntBits(1.064f) << 32) | (Float.floatToRawIntBits(0.276f) & 4294967295L), new CornerRounding(1.0f, 2)), new PointNRound((Float.floatToRawIntBits(0.501f) << 32) | (4294967295L & Float.floatToRawIntBits(0.946f)), new CornerRounding(0.129f, 2))}), 1, 4);
        }

        public final RoundedPolygon oval$material3() {
            float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
            Matrix.m3100scaleimpl(fArrM3091constructorimpl, 1.0f, 0.64f);
            return ShapeUtilKt.m1936transformedEL8BTi8(ShapeUtilKt.m1936transformedEL8BTi8(androidx.graphics.shapes.ShapesKt.circle$default(RoundedPolygon.Companion, 0, 0.0f, 0.0f, 15), fArrM3091constructorimpl), MaterialShapes.rotateNeg45);
        }

        public final RoundedPolygon pentagon$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(-0.009f) & 4294967295L), new CornerRounding(0.172f, 2)), new PointNRound((Float.floatToRawIntBits(1.03f) << 32) | (Float.floatToRawIntBits(0.365f) & 4294967295L), new CornerRounding(0.164f, 2)), new PointNRound((Float.floatToRawIntBits(0.828f) << 32) | (Float.floatToRawIntBits(0.97f) & 4294967295L), new CornerRounding(0.169f, 2))}), 1, 4);
        }

        public final RoundedPolygon pill$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.961f) << 32) | (Float.floatToRawIntBits(0.039f) & 4294967295L), new CornerRounding(0.426f, 2)), new PointNRound((Float.floatToRawIntBits(1.001f) << 32) | (Float.floatToRawIntBits(0.428f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(1.0f) << 32) | (4294967295L & Float.floatToRawIntBits(0.609f)), new CornerRounding(1.0f, 2))}), 2, 4);
        }

        public final RoundedPolygon pixelCircle$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.704f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.704f) << 32) | (Float.floatToRawIntBits(0.065f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.843f) << 32) | (Float.floatToRawIntBits(0.065f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.843f) << 32) | (Float.floatToRawIntBits(0.148f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.926f) << 32) | (Float.floatToRawIntBits(0.148f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.926f) << 32) | (Float.floatToRawIntBits(0.296f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.296f) & 4294967295L) | (Float.floatToRawIntBits(1.0f) << 32))}), 2, 4);
        }

        public final RoundedPolygon pixelTriangle$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.11f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.113f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.287f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.287f) << 32) | (Float.floatToRawIntBits(0.087f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.421f) << 32) | (Float.floatToRawIntBits(0.087f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.421f) << 32) | (Float.floatToRawIntBits(0.17f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.56f) << 32) | (Float.floatToRawIntBits(0.17f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.56f) << 32) | (Float.floatToRawIntBits(0.265f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.265f) & 4294967295L) | (Float.floatToRawIntBits(0.674f) << 32)), new PointNRound((Float.floatToRawIntBits(0.344f) & 4294967295L) | (Float.floatToRawIntBits(0.675f) << 32)), new PointNRound((Float.floatToRawIntBits(0.789f) << 32) | (Float.floatToRawIntBits(0.344f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.789f) << 32) | (Float.floatToRawIntBits(0.439f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.439f) & 4294967295L) | (Float.floatToRawIntBits(0.888f) << 32))}), 1, 4);
        }

        public final RoundedPolygon puffy$material3() {
            float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
            Matrix.m3100scaleimpl(fArrM3091constructorimpl, 1.0f, 0.742f);
            return ShapeUtilKt.m1936transformedEL8BTi8(m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.053f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.545f) << 32) | (Float.floatToRawIntBits(-0.04f) & 4294967295L), new CornerRounding(0.405f, 2)), new PointNRound((Float.floatToRawIntBits(0.67f) << 32) | (Float.floatToRawIntBits(-0.035f) & 4294967295L), new CornerRounding(0.426f, 2)), new PointNRound((Float.floatToRawIntBits(0.717f) << 32) | (Float.floatToRawIntBits(0.066f) & 4294967295L), new CornerRounding(0.574f, 2)), new PointNRound((Float.floatToRawIntBits(0.722f) << 32) | (Float.floatToRawIntBits(0.128f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.002f) & 4294967295L) | (Float.floatToRawIntBits(0.777f) << 32), new CornerRounding(0.36f, 2)), new PointNRound((Float.floatToRawIntBits(0.149f) & 4294967295L) | (Float.floatToRawIntBits(0.914f) << 32), new CornerRounding(0.66f, 2)), new PointNRound((Float.floatToRawIntBits(0.926f) << 32) | (Float.floatToRawIntBits(0.289f) & 4294967295L), new CornerRounding(0.66f, 2)), new PointNRound((Float.floatToRawIntBits(0.881f) << 32) | (Float.floatToRawIntBits(0.346f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.94f) << 32) | (Float.floatToRawIntBits(0.344f) & 4294967295L), new CornerRounding(0.126f, 2)), new PointNRound((Float.floatToRawIntBits(1.003f) << 32) | (Float.floatToRawIntBits(0.437f) & 4294967295L), new CornerRounding(0.255f, 2))}), 2, 4), fArrM3091constructorimpl);
        }

        public final RoundedPolygon puffyDiamond$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.87f) << 32) | (Float.floatToRawIntBits(0.13f) & 4294967295L), new CornerRounding(0.146f, 2)), new PointNRound((Float.floatToRawIntBits(0.818f) << 32) | (Float.floatToRawIntBits(0.357f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(0.332f) & 4294967295L), new CornerRounding(0.853f, 2))}), 4, 4);
        }

        public final RoundedPolygon semiCircle$material3() {
            return androidx.graphics.shapes.ShapesKt.rectangle$default(RoundedPolygon.Companion, 1.6f, null, CollectionsKt__CollectionsKt.listOf((Object[]) new CornerRounding[]{MaterialShapes.cornerRound20, MaterialShapes.cornerRound20, MaterialShapes.cornerRound100, MaterialShapes.cornerRound100}), 52);
        }

        public final RoundedPolygon slanted$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.926f) << 32) | (Float.floatToRawIntBits(0.97f) & 4294967295L), new CornerRounding(0.189f, 0.811f)), new PointNRound((Float.floatToRawIntBits(-0.021f) << 32) | (Float.floatToRawIntBits(0.967f) & 4294967295L), new CornerRounding(0.187f, 0.057f))}), 2, 12);
        }

        public final RoundedPolygon softBoom$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.733f) << 32) | (Float.floatToRawIntBits(0.454f) & 4294967295L)), new PointNRound((Float.floatToRawIntBits(0.839f) << 32) | (Float.floatToRawIntBits(0.437f) & 4294967295L), new CornerRounding(0.532f, 2)), new PointNRound((Float.floatToRawIntBits(0.949f) << 32) | (Float.floatToRawIntBits(0.449f) & 4294967295L), new CornerRounding(0.439f, 1.0f)), new PointNRound((Float.floatToRawIntBits(0.998f) << 32) | (4294967295L & Float.floatToRawIntBits(0.478f)), new CornerRounding(0.174f, 2))}), 16, 4);
        }

        public final RoundedPolygon softBurst$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.193f) << 32) | (Float.floatToRawIntBits(0.277f) & 4294967295L), new CornerRounding(0.053f, 2)), new PointNRound((Float.floatToRawIntBits(0.176f) << 32) | (Float.floatToRawIntBits(0.055f) & 4294967295L), new CornerRounding(0.053f, 2))}), 10, 12);
        }

        public final RoundedPolygon square$material3() {
            return androidx.graphics.shapes.ShapesKt.rectangle$default(RoundedPolygon.Companion, 1.0f, MaterialShapes.cornerRound30, null, 56);
        }

        public final RoundedPolygon sunny$material3() {
            return androidx.graphics.shapes.ShapesKt.star$default(RoundedPolygon.Companion, 8, 0.0f, 0.8f, MaterialShapes.cornerRound15, null, null, 0.0f, 242);
        }

        public final RoundedPolygon triangle$material3() {
            return ShapeUtilKt.m1936transformedEL8BTi8(RoundedPolygonKt.RoundedPolygon$default(3, 0.0f, 0.0f, 0.0f, MaterialShapes.cornerRound20, null, 46), MaterialShapes.rotateNeg90);
        }

        public final RoundedPolygon verySunny$material3() {
            return m1472customPolygonRg1IO4c$default(this, CollectionsKt__CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(1.08f) & 4294967295L), new CornerRounding(0.085f, 2)), new PointNRound((Float.floatToRawIntBits(0.358f) << 32) | (Float.floatToRawIntBits(0.843f) & 4294967295L), new CornerRounding(0.085f, 2))}), 8, 12);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PointNRound {
            public final long o;
            private final CornerRounding r;

            public PointNRound(long j, CornerRounding cornerRounding) {
                this.o = j;
                this.r = cornerRounding;
            }

            public final CornerRounding component2() {
                return this.r;
            }

            /* renamed from: copy-3MmeM6k, reason: not valid java name */
            public final PointNRound m1473copy3MmeM6k(long j, CornerRounding cornerRounding) {
                return new PointNRound(j, cornerRounding);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PointNRound)) {
                    return false;
                }
                PointNRound pointNRound = (PointNRound) obj;
                return Offset.m2831equalsimpl0(this.o, pointNRound.o) && Intrinsics.areEqual(this.r, pointNRound.r);
            }

            /* renamed from: getO-F1C5BW0, reason: not valid java name */
            public final long m1474getOF1C5BW0() {
                return this.o;
            }

            public final CornerRounding getR() {
                return this.r;
            }

            public final int hashCode() {
                return this.r.hashCode() + (Long.hashCode(this.o) * 31);
            }

            public String toString() {
                return "PointNRound(o=" + ((Object) Offset.m2837toStringimpl(this.o)) + ", r=" + this.r + ')';
            }

            public /* synthetic */ PointNRound(long j) {
                this(j, CornerRounding.Unrounded);
            }
        }
    }
}
