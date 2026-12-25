package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.viewmodel.ToDozingEndStateTransitionViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ToDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ToDozingEndStateTransitionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel) {
        super(3, continuation);
        this.this$0 = toDozingEndStateTransitionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ToDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1 toDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1 = new ToDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        toDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        toDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return toDozingEndStateTransitionViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ((Boolean) obj2).booleanValue();
            ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel = this.this$0;
            ToDozingEndStateTransitionViewModel.Companion companion = ToDozingEndStateTransitionViewModel.Companion;
            toDozingEndStateTransitionViewModel.getClass();
            Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.flowOf((Object) null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFilterNotNull, this) == coroutine_suspended) {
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
