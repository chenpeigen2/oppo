package com.android.systemui.qs.pipeline.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ CurrentTilesInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1(CurrentTilesInteractorImpl currentTilesInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = currentTilesInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1 currentTilesInteractorImpl$special$$inlined$flatMapLatest$1 = new CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        currentTilesInteractorImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        currentTilesInteractorImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return currentTilesInteractorImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x008d, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r5, r10, r9) == r2) goto L16;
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
            if (r3 == 0) goto L2e
            if (r3 == r5) goto L20
            if (r3 != r4) goto L19
            kotlin.ResultKt.throwOnFailure(r10)
            goto L90
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L20:
            int r3 = r9.I$0
            java.lang.Object r5 = r9.L$3
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r5 = r9.L$2
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.throwOnFailure(r10)
            goto L61
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r1
            java.lang.Number r10 = (java.lang.Number) r10
            int r3 = r10.intValue()
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r10 = r9.this$0
            com.android.systemui.qs.pipeline.data.repository.TileSpecRepository r10 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.access$getTileSpecRepository$p(r10)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r6
            r9.L$2 = r0
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r9.L$3 = r6
            r9.I$0 = r3
            r6 = 0
            r9.I$1 = r6
            r9.label = r5
            java.lang.Object r10 = r10.tilesSpecs(r3, r9)
            if (r10 != r2) goto L60
            goto L8f
        L60:
            r5 = r0
        L61:
            kotlinx.coroutines.flow.Flow r10 = (kotlinx.coroutines.flow.Flow) r10
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r6 = r9.this$0
            com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository r6 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.access$getInstalledTilesComponentRepository$p(r6)
            kotlinx.coroutines.flow.Flow r6 = r6.getInstalledTilesComponents(r3)
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$userAndTiles$1$1 r7 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$userAndTiles$1$1
            r8 = 0
            r7.<init>(r3, r8)
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.flowCombine(r10, r6, r7)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r0
            r9.L$2 = r8
            r9.L$3 = r8
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.emitAll(r5, r10, r9)
            if (r9 != r2) goto L90
        L8f:
            return r2
        L90:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
