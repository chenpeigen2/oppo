package androidx.graphics.shapes;

import androidx.collection.MutableFloatList;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.graphics.shapes.Feature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MeasuredPolygon extends AbstractList {
    public static final Companion Companion = new Companion();
    private final List<MeasuredCubic> cubics;
    private final List<ProgressableFeature> features;
    private final Measurer measurer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MeasuredPolygon measurePolygon$graphics_shapes(Measurer measurer, RoundedPolygon roundedPolygon) {
            List listListOf;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = roundedPolygon.getFeatures().size();
            for (int i = 0; i < size; i++) {
                Feature feature = roundedPolygon.getFeatures().get(i);
                int size2 = feature.getCubics().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if ((feature instanceof Feature.Corner) && i2 == feature.getCubics().size() / 2) {
                        arrayList2.add(TuplesKt.to(feature, Integer.valueOf(arrayList.size())));
                    }
                    arrayList.add(feature.getCubics().get(i2));
                }
            }
            Float fValueOf = Float.valueOf(0.0f);
            int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 9);
            if (iCollectionSizeOrDefault == 0) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(fValueOf);
            } else {
                ArrayList arrayList3 = new ArrayList(iCollectionSizeOrDefault + 1);
                arrayList3.add(fValueOf);
                int size3 = arrayList.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    float fFloatValue = fValueOf.floatValue();
                    float fMeasureCubic = ((LengthMeasurer) measurer).measureCubic((Cubic) obj);
                    if (fMeasureCubic < 0.0f) {
                        Path$$ExternalSyntheticBUOutline0.m("Measured cubic is expected to be greater or equal to zero");
                        return null;
                    }
                    fValueOf = Float.valueOf(fFloatValue + fMeasureCubic);
                    arrayList3.add(fValueOf);
                }
                listListOf = arrayList3;
            }
            float fFloatValue2 = ((Number) CollectionsKt___CollectionsKt.last(listListOf)).floatValue();
            MutableFloatList mutableFloatList = new MutableFloatList(listListOf.size());
            int size4 = listListOf.size();
            for (int i4 = 0; i4 < size4; i4++) {
                mutableFloatList.add(((Number) listListOf.get(i4)).floatValue() / fFloatValue2);
            }
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size5 = arrayList2.size();
            for (int i5 = 0; i5 < size5; i5++) {
                int iIntValue = ((Number) ((Pair) arrayList2.get(i5)).getSecond()).intValue();
                listCreateListBuilder.add(new ProgressableFeature(Utils.positiveModulo((mutableFloatList.get(iIntValue + 1) + mutableFloatList.get(iIntValue)) / 2.0f), (Feature) ((Pair) arrayList2.get(i5)).getFirst()));
            }
            return new MeasuredPolygon(measurer, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), arrayList, mutableFloatList);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MeasuredCubic {
        private final Cubic cubic;
        public float endOutlineProgress;
        public final float measuredSize;
        public float startOutlineProgress;

        public MeasuredCubic(Cubic cubic, float f, float f2) {
            this.cubic = cubic;
            if (f2 < f) {
                Path$$ExternalSyntheticBUOutline0.m("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
                throw null;
            }
            this.measuredSize = ((LengthMeasurer) MeasuredPolygon.this.measurer).measureCubic(cubic);
            this.startOutlineProgress = f;
            this.endOutlineProgress = f2;
        }

        public final Pair<MeasuredCubic, MeasuredCubic> cutAtProgress(float f) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, this.startOutlineProgress, this.endOutlineProgress);
            float f2 = this.endOutlineProgress;
            float f3 = this.startOutlineProgress;
            float f4 = (fCoerceIn - f3) / (f2 - f3);
            MeasuredPolygon measuredPolygon = MeasuredPolygon.this;
            float fFindCubicCutPoint = ((LengthMeasurer) measuredPolygon.measurer).findCubicCutPoint(this.cubic, f4 * this.measuredSize);
            if (0.0f > fFindCubicCutPoint || fFindCubicCutPoint > 1.0f) {
                Path$$ExternalSyntheticBUOutline0.m("Cubic cut point is expected to be between 0 and 1");
                return null;
            }
            Pair<Cubic, Cubic> pairSplit = this.cubic.split(fFindCubicCutPoint);
            return TuplesKt.to(measuredPolygon.new MeasuredCubic((Cubic) pairSplit.component1(), this.startOutlineProgress, fCoerceIn), measuredPolygon.new MeasuredCubic((Cubic) pairSplit.component2(), fCoerceIn, this.endOutlineProgress));
        }

        public final Cubic getCubic() {
            return this.cubic;
        }

        public final float getEndOutlineProgress() {
            return this.endOutlineProgress;
        }

        public final float getMeasuredSize() {
            return this.measuredSize;
        }

        public final float getStartOutlineProgress() {
            return this.startOutlineProgress;
        }

        public String toString() {
            return "MeasuredCubic(outlineProgress=[" + this.startOutlineProgress + " .. " + this.endOutlineProgress + "], size=" + this.measuredSize + ", cubic=" + this.cubic + ')';
        }
    }

    public MeasuredPolygon(Measurer measurer, List list, List list2, MutableFloatList mutableFloatList) {
        if (mutableFloatList._size != list2.size() + 1) {
            Path$$ExternalSyntheticBUOutline0.m("Outline progress size is expected to be the cubics size + 1");
            throw null;
        }
        if (mutableFloatList._size == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("FloatList is empty.");
        }
        int i = 0;
        float f = 0.0f;
        if (mutableFloatList.content[0] != 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("First outline progress value is expected to be zero");
            throw null;
        }
        if (mutableFloatList._size == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("FloatList is empty.");
        }
        if (mutableFloatList.content[mutableFloatList._size - 1] != 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Last outline progress value is expected to be one");
            throw null;
        }
        this.measurer = measurer;
        this.features = list;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        while (i < size) {
            int i2 = i + 1;
            if (mutableFloatList.get(i2) - mutableFloatList.get(i) > 1.0E-4f) {
                arrayList.add(new MeasuredCubic((Cubic) list2.get(i), f, mutableFloatList.get(i2)));
                f = mutableFloatList.get(i2);
            }
            i = i2;
        }
        MeasuredCubic measuredCubic = (MeasuredCubic) arrayList.get(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
        float f2 = measuredCubic.startOutlineProgress;
        if (1.0f < f2) {
            Path$$ExternalSyntheticBUOutline0.m("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            throw null;
        }
        measuredCubic.startOutlineProgress = f2;
        measuredCubic.endOutlineProgress = 1.0f;
        this.cubics = arrayList;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof MeasuredCubic) {
            return super.contains((MeasuredCubic) obj);
        }
        return false;
    }

    public final MeasuredPolygon cutAndShift(float f) {
        float fPositiveModulo;
        if (0.0f > f || f > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Cutting point is expected to be between 0 and 1");
            return null;
        }
        if (f < 1.0E-4f) {
            return this;
        }
        Iterator<MeasuredCubic> it = this.cubics.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            MeasuredCubic next = it.next();
            float startOutlineProgress = next.getStartOutlineProgress();
            if (f <= next.getEndOutlineProgress() && startOutlineProgress <= f) {
                break;
            }
            i++;
        }
        Pair<MeasuredCubic, MeasuredCubic> pairCutAtProgress = this.cubics.get(i).cutAtProgress(f);
        MeasuredCubic measuredCubic = (MeasuredCubic) pairCutAtProgress.component1();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(((MeasuredCubic) pairCutAtProgress.component2()).getCubic());
        int size = this.cubics.size();
        for (int i2 = 1; i2 < size; i2++) {
            List<MeasuredCubic> list = this.cubics;
            listMutableListOf.add(list.get((i2 + i) % list.size()).getCubic());
        }
        listMutableListOf.add(measuredCubic.getCubic());
        MutableFloatList mutableFloatList = new MutableFloatList(this.cubics.size() + 2);
        int size2 = this.cubics.size() + 2;
        for (int i3 = 0; i3 < size2; i3++) {
            if (i3 == 0) {
                fPositiveModulo = 0.0f;
            } else if (i3 == this.cubics.size() + 1) {
                fPositiveModulo = 1.0f;
            } else {
                fPositiveModulo = Utils.positiveModulo(this.cubics.get(((i + i3) - 1) % this.cubics.size()).getEndOutlineProgress() - f);
            }
            mutableFloatList.add(fPositiveModulo);
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size3 = this.features.size();
        for (int i4 = 0; i4 < size3; i4++) {
            listCreateListBuilder.add(new ProgressableFeature(Utils.positiveModulo(this.features.get(i4).getProgress() - f), this.features.get(i4).getFeature()));
        }
        return new MeasuredPolygon(this.measurer, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), listMutableListOf, mutableFloatList);
    }

    @Override // java.util.List
    public MeasuredCubic get(int i) {
        return this.cubics.get(i);
    }

    public final List<ProgressableFeature> getFeatures() {
        return this.features;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.cubics.size();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof MeasuredCubic) {
            return super.indexOf((MeasuredCubic) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof MeasuredCubic) {
            return super.lastIndexOf((MeasuredCubic) obj);
        }
        return -1;
    }
}
