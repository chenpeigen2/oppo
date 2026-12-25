package com.android.systemui.util.kotlin;

import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BooleanFlowOperators {
    public static final BooleanFlowOperators INSTANCE = new BooleanFlowOperators();

    public static final Flow all(Iterable<? extends Flow> iterable) {
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(iterable).toArray(new Flow[0]);
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1 = new BooleanFlowOperators$not$$inlined$map$1(1);
        booleanFlowOperators$not$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(booleanFlowOperators$not$$inlined$map$1);
    }

    @SafeVarargs
    public static final Flow allOf(Flow... flowArr) {
        return all((Iterable<? extends Flow>) ArraysKt___ArraysKt.asIterable(flowArr));
    }

    public static final Flow any(Iterable<? extends Flow> iterable) {
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(iterable).toArray(new Flow[0]);
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1 = new BooleanFlowOperators$not$$inlined$map$1(2);
        booleanFlowOperators$not$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(booleanFlowOperators$not$$inlined$map$1);
    }

    @SafeVarargs
    public static final Flow anyOf(Flow... flowArr) {
        return any((Iterable<? extends Flow>) ArraysKt___ArraysKt.asIterable(flowArr));
    }

    public static final Flow none(Flow[] flowArr) {
        return noneOf((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }

    @SafeVarargs
    public static final Flow noneOf(Flow... flowArr) {
        return not(anyOf((Flow[]) Arrays.copyOf(flowArr, flowArr.length)));
    }

    public static final Flow not(Flow flow) {
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1 = new BooleanFlowOperators$not$$inlined$map$1(0);
        booleanFlowOperators$not$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return booleanFlowOperators$not$$inlined$map$1;
    }

    public static final Flow none(Iterable<? extends Flow> iterable) {
        return not(any(iterable));
    }

    public static final Flow all(Flow[] flowArr) {
        return allOf((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }

    public static final Flow any(Flow[] flowArr) {
        return anyOf((Flow[]) Arrays.copyOf(flowArr, flowArr.length));
    }
}
