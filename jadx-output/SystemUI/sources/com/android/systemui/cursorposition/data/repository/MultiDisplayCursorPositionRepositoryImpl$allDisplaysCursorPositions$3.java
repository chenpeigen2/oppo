package com.android.systemui.cursorposition.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ MultiDisplayCursorPositionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3(MultiDisplayCursorPositionRepositoryImpl multiDisplayCursorPositionRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = multiDisplayCursorPositionRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 = new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3(this.this$0, continuation);
        multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3.I$0 = ((Number) obj).intValue();
        return multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow cursorPositions;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SingleDisplayCursorPositionRepository singleDisplayCursorPositionRepository = (SingleDisplayCursorPositionRepository) this.this$0.cursorRepositories.get(i);
        return (singleDisplayCursorPositionRepository == null || (cursorPositions = singleDisplayCursorPositionRepository.getCursorPositions()) == null) ? FlowKt.emptyFlow() : cursorPositions;
    }
}
