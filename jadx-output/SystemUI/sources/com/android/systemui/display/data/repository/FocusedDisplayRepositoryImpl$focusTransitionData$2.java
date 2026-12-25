package com.android.systemui.display.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FocusedDisplayRepositoryImpl$focusTransitionData$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ LogBuffer $logBuffer;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusedDisplayRepositoryImpl$focusTransitionData$2(LogBuffer logBuffer, Continuation continuation) {
        super(2, continuation);
        this.$logBuffer = logBuffer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FocusedDisplayRepositoryImpl$focusTransitionData$2 focusedDisplayRepositoryImpl$focusTransitionData$2 = new FocusedDisplayRepositoryImpl$focusTransitionData$2(this.$logBuffer, continuation);
        focusedDisplayRepositoryImpl$focusTransitionData$2.L$0 = obj;
        return focusedDisplayRepositoryImpl$focusTransitionData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FocusedDisplayRepositoryImpl$focusTransitionData$2) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.$logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        FocusedDisplayRepositoryImpl$focusTransitionData$2$$ExternalSyntheticLambda0 focusedDisplayRepositoryImpl$focusTransitionData$2$$ExternalSyntheticLambda0 = new FocusedDisplayRepositoryImpl$focusTransitionData$2$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("FocusedDisplayRepository", logLevel, focusedDisplayRepositoryImpl$focusTransitionData$2$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(pair.toString());
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }
}
