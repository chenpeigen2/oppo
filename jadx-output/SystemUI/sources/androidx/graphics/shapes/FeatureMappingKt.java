package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import androidx.graphics.shapes.Feature;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FeatureMappingKt {
    private static final List<Pair<Float, Float>> IdentityMapping;
    private static final String LOG_TAG;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Pair pair = TuplesKt.to(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        IdentityMapping = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{pair, TuplesKt.to(fValueOf2, fValueOf2)});
        LOG_TAG = "FeatureMapping";
    }

    public static final List<Pair<Float, Float>> doMapping(List<ProgressableFeature> list, List<ProgressableFeature> list2) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        for (ProgressableFeature progressableFeature : list) {
            for (ProgressableFeature progressableFeature2 : list2) {
                float fFeatureDistSquared = featureDistSquared(progressableFeature.getFeature(), progressableFeature2.getFeature());
                if (fFeatureDistSquared != Float.MAX_VALUE) {
                    listCreateListBuilder.add(new DistanceVertex(fFeatureDistSquared, progressableFeature, progressableFeature2));
                }
            }
        }
        List<DistanceVertex> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), new FeatureMappingKt$doMapping$$inlined$sortedBy$1());
        if (listSortedWith.isEmpty()) {
            return IdentityMapping;
        }
        if (listSortedWith.size() == 1) {
            DistanceVertex distanceVertex = (DistanceVertex) CollectionsKt___CollectionsKt.first(listSortedWith);
            float progress = distanceVertex.getF1().getProgress();
            float progress2 = distanceVertex.getF2().getProgress();
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(progress), Float.valueOf(progress2)), TuplesKt.to(Float.valueOf((progress + 0.5f) % 1.0f), Float.valueOf((progress2 + 0.5f) % 1.0f))});
        }
        MappingHelper mappingHelper = new MappingHelper();
        for (DistanceVertex distanceVertex2 : listSortedWith) {
            mappingHelper.addMapping(distanceVertex2.getF1(), distanceVertex2.getF2());
        }
        return mappingHelper.getMapping();
    }

    public static final float featureDistSquared(Feature feature, Feature feature2) {
        if ((feature instanceof Feature.Corner) && (feature2 instanceof Feature.Corner) && ((Feature.Corner) feature).getConvex() != ((Feature.Corner) feature2).getConvex()) {
            return Float.MAX_VALUE;
        }
        long jM4647minusybeJwSQ = PointKt.m4647minusybeJwSQ(featureRepresentativePoint(feature), featureRepresentativePoint(feature2));
        return (PointKt.m4646getYDnnuFBc(jM4647minusybeJwSQ) * PointKt.m4646getYDnnuFBc(jM4647minusybeJwSQ)) + (PointKt.m4645getXDnnuFBc(jM4647minusybeJwSQ) * PointKt.m4645getXDnnuFBc(jM4647minusybeJwSQ));
    }

    public static final DoubleMapper featureMapper(List<ProgressableFeature> list, List<ProgressableFeature> list2) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).getFeature() instanceof Feature.Corner) {
                listCreateListBuilder.add(list.get(i));
            }
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (list2.get(i2).getFeature() instanceof Feature.Corner) {
                listCreateListBuilder2.add(list2.get(i2));
            }
        }
        Pair[] pairArr = (Pair[]) doMapping(listBuild, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2)).toArray(new Pair[0]);
        return new DoubleMapper((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    public static final long featureRepresentativePoint(Feature feature) {
        return FloatFloatPair.m25constructorimpl((((Cubic) CollectionsKt___CollectionsKt.last((List) feature.getCubics())).getAnchor1X() + ((Cubic) CollectionsKt___CollectionsKt.first((List) feature.getCubics())).getAnchor0X()) / 2.0f, (((Cubic) CollectionsKt___CollectionsKt.last((List) feature.getCubics())).getAnchor1Y() + ((Cubic) CollectionsKt___CollectionsKt.first((List) feature.getCubics())).getAnchor0Y()) / 2.0f);
    }
}
