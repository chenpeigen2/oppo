package com.android.systemui.dreams.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DreamSetupViewModel$handleDismiss$1 extends SuspendLambda implements Function2 {
    int I$0;
    int label;
    final /* synthetic */ DreamSetupViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamSetupViewModel$handleDismiss$1(DreamSetupViewModel dreamSetupViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dreamSetupViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DreamSetupViewModel$handleDismiss$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamSetupViewModel$handleDismiss$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if (r1.dismiss(com.android.systemui.communal.domain.definition.UprightChargingSetupDefinition.FLOW_ID, r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            java.lang.String r2 = "upright_charging_mode"
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L15:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L32
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel r6 = r5.this$0
            com.android.systemui.communal.data.repository.ContextualSetupRepository r6 = com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel.access$getContextualSetupRepository$p(r6)
            r5.label = r4
            java.lang.Object r6 = r6.incrementFailureCount(r2, r5)
            if (r6 != r0) goto L32
            goto L50
        L32:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel r1 = r5.this$0
            int r1 = com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel.access$getMaxDismissCount(r1)
            if (r6 < r1) goto L51
            com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel r1 = r5.this$0
            com.android.systemui.communal.data.repository.ContextualSetupRepository r1 = com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel.access$getContextualSetupRepository$p(r1)
            r5.I$0 = r6
            r5.label = r3
            java.lang.Object r5 = r1.dismiss(r2, r5)
            if (r5 != r0) goto L51
        L50:
            return r0
        L51:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel$handleDismiss$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
