package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentSemanticValues;
import com.android.mechanics.spec.SemanticValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DirectionalSpecBuilderKt {
    public static final DirectionalMotionSpec directionalMotionSpec(Mapping mapping, SegmentHaptics segmentHaptics, List<? extends SemanticValue> list) {
        Breakpoint.Companion companion = Breakpoint.Companion;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Breakpoint[]{companion.getMinLimit(), companion.getMaxLimit()});
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(mapping);
        List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(segmentHaptics);
        List<? extends SemanticValue> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (SemanticValue semanticValue : list2) {
            arrayList.add(new SegmentSemanticValues(semanticValue.getKey(), CollectionsKt__CollectionsJVMKt.listOf(semanticValue.getValue())));
        }
        return new DirectionalMotionSpec(listListOf, listListOf2, listListOf3, arrayList);
    }

    /* renamed from: directionalMotionSpec-I2IhCTw, reason: not valid java name */
    public static final DirectionalMotionSpec m5239directionalMotionSpecI2IhCTw(long j, Mapping mapping, List<? extends SemanticValue> list, Function1 function1) {
        DirectionalBuilderImpl directionalBuilderImpl = new DirectionalBuilderImpl(j, list);
        directionalBuilderImpl.prepareBuilderFn(mapping, SegmentHaptics.None.INSTANCE, CollectionsKt__CollectionsKt.emptyList());
        function1.invoke(directionalBuilderImpl);
        directionalBuilderImpl.finalizeBuilderFn(Breakpoint.Companion.getMaxLimit());
        return directionalBuilderImpl.build();
    }

    /* renamed from: effectsDirectionalMotionSpec-sD52YQs, reason: not valid java name */
    public static final DirectionalMotionSpec m5241effectsDirectionalMotionSpecsD52YQs(MotionBuilderContext motionBuilderContext, Mapping mapping, List<? extends SemanticValue> list, long j, Function1 function1) {
        return m5239directionalMotionSpecI2IhCTw(j, mapping, list, function1);
    }

    /* renamed from: spatialDirectionalMotionSpec-sD52YQs, reason: not valid java name */
    public static final DirectionalMotionSpec m5242spatialDirectionalMotionSpecsD52YQs(MotionBuilderContext motionBuilderContext, Mapping mapping, List<? extends SemanticValue> list, long j, Function1 function1) {
        return m5239directionalMotionSpecI2IhCTw(j, mapping, list, function1);
    }
}
