package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__DistinctKt {
    private static final Function1 defaultKeySelector = new FlowKt__DistinctKt$$ExternalSyntheticLambda0();
    private static final Function2 defaultAreEquivalent = new FlowKt__DistinctKt$$ExternalSyntheticLambda1();

    public static final <T> Flow distinctUntilChanged(Flow flow) {
        return flow instanceof StateFlow ? flow : distinctUntilChangedBy$FlowKt__DistinctKt(flow, defaultKeySelector, defaultAreEquivalent);
    }

    public static final <T, K> Flow distinctUntilChangedBy(Flow flow, Function1 function1) {
        return distinctUntilChangedBy$FlowKt__DistinctKt(flow, function1, defaultAreEquivalent);
    }

    public static final DistinctFlowImpl distinctUntilChangedBy$FlowKt__DistinctKt(Flow flow, Function1 function1, Function2 function2) {
        if (flow instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) flow;
            if (distinctFlowImpl.keySelector == function1 && distinctFlowImpl.areEquivalent == function2) {
                return distinctFlowImpl;
            }
        }
        return new DistinctFlowImpl(flow, function1, function2);
    }

    public static final <T> Flow distinctUntilChanged(Flow flow, Function2 function2) {
        Function1 function1 = defaultKeySelector;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        return distinctUntilChangedBy$FlowKt__DistinctKt(flow, function1, function2);
    }
}
