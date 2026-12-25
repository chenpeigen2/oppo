package com.oplus.systemui.plugins.qs.customize.data.repo;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ StateFlow $realTileConfigs$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SepTileConfigRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1(Continuation continuation, SepTileConfigRepository sepTileConfigRepository, StateFlow stateFlow) {
        super(3, continuation);
        this.this$0 = sepTileConfigRepository;
        this.$realTileConfigs$inlined = stateFlow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1 sepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1 = new SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$realTileConfigs$inlined);
        sepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        sepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1.L$1 = obj2;
        return sepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00dc, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, r10, r9) == r2) goto L29;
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
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L44
            if (r3 == r6) goto L34
            if (r3 == r5) goto L23
            if (r3 != r4) goto L1d
            kotlin.ResultKt.throwOnFailure(r10)
            goto Ldf
        L1d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r7
        L23:
            java.lang.Object r3 = r9.L$4
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r9.L$3
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r3 = r9.L$2
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbe
        L34:
            java.lang.Object r3 = r9.L$4
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r9.L$3
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r3 = r9.L$2
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L83
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r1
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r3 = r10.getFirst()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r8 = 0
            if (r3 == 0) goto L86
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository r3 = r9.this$0
            com.oplus.systemui.plugins.qs.customize.data.repo.SepSuperPowerTileConfigRepository r3 = com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository.access$getSuperPowerTileConfigRepository$p(r3)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r5
            r9.L$2 = r0
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r9.L$3 = r5
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$4 = r10
            r9.I$0 = r8
            r9.label = r6
            java.lang.Object r10 = r3.superPowerSaveTileConfigs(r9)
            if (r10 != r2) goto L82
            goto Lde
        L82:
            r3 = r0
        L83:
            kotlinx.coroutines.flow.StateFlow r10 = (kotlinx.coroutines.flow.StateFlow) r10
            goto Lc4
        L86:
            java.lang.Object r3 = r10.getSecond()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lc1
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository r3 = r9.this$0
            com.oplus.systemui.plugins.qs.customize.data.repo.SepWellBeingTileConfigRepository r3 = com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository.access$getWellBeingTileConfigRepository$p(r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r6
            r9.L$2 = r0
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r9.L$3 = r6
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$4 = r10
            r9.I$0 = r8
            r9.label = r5
            java.lang.Object r10 = r3.tileConfigs(r9)
            if (r10 != r2) goto Lbd
            goto Lde
        Lbd:
            r3 = r0
        Lbe:
            kotlinx.coroutines.flow.StateFlow r10 = (kotlinx.coroutines.flow.StateFlow) r10
            goto Lc4
        Lc1:
            kotlinx.coroutines.flow.StateFlow r10 = r9.$realTileConfigs$inlined
            r3 = r0
        Lc4:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r0
            r9.L$2 = r7
            r9.L$3 = r7
            r9.L$4 = r7
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.emitAll(r3, r10, r9)
            if (r9 != r2) goto Ldf
        Lde:
            return r2
        Ldf:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository$tileConfig$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
