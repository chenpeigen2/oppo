package com.android.systemui.utils.coroutines.flow;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class LatestConflatedKt {
    public static final <T, R> Flow flatMapLatestConflated(Flow flow, Function2 function2) {
        return FlowKt.conflate(FlowKt.transformLatest(flow, new LatestConflatedKt$flatMapLatestConflated$$inlined$flatMapLatest$1(function2, null)));
    }

    public static final <T, R> Flow mapLatestConflated(Flow flow, Function2 function2) {
        return FlowKt.conflate(FlowKt.mapLatest(flow, function2));
    }

    public static final <T, R> Flow transformLatestConflated(Flow flow, Function3 function3) {
        return FlowKt.conflate(FlowKt.transformLatest(flow, function3));
    }
}
