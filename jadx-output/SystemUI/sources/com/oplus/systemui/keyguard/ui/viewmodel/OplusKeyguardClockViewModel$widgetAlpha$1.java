package com.oplus.systemui.keyguard.ui.viewmodel;

import com.oplus.systemui.aod.display.SmoothTransitionController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardClockViewModel$widgetAlpha$1 extends SuspendLambda implements Function4 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    int label;
    final /* synthetic */ OplusKeyguardClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardClockViewModel$widgetAlpha$1(OplusKeyguardClockViewModel oplusKeyguardClockViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusKeyguardClockViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        OplusKeyguardClockViewModel$widgetAlpha$1 oplusKeyguardClockViewModel$widgetAlpha$1 = new OplusKeyguardClockViewModel$widgetAlpha$1(this.this$0, (Continuation) obj4);
        oplusKeyguardClockViewModel$widgetAlpha$1.F$0 = fFloatValue;
        oplusKeyguardClockViewModel$widgetAlpha$1.F$1 = fFloatValue2;
        oplusKeyguardClockViewModel$widgetAlpha$1.F$2 = fFloatValue3;
        return oplusKeyguardClockViewModel$widgetAlpha$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        float f2 = this.F$1;
        float f3 = this.F$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = SmoothTransitionController.Companion.getInstance(this.this$0.context).getCurrentUiState().ordinal();
        return Boxing.boxFloat((iOrdinal == 1 || iOrdinal == 3) ? 0.0f : iOrdinal != 5 ? Math.min(f, Math.min(f2, f3)) : 1.0f);
    }
}
