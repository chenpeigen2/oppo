package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardInteractor$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ KeyguardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$special$$inlined$flatMapLatest$3(KeyguardInteractor keyguardInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = keyguardInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardInteractor$special$$inlined$flatMapLatest$3 keyguardInteractor$special$$inlined$flatMapLatest$3 = new KeyguardInteractor$special$$inlined$flatMapLatest$3(this.this$0, (Continuation) obj3);
        keyguardInteractor$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        keyguardInteractor$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return keyguardInteractor$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, r10, r9) != r2) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r9.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r9.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L30
            if (r3 == r5) goto L20
            if (r3 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9c
        L1a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r6
        L20:
            java.lang.Object r3 = r9.L$4
            com.android.systemui.keyguard.shared.model.DozeTransitionModel r3 = (com.android.systemui.keyguard.shared.model.DozeTransitionModel) r3
            java.lang.Object r3 = r9.L$3
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r3 = r9.L$2
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6b
        L30:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r1
            com.android.systemui.keyguard.shared.model.DozeTransitionModel r10 = (com.android.systemui.keyguard.shared.model.DozeTransitionModel) r10
            com.android.systemui.keyguard.shared.model.DozeStateModel$Companion r3 = com.android.systemui.keyguard.shared.model.DozeStateModel.Companion
            com.android.systemui.keyguard.shared.model.DozeStateModel r7 = r10.getTo()
            boolean r3 = r3.isDozeOff(r7)
            r7 = 0
            if (r3 == 0) goto L78
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r3
            r9.L$2 = r0
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r9.L$3 = r3
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$4 = r10
            r9.I$0 = r7
            r9.label = r5
            r7 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r7, r9)
            if (r10 != r2) goto L6a
            goto L9b
        L6a:
            r3 = r0
        L6b:
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r10 = r9.this$0
            kotlinx.coroutines.flow.StateFlow r10 = r10.isDreaming()
            r7 = 50
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.debounce(r10, r7)
            goto L81
        L78:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.flowOf(r10)
            r3 = r0
        L81:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r0
            r9.L$2 = r6
            r9.L$3 = r6
            r9.L$4 = r6
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.emitAll(r3, r10, r9)
            if (r9 != r2) goto L9c
        L9b:
            return r2
        L9c:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$flatMapLatest$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
