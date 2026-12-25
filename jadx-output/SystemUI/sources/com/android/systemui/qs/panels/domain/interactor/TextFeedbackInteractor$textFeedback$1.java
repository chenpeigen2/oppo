package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class TextFeedbackInteractor$textFeedback$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ TextFeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFeedbackInteractor$textFeedback$1(TextFeedbackInteractor textFeedbackInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = textFeedbackInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TextFeedbackInteractor$textFeedback$1 textFeedbackInteractor$textFeedback$1 = new TextFeedbackInteractor$textFeedback$1(this.this$0, (Continuation) obj3);
        textFeedbackInteractor$textFeedback$1.L$0 = (FlowCollector) obj;
        textFeedbackInteractor$textFeedback$1.L$1 = (TextFeedbackRequestModel) obj2;
        return textFeedbackInteractor$textFeedback$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r5, r7) == r2) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r7.L$1
            com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel r1 = (com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r7.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L25
            if (r3 == r5) goto L21
            if (r3 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L1a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L39
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r5
            java.lang.Object r8 = r0.emit(r1, r7)
            if (r8 != r2) goto L39
            goto L5b
        L39:
            com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel$NoFeedback r8 = com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel.NoFeedback.INSTANCE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L65
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$Companion r8 = com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.Companion
            long r5 = r8.m6434getCLEAR_DELAYUwyO8pc()
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r8
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r5, r7)
            if (r8 != r2) goto L5c
        L5b:
            return r2
        L5c:
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor r7 = r7.this$0
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository r7 = com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.access$getRepository$p(r7)
            r7.clearTextFeedback()
        L65:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$textFeedback$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
