package com.android.systemui.statusbar.chips.call.domain.interactor;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CallChipInteractor$ongoingCallState$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CallChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallChipInteractor$ongoingCallState$2(CallChipInteractor callChipInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = callChipInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CallChipInteractor$ongoingCallState$2 callChipInteractor$ongoingCallState$2 = new CallChipInteractor$ongoingCallState$2(this.this$0, continuation);
        callChipInteractor$ongoingCallState$2.L$0 = obj;
        return callChipInteractor$ongoingCallState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CallChipInteractor$ongoingCallState$2) create((OngoingCallModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingCallModel ongoingCallModel = (OngoingCallModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Logger logger = this.this$0.logger;
        CallChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0 callChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0 = new CallChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0();
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, callChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(ongoingCallModel.logString());
        logger.getBuffer().commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
