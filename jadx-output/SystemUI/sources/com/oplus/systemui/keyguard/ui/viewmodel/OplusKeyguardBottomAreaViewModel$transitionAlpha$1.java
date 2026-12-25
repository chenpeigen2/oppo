package com.oplus.systemui.keyguard.ui.viewmodel;

import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class OplusKeyguardBottomAreaViewModel$transitionAlpha$1 extends SuspendLambda implements Function4 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    int label;
    final /* synthetic */ OplusKeyguardBottomAreaViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardBottomAreaViewModel$transitionAlpha$1(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusKeyguardBottomAreaViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        OplusKeyguardBottomAreaViewModel$transitionAlpha$1 oplusKeyguardBottomAreaViewModel$transitionAlpha$1 = new OplusKeyguardBottomAreaViewModel$transitionAlpha$1(this.this$0, (Continuation) obj4);
        oplusKeyguardBottomAreaViewModel$transitionAlpha$1.F$0 = fFloatValue;
        oplusKeyguardBottomAreaViewModel$transitionAlpha$1.F$1 = fFloatValue2;
        oplusKeyguardBottomAreaViewModel$transitionAlpha$1.F$2 = fFloatValue3;
        return oplusKeyguardBottomAreaViewModel$transitionAlpha$1.invokeSuspend(Unit.INSTANCE);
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
        OplusKeyguardBottomAreaColorHelper oplusKeyguardBottomAreaColorHelper = (OplusKeyguardBottomAreaColorHelper) this.this$0.keyguardBottomAreaColorHelper.get();
        boolean zBooleanValue = ((Boolean) this.this$0.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
        oplusKeyguardBottomAreaColorHelper.getClass();
        return Boxing.boxFloat(((NotificationPanelViewControllerExImp) this.this$0.notificationPanelViewControllerExImp.get()).adjustKeyguardBottomAreaExpansionAlpha(OplusKeyguardBottomAreaColorHelper.getAlphaAffectedByQS(f, f2, zBooleanValue)) * f3);
    }
}
