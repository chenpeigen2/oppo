package com.android.systemui.flashlight.data.repository;

import com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.flashlight.shared.model.FlashlightModel$Unavailable$Permanently$NotSupported;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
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
public final class FlashlightRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FlashlightRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightRepositoryImpl$special$$inlined$flatMapLatest$1(FlashlightRepositoryImpl flashlightRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = flashlightRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlashlightRepositoryImpl$special$$inlined$flatMapLatest$1 flashlightRepositoryImpl$special$$inlined$flatMapLatest$1 = new FlashlightRepositoryImpl$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        flashlightRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        flashlightRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return flashlightRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) obj2;
            if (flashlightInfo instanceof FlashlightRepositoryImpl.FlashlightInfo.NotSupported) {
                flowFlowOf = FlowKt.flowOf(FlashlightModel$Unavailable$Permanently$NotSupported.INSTANCE);
            } else if (flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$Initial) {
                flowFlowOf = FlowKt.flowOf(FlashlightModel.Unavailable.Temporarily.Loading.INSTANCE);
            } else if (flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$ErrorLoading) {
                flowFlowOf = this.this$0.reconnectFlow;
            } else {
                if (!(flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                flowFlowOf = this.this$0._state;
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
