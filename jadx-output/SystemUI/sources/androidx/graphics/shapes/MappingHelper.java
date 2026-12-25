package androidx.graphics.shapes;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MappingHelper {
    private final List<Pair<Float, Float>> mapping = new ArrayList();
    private final Set<ProgressableFeature> usedF1 = new LinkedHashSet();
    private final Set<ProgressableFeature> usedF2 = new LinkedHashSet();

    public final void addMapping(ProgressableFeature progressableFeature, ProgressableFeature progressableFeature2) {
        if (this.usedF1.contains(progressableFeature) || this.usedF2.contains(progressableFeature2)) {
            return;
        }
        List<Pair<Float, Float>> list = this.mapping;
        Float fValueOf = Float.valueOf(progressableFeature.getProgress());
        int size = list.size();
        MappingHelper$addMapping$$inlined$binarySearchBy$default$1 mappingHelper$addMapping$$inlined$binarySearchBy$default$1 = new MappingHelper$addMapping$$inlined$binarySearchBy$default$1();
        mappingHelper$addMapping$$inlined$binarySearchBy$default$1.$key = fValueOf;
        VarHandle.storeStoreFence();
        int iBinarySearch = CollectionsKt__CollectionsKt.binarySearch(list, 0, size, mappingHelper$addMapping$$inlined$binarySearchBy$default$1);
        if (iBinarySearch >= 0) {
            Path$$ExternalSyntheticBUOutline0.m("There can't be two features with the same progress");
            return;
        }
        int i = (-iBinarySearch) - 1;
        int size2 = this.mapping.size();
        if (size2 >= 1) {
            Pair<Float, Float> pair = this.mapping.get(((i + size2) - 1) % size2);
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            Pair<Float, Float> pair2 = this.mapping.get(i % size2);
            float fFloatValue3 = ((Number) pair2.component1()).floatValue();
            float fFloatValue4 = ((Number) pair2.component2()).floatValue();
            if (FloatMappingKt.progressDistance(progressableFeature.getProgress(), fFloatValue) < 1.0E-4f || FloatMappingKt.progressDistance(progressableFeature.getProgress(), fFloatValue3) < 1.0E-4f || FloatMappingKt.progressDistance(progressableFeature2.getProgress(), fFloatValue2) < 1.0E-4f || FloatMappingKt.progressDistance(progressableFeature2.getProgress(), fFloatValue4) < 1.0E-4f) {
                return;
            }
            if (size2 > 1) {
                float progress = progressableFeature2.getProgress();
                if (fFloatValue4 >= fFloatValue2) {
                    if (fFloatValue2 > progress || progress > fFloatValue4) {
                        return;
                    }
                } else if (progress < fFloatValue2 && progress > fFloatValue4) {
                    return;
                }
            }
        }
        this.mapping.add(i, TuplesKt.to(Float.valueOf(progressableFeature.getProgress()), Float.valueOf(progressableFeature2.getProgress())));
        this.usedF1.add(progressableFeature);
        this.usedF2.add(progressableFeature2);
    }

    public final List<Pair<Float, Float>> getMapping() {
        return this.mapping;
    }
}
