package androidx.graphics.shapes;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatPair;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RoundedPolygon {
    public static final Companion Companion = new Companion();
    public final long center;
    private final List<Cubic> cubics;
    private final List<Feature> features;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.graphics.shapes.RoundedPolygon$normalized$1, reason: invalid class name */
    public final class AnonymousClass1 implements PointTransformer {
        public /* synthetic */ float $offsetX;
        public /* synthetic */ float $offsetY;
        public /* synthetic */ float $side;

        @Override // androidx.graphics.shapes.PointTransformer
        /* renamed from: transform-XgqJiTY */
        public final long mo1937transformXgqJiTY(float f, float f2) {
            float f3 = f + this.$offsetX;
            float f4 = this.$side;
            return FloatFloatPair.m25constructorimpl(f3 / f4, (f2 + this.$offsetY) / f4);
        }
    }

    public RoundedPolygon(long j, List list) {
        List<Cubic> listMutableListOf;
        List<Cubic> listMutableListOf2;
        Cubic cubic;
        Cubic cubic2;
        List<Cubic> cubics;
        this.features = list;
        this.center = j;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int i = 0;
        if (list.size() <= 0 || ((Feature) list.get(0)).getCubics().size() != 3) {
            listMutableListOf = null;
            listMutableListOf2 = null;
        } else {
            Pair<Cubic, Cubic> pairSplit = ((Feature) list.get(0)).getCubics().get(1).split(0.5f);
            Cubic cubic3 = (Cubic) pairSplit.component1();
            Cubic cubic4 = (Cubic) pairSplit.component2();
            listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(((Feature) list.get(0)).getCubics().get(0), cubic3);
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(cubic4, ((Feature) list.get(0)).getCubics().get(2));
        }
        int size = list.size();
        if (size >= 0) {
            int i2 = 0;
            cubic = null;
            cubic2 = null;
            while (true) {
                if (i2 == 0 && listMutableListOf != null) {
                    cubics = listMutableListOf;
                } else if (i2 != this.features.size()) {
                    cubics = this.features.get(i2).getCubics();
                } else if (listMutableListOf2 == null) {
                    break;
                } else {
                    cubics = listMutableListOf2;
                }
                int size2 = cubics.size();
                for (int i3 = i; i3 < size2; i3++) {
                    Cubic cubic5 = cubics.get(i3);
                    if (!cubic5.zeroLength$graphics_shapes()) {
                        if (cubic2 != null) {
                            listCreateListBuilder.add(cubic2);
                        }
                        if (cubic == null) {
                            cubic = cubic5;
                            cubic2 = cubic;
                        } else {
                            cubic2 = cubic5;
                        }
                    } else if (cubic2 != null) {
                        float[] points$graphics_shapes = cubic2.getPoints$graphics_shapes();
                        Cubic cubic6 = new Cubic(Arrays.copyOf(points$graphics_shapes, points$graphics_shapes.length));
                        cubic6.getPoints$graphics_shapes()[6] = cubic5.getAnchor1X();
                        cubic6.getPoints$graphics_shapes()[7] = cubic5.getAnchor1Y();
                        cubic2 = cubic6;
                    }
                }
                if (i2 == size) {
                    break;
                }
                i2++;
                i = 0;
            }
        } else {
            cubic = null;
            cubic2 = null;
        }
        if (cubic2 == null || cubic == null) {
            listCreateListBuilder.add(CubicKt.Cubic(getCenterX(), getCenterY(), getCenterX(), getCenterY(), getCenterX(), getCenterY(), getCenterX(), getCenterY()));
        } else {
            listCreateListBuilder.add(CubicKt.Cubic(cubic2.getAnchor0X(), cubic2.getAnchor0Y(), cubic2.getControl0X(), cubic2.getControl0Y(), cubic2.getControl1X(), cubic2.getControl1Y(), cubic.getAnchor0X(), cubic.getAnchor0Y()));
        }
        List<Cubic> listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        this.cubics = listBuild;
        Object objM = CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, listBuild);
        int size3 = listBuild.size();
        int i4 = 0;
        while (i4 < size3) {
            Cubic cubic7 = this.cubics.get(i4);
            Cubic cubic8 = (Cubic) objM;
            if (Math.abs(cubic7.getAnchor0X() - cubic8.getAnchor1X()) > 1.0E-4f || Math.abs(cubic7.getAnchor0Y() - cubic8.getAnchor1Y()) > 1.0E-4f) {
                Path$$ExternalSyntheticBUOutline0.m("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
                throw null;
            }
            i4++;
            objM = cubic7;
        }
    }

    public static /* synthetic */ float[] calculateBounds$default(RoundedPolygon roundedPolygon, float[] fArr, int i) {
        if ((i & 1) != 0) {
            fArr = new float[4];
        }
        return roundedPolygon.calculateBounds(fArr, true);
    }

    public final float[] calculateBounds(float[] fArr, boolean z) {
        if (fArr.length < 4) {
            Path$$ExternalSyntheticBUOutline0.m("Required bounds size of 4");
            return null;
        }
        int size = this.cubics.size();
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            this.cubics.get(i).calculateBounds$graphics_shapes(fArr, z);
            fMin = Math.min(fMin, fArr[0]);
            fMin2 = Math.min(fMin2, fArr[1]);
            fMax = Math.max(fMax, fArr[2]);
            fMax2 = Math.max(fMax2, fArr[3]);
        }
        fArr[0] = fMin;
        fArr[1] = fMin2;
        fArr[2] = fMax;
        fArr[3] = fMax2;
        return fArr;
    }

    public final float[] calculateMaxBounds(float[] fArr) {
        if (fArr.length < 4) {
            Path$$ExternalSyntheticBUOutline0.m("Required bounds size of 4");
            return null;
        }
        int size = this.cubics.size();
        float fMax = 0.0f;
        for (int i = 0; i < size; i++) {
            Cubic cubic = this.cubics.get(i);
            float anchor0X = cubic.getAnchor0X() - getCenterX();
            float anchor0Y = cubic.getAnchor0Y() - getCenterY();
            float f = Utils.FloatPi;
            long jM4640pointOnCurveOOQOV4g$graphics_shapes = cubic.m4640pointOnCurveOOQOV4g$graphics_shapes(0.5f);
            float fM4645getXDnnuFBc = PointKt.m4645getXDnnuFBc(jM4640pointOnCurveOOQOV4g$graphics_shapes) - getCenterX();
            float fM4646getYDnnuFBc = PointKt.m4646getYDnnuFBc(jM4640pointOnCurveOOQOV4g$graphics_shapes) - getCenterY();
            fMax = Math.max(fMax, Math.max((anchor0Y * anchor0Y) + (anchor0X * anchor0X), (fM4646getYDnnuFBc * fM4646getYDnnuFBc) + (fM4645getXDnnuFBc * fM4645getXDnnuFBc)));
        }
        float fSqrt = (float) Math.sqrt(fMax);
        fArr[0] = getCenterX() - fSqrt;
        fArr[1] = getCenterY() - fSqrt;
        fArr[2] = getCenterX() + fSqrt;
        fArr[3] = getCenterY() + fSqrt;
        return fArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoundedPolygon) {
            return Intrinsics.areEqual(this.features, ((RoundedPolygon) obj).features);
        }
        return false;
    }

    /* renamed from: getCenter-1ufDz9w$graphics_shapes, reason: not valid java name */
    public final long m4659getCenter1ufDz9w$graphics_shapes() {
        return this.center;
    }

    public final float getCenterX() {
        return PointKt.m4645getXDnnuFBc(this.center);
    }

    public final float getCenterY() {
        return PointKt.m4646getYDnnuFBc(this.center);
    }

    public final List<Cubic> getCubics() {
        return this.cubics;
    }

    public final List<Feature> getFeatures() {
        return this.features;
    }

    public final int hashCode() {
        return this.features.hashCode();
    }

    public final RoundedPolygon normalized() {
        float[] fArrCalculateBounds$default = calculateBounds$default(this, null, 3);
        float f = fArrCalculateBounds$default[2] - fArrCalculateBounds$default[0];
        float f2 = fArrCalculateBounds$default[3] - fArrCalculateBounds$default[1];
        float fMax = Math.max(f, f2);
        float f3 = ((fMax - f) / 2.0f) - fArrCalculateBounds$default[0];
        float f4 = ((fMax - f2) / 2.0f) - fArrCalculateBounds$default[1];
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$offsetX = f3;
        anonymousClass1.$side = fMax;
        anonymousClass1.$offsetY = f4;
        VarHandle.storeStoreFence();
        return transformed(anonymousClass1);
    }

    public String toString() {
        return "[RoundedPolygon. Cubics = " + CollectionsKt___CollectionsKt.joinToString$default(this.cubics, null, null, null, null, 63) + " || Features = " + CollectionsKt___CollectionsKt.joinToString$default(this.features, null, null, null, null, 63) + " || Center = (" + getCenterX() + ", " + getCenterY() + ")]";
    }

    public final RoundedPolygon transformed(PointTransformer pointTransformer) {
        long jM4650transformedso9K2fw = PointKt.m4650transformedso9K2fw(this.center, pointTransformer);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = this.features.size();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(this.features.get(i).transformed(pointTransformer));
        }
        return new RoundedPolygon(jM4650transformedso9K2fw, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
    }

    public final float[] calculateBounds(float[] fArr) {
        return calculateBounds$default(this, fArr, 2);
    }

    public final float[] calculateBounds() {
        return calculateBounds$default(this, null, 3);
    }
}
