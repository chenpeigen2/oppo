package com.android.mechanics.spec.builder;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionSpecBuilderImpl$placeEffects_nnq2ods$lambda$4$$inlined$sortBy$1 implements Comparator {
    public /* synthetic */ MotionSpecBuilderImpl this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long j = this.this$0.absoluteEffectPlacements.get(((Number) obj).intValue());
        EffectPlacement.m5244constructorimpl(j);
        Double dValueOf = Double.valueOf(EffectPlacement.m5248x4534d3bc(j));
        long j2 = this.this$0.absoluteEffectPlacements.get(((Number) obj2).intValue());
        EffectPlacement.m5244constructorimpl(j2);
        return ComparisonsKt__ComparisonsKt.compareValues(dValueOf, Double.valueOf(EffectPlacement.m5248x4534d3bc(j2)));
    }
}
