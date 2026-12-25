package androidx.graphics.shapes;

import androidx.graphics.shapes.MeasuredPolygon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Morph {
    public static final Companion Companion = new Companion();
    private final List<Pair<Cubic, Cubic>> _morphMatch;
    private final RoundedPolygon end;
    private final RoundedPolygon start;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<Pair<Cubic, Cubic>> match$graphics_shapes(RoundedPolygon roundedPolygon, RoundedPolygon roundedPolygon2) {
            Pair<MeasuredPolygon.MeasuredCubic, MeasuredPolygon.MeasuredCubic> pairCutAtProgress;
            Pair<MeasuredPolygon.MeasuredCubic, MeasuredPolygon.MeasuredCubic> pairCutAtProgress2;
            MeasuredPolygon.Companion companion = MeasuredPolygon.Companion;
            MeasuredPolygon measuredPolygonMeasurePolygon$graphics_shapes = companion.measurePolygon$graphics_shapes(new LengthMeasurer(), roundedPolygon);
            MeasuredPolygon measuredPolygonMeasurePolygon$graphics_shapes2 = companion.measurePolygon$graphics_shapes(new LengthMeasurer(), roundedPolygon2);
            DoubleMapper doubleMapperFeatureMapper = FeatureMappingKt.featureMapper(measuredPolygonMeasurePolygon$graphics_shapes.getFeatures(), measuredPolygonMeasurePolygon$graphics_shapes2.getFeatures());
            float map = doubleMapperFeatureMapper.map(0.0f);
            MeasuredPolygon measuredPolygonCutAndShift = measuredPolygonMeasurePolygon$graphics_shapes2.cutAndShift(map);
            ArrayList arrayList = new ArrayList();
            MeasuredPolygon.MeasuredCubic measuredCubic = (MeasuredPolygon.MeasuredCubic) CollectionsKt___CollectionsKt.getOrNull(measuredPolygonMeasurePolygon$graphics_shapes, 0);
            MeasuredPolygon.MeasuredCubic measuredCubic2 = (MeasuredPolygon.MeasuredCubic) CollectionsKt___CollectionsKt.getOrNull(measuredPolygonCutAndShift, 0);
            int i = 1;
            int i2 = 1;
            while (measuredCubic != null && measuredCubic2 != null) {
                float endOutlineProgress = i == measuredPolygonMeasurePolygon$graphics_shapes.getSize() ? 1.0f : measuredCubic.getEndOutlineProgress();
                float fMapBack = i2 != measuredPolygonCutAndShift.getSize() ? doubleMapperFeatureMapper.mapBack(Utils.positiveModulo(measuredCubic2.getEndOutlineProgress() + map)) : 1.0f;
                float fMin = Math.min(endOutlineProgress, fMapBack);
                float f = 1.0E-6f + fMin;
                if (endOutlineProgress > f) {
                    pairCutAtProgress = measuredCubic.cutAtProgress(fMin);
                } else {
                    pairCutAtProgress = TuplesKt.to(measuredCubic, CollectionsKt___CollectionsKt.getOrNull(measuredPolygonMeasurePolygon$graphics_shapes, i));
                    i++;
                }
                MeasuredPolygon.MeasuredCubic measuredCubic3 = (MeasuredPolygon.MeasuredCubic) pairCutAtProgress.component1();
                measuredCubic = (MeasuredPolygon.MeasuredCubic) pairCutAtProgress.component2();
                if (fMapBack > f) {
                    pairCutAtProgress2 = measuredCubic2.cutAtProgress(Utils.positiveModulo(doubleMapperFeatureMapper.map(fMin) - map));
                } else {
                    pairCutAtProgress2 = TuplesKt.to(measuredCubic2, CollectionsKt___CollectionsKt.getOrNull(measuredPolygonCutAndShift, i2));
                    i2++;
                }
                MeasuredPolygon.MeasuredCubic measuredCubic4 = (MeasuredPolygon.MeasuredCubic) pairCutAtProgress2.component1();
                measuredCubic2 = (MeasuredPolygon.MeasuredCubic) pairCutAtProgress2.component2();
                arrayList.add(TuplesKt.to(measuredCubic3.getCubic(), measuredCubic4.getCubic()));
            }
            if (measuredCubic == null && measuredCubic2 == null) {
                return arrayList;
            }
            Path$$ExternalSyntheticBUOutline0.m("Expected both Polygon's Cubic to be fully matched");
            return null;
        }
    }

    public Morph(RoundedPolygon roundedPolygon, RoundedPolygon roundedPolygon2) {
        this.start = roundedPolygon;
        this.end = roundedPolygon2;
        this._morphMatch = Companion.match$graphics_shapes(roundedPolygon, roundedPolygon2);
    }

    public static /* synthetic */ void getMorphMatch$annotations() {
    }

    public final List<Cubic> asCubics(float f) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = this._morphMatch.size();
        Cubic cubic = null;
        Cubic cubic2 = null;
        int i = 0;
        while (i < size) {
            float[] fArr = new float[8];
            for (int i2 = 0; i2 < 8; i2++) {
                fArr[i2] = Utils.interpolate(this._morphMatch.get(i).getFirst().getPoints$graphics_shapes()[i2], this._morphMatch.get(i).getSecond().getPoints$graphics_shapes()[i2], f);
            }
            Cubic cubic3 = new Cubic(fArr);
            if (cubic2 == null) {
                cubic2 = cubic3;
            }
            if (cubic != null) {
                listCreateListBuilder.add(cubic);
            }
            i++;
            cubic = cubic3;
        }
        if (cubic != null && cubic2 != null) {
            listCreateListBuilder.add(CubicKt.Cubic(cubic.getAnchor0X(), cubic.getAnchor0Y(), cubic.getControl0X(), cubic.getControl0Y(), cubic.getControl1X(), cubic.getControl1Y(), cubic2.getAnchor0X(), cubic2.getAnchor0Y()));
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    public final float[] calculateBounds(float[] fArr, boolean z) {
        this.start.calculateBounds(fArr, z);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        this.end.calculateBounds(fArr, z);
        fArr[0] = Math.min(f, fArr[0]);
        fArr[1] = Math.min(f2, fArr[1]);
        fArr[2] = Math.max(f3, fArr[2]);
        fArr[3] = Math.max(f4, fArr[3]);
        return fArr;
    }

    public final float[] calculateMaxBounds(float[] fArr) {
        this.start.calculateMaxBounds(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        this.end.calculateMaxBounds(fArr);
        fArr[0] = Math.min(f, fArr[0]);
        fArr[1] = Math.min(f2, fArr[1]);
        fArr[2] = Math.max(f3, fArr[2]);
        fArr[3] = Math.max(f4, fArr[3]);
        return fArr;
    }

    public final void forEachCubic(float f, Function1 function1) {
        MutableCubic mutableCubic = new MutableCubic();
        int size = getMorphMatch().size();
        for (int i = 0; i < size; i++) {
            mutableCubic.interpolate(getMorphMatch().get(i).getFirst(), getMorphMatch().get(i).getSecond(), f);
            function1.invoke(mutableCubic);
        }
    }

    public final List<Pair<Cubic, Cubic>> getMorphMatch() {
        return this._morphMatch;
    }

    public final float[] calculateBounds() {
        return calculateBounds(new float[4], true);
    }

    public final float[] calculateBounds(float[] fArr) {
        return calculateBounds(fArr, true);
    }

    public final void forEachCubic(float f, MutableCubic mutableCubic, Function1 function1) {
        int size = getMorphMatch().size();
        for (int i = 0; i < size; i++) {
            mutableCubic.interpolate(getMorphMatch().get(i).getFirst(), getMorphMatch().get(i).getSecond(), f);
            function1.invoke(mutableCubic);
        }
    }
}
