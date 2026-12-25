package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class AodBurnInViewModel$burnIn$4 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AodBurnInViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodBurnInViewModel$burnIn$4(AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aodBurnInViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AodBurnInViewModel$burnIn$4 aodBurnInViewModel$burnIn$4 = new AodBurnInViewModel$burnIn$4(this.this$0, continuation);
        aodBurnInViewModel$burnIn$4.L$0 = obj;
        return aodBurnInViewModel$burnIn$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodBurnInViewModel$burnIn$4) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (r0.emit(r2, r7) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0094, code lost:
    
        if (r0.emit(r2, r7) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        return r1;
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
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L25
            if (r2 == r5) goto L1d
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L17
            goto L1d
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r6
        L1d:
            java.lang.Object r7 = r7.L$1
            com.android.systemui.keyguard.shared.model.TransitionStep r7 = (com.android.systemui.keyguard.shared.model.TransitionStep) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L97
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel r8 = r7.this$0
            com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r8 = com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel.access$getKeyguardTransitionInteractor$p(r8)
            kotlinx.coroutines.flow.StateFlow r8 = r8.getTransitionState()
            java.lang.Object r8 = r8.getValue()
            com.android.systemui.keyguard.shared.model.TransitionStep r8 = (com.android.systemui.keyguard.shared.model.TransitionStep) r8
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.AOD
            boolean r2 = com.android.systemui.keyguard.shared.model.TransitionStep.isTransitioning$default(r8, r2, r5)
            if (r2 == 0) goto L55
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r2
            r7.label = r5
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r1) goto L97
            goto L96
        L55:
            boolean r2 = com.android.systemui.keyguard.shared.model.TransitionStep.isTransitioning$default(r8, r6, r4)
            r5 = 27
            if (r2 == 0) goto L7d
            r2 = 1065353216(0x3f800000, float:1.0)
            float r3 = r8.getValue()
            float r2 = r2 - r3
            com.android.systemui.keyguard.shared.model.TransitionStep r2 = com.android.systemui.keyguard.shared.model.TransitionStep.copy$default(r8, r2, r6, r5)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r3
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r8
            r7.label = r4
            java.lang.Object r7 = r0.emit(r2, r7)
            if (r7 != r1) goto L97
            goto L96
        L7d:
            r2 = 0
            com.android.systemui.keyguard.shared.model.TransitionStep r2 = com.android.systemui.keyguard.shared.model.TransitionStep.copy$default(r8, r2, r6, r5)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r4
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r8
            r7.label = r3
            java.lang.Object r7 = r0.emit(r2, r7)
            if (r7 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel$burnIn$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
