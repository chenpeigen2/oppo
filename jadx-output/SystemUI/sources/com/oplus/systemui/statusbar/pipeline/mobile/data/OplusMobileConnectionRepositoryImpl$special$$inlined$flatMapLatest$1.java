package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ CoroutineDispatcher $bgDispatcher$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OplusMobileConnectionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1(Continuation continuation, CoroutineDispatcher coroutineDispatcher, OplusMobileConnectionRepositoryImpl oplusMobileConnectionRepositoryImpl) {
        super(3, continuation);
        this.$bgDispatcher$inlined = coroutineDispatcher;
        this.this$0 = oplusMobileConnectionRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1 oplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1 = new OplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$bgDispatcher$inlined, this.this$0);
        oplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        oplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return oplusMobileConnectionRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            SubscriptionModel subscriptionModel = (SubscriptionModel) obj2;
            if (subscriptionModel == null || (flowFlowOf = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new OplusMobileConnectionRepositoryImpl$capabilityType$1$1$1(subscriptionModel.getPhoneId(), this.this$0, null)), this.$bgDispatcher$inlined)) == null) {
                flowFlowOf = FlowKt.flowOf(new CapabilityTypeModel());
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
