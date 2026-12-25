package com.android.systemui.cursorposition.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MultiDisplayCursorPositionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2(MultiDisplayCursorPositionRepositoryImpl multiDisplayCursorPositionRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = multiDisplayCursorPositionRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2 multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2 = new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2(this.this$0, continuation);
        multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2.L$0 = obj;
        return multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowAsFlow = FlowKt.asFlow((Iterable) this.this$0.displayRepository.getDisplayIds().getValue());
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowAsFlow, this) == coroutine_suspended) {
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
