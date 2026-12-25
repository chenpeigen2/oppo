package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptViewModel$special$$inlined$combine$4$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PromptViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptViewModel$special$$inlined$combine$4$3(PromptViewModel promptViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promptViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$special$$inlined$combine$4$3 promptViewModel$special$$inlined$combine$4$3 = new PromptViewModel$special$$inlined$combine$4$3(this.this$0, (Continuation) obj3);
        promptViewModel$special$$inlined$combine$4$3.L$0 = (FlowCollector) obj;
        promptViewModel$special$$inlined$combine$4$3.L$1 = (Object[]) obj2;
        return promptViewModel$special$$inlined$combine$4$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r14.L$1
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r14.label
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L1f
            if (r3 != r5) goto L19
            kotlin.ResultKt.throwOnFailure(r15)
            goto L96
        L19:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
            return r4
        L1f:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = 0
            r3 = r1[r15]
            r6 = r1[r5]
            r7 = 2
            r8 = r1[r7]
            r9 = 3
            r10 = r1[r9]
            r11 = 4
            r12 = r1[r11]
            r13 = 5
            r13 = r1[r13]
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            com.android.systemui.biometrics.shared.model.BiometricModalities r12 = (com.android.systemui.biometrics.shared.model.BiometricModalities) r12
            com.android.systemui.biometrics.ui.PromptPosition r10 = (com.android.systemui.biometrics.ui.PromptPosition) r10
            com.android.systemui.biometrics.ui.PromptSize r8 = (com.android.systemui.biometrics.ui.PromptSize) r8
            com.android.systemui.biometrics.shared.model.PromptKind r6 = (com.android.systemui.biometrics.shared.model.PromptKind) r6
            android.graphics.Rect r3 = (android.graphics.Rect) r3
            int r3 = r10.ordinal()
            if (r3 == 0) goto L79
            if (r3 == r5) goto L69
            if (r3 == r7) goto L5f
            if (r3 == r9) goto L56
            if (r3 != r11) goto L52
            goto L79
        L52:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r4
        L56:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r3 = r14.this$0
            int r3 = com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.access$getHorizontalPadding(r3, r8, r12, r13)
            r4 = r15
        L5d:
            r6 = r4
            goto L7c
        L5f:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r3 = r14.this$0
            int r3 = com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.access$getHorizontalPadding(r3, r8, r12, r13)
            r4 = r15
            r6 = r3
            r3 = r4
            goto L7c
        L69:
            boolean r3 = r6.isOnePaneNoSensorLandscapeBiometric()
            if (r3 == 0) goto L71
            r3 = r15
            goto L75
        L71:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r3 = r14.this$0
            int r3 = r3.mediumTopGuidelinePadding
        L75:
            r6 = r15
            r4 = r3
            r3 = r6
            goto L7c
        L79:
            r3 = r15
            r4 = r3
            goto L5d
        L7c:
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>(r3, r4, r6, r15)
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r14.L$0 = r15
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r14.L$1 = r15
            r14.label = r5
            java.lang.Object r14 = r0.emit(r7, r14)
            if (r14 != r2) goto L96
            return r2
        L96:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$4$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
