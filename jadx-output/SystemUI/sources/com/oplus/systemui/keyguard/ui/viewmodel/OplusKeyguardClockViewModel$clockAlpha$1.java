package com.oplus.systemui.keyguard.ui.viewmodel;

import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardClockViewModel$clockAlpha$1 extends SuspendLambda implements Function5 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        OplusKeyguardClockViewModel$clockAlpha$1 oplusKeyguardClockViewModel$clockAlpha$1 = new OplusKeyguardClockViewModel$clockAlpha$1(5, (Continuation) obj5);
        oplusKeyguardClockViewModel$clockAlpha$1.F$0 = fFloatValue;
        oplusKeyguardClockViewModel$clockAlpha$1.F$1 = fFloatValue2;
        oplusKeyguardClockViewModel$clockAlpha$1.F$2 = fFloatValue3;
        oplusKeyguardClockViewModel$clockAlpha$1.L$0 = (OneShotState) obj4;
        return oplusKeyguardClockViewModel$clockAlpha$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        float f2 = this.F$1;
        float f3 = this.F$2;
        OneShotState oneShotState = (OneShotState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = oneShotState.ordinal();
        return Boxing.boxFloat((iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 4 || iOrdinal == 6) ? 1.0f : Math.min(f, Math.min(f2, f3)));
    }
}
