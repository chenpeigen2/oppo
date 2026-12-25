package com.android.systemui.shared.condition;

import java.util.Collection;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CombinedCondition$start$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Map $groupedConditions$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CombinedCondition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedCondition$start$$inlined$flatMapLatest$1(Continuation continuation, CombinedCondition combinedCondition, Map map) {
        super(3, continuation);
        this.this$0 = combinedCondition;
        this.$groupedConditions$inlined = map;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CombinedCondition$start$$inlined$flatMapLatest$1 combinedCondition$start$$inlined$flatMapLatest$1 = new CombinedCondition$start$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$groupedConditions$inlined);
        combinedCondition$start$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        combinedCondition$start$$inlined$flatMapLatest$1.L$1 = obj2;
        return combinedCondition$start$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean bool = (Boolean) obj2;
            if (bool == null) {
                CombinedCondition combinedCondition = this.this$0;
                Collection collection = (Collection) this.$groupedConditions$inlined.getOrDefault(Boxing.boxBoolean(false), CollectionsKt__CollectionsKt.emptyList());
                combinedCondition.getClass();
                flowFlowOf = FlowKt.callbackFlow(new CombinedCondition$lazilyEvaluate$1(collection, false, combinedCondition, null));
            } else {
                flowFlowOf = FlowKt.flowOf(bool);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
