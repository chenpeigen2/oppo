package com.oplus.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusKeyguardClockViewModel$clockScale$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        OplusKeyguardClockViewModel$clockScale$1 oplusKeyguardClockViewModel$clockScale$1 = new OplusKeyguardClockViewModel$clockScale$1(3, (Continuation) obj3);
        oplusKeyguardClockViewModel$clockScale$1.F$0 = fFloatValue;
        oplusKeyguardClockViewModel$clockScale$1.F$1 = fFloatValue2;
        return oplusKeyguardClockViewModel$clockScale$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        float fMin = this.F$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (fMin <= 1.0f) {
            fMin = MathUtils.min(f, fMin);
        }
        return Boxing.boxFloat(fMin);
    }
}
