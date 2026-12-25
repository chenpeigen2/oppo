package com.android.systemui.biometrics.domain.interactor;

import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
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
/* loaded from: classes3.dex */
public final class SideFpsSensorInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Optional $fingerprintInteractiveToAuthProvider$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideFpsSensorInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, Optional optional) {
        super(3, continuation);
        this.$fingerprintInteractiveToAuthProvider$inlined = optional;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SideFpsSensorInteractor$special$$inlined$flatMapLatest$1 sideFpsSensorInteractor$special$$inlined$flatMapLatest$1 = new SideFpsSensorInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$fingerprintInteractiveToAuthProvider$inlined);
        sideFpsSensorInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        sideFpsSensorInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return sideFpsSensorInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue() && !this.$fingerprintInteractiveToAuthProvider$inlined.isEmpty()) {
                this.$fingerprintInteractiveToAuthProvider$inlined.get().getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Flow flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(false));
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
