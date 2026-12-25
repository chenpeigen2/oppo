package com.android.systemui.keyguard.data.quickaffordance;

import androidx.lifecycle.LiveData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MuteQuickAffordanceConfig$asFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LiveData $this_asFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MuteQuickAffordanceConfig$asFlow$1(LiveData liveData, Continuation continuation) {
        super(2, continuation);
        this.$this_asFlow = liveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MuteQuickAffordanceConfig$asFlow$1 muteQuickAffordanceConfig$asFlow$1 = new MuteQuickAffordanceConfig$asFlow$1(this.$this_asFlow, continuation);
        muteQuickAffordanceConfig$asFlow$1.L$0 = obj;
        return muteQuickAffordanceConfig$asFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MuteQuickAffordanceConfig$asFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r5) == r1) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.lifecycle.Observer] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r5 = r5.L$1
            androidx.lifecycle.Observer r5 = (androidx.lifecycle.Observer) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L71
        L1a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L21:
            java.lang.Object r2 = r5.L$1
            androidx.lifecycle.Observer r2 = (androidx.lifecycle.Observer) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L29:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$asFlow$1$observer$1 r2 = new com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$asFlow$1$observer$1
            r2.<init>()
            r2.$$this$conflatedCallbackFlow = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.lifecycle.LiveData r6 = r5.$this_asFlow
            r6.observeForever(r2)
            androidx.lifecycle.LiveData r6 = r5.$this_asFlow
            java.lang.Object r6 = r6.getValue()
            r5.L$0 = r0
            r5.L$1 = r2
            r5.label = r4
            java.lang.Object r6 = r0.send(r6, r5)
            if (r6 != r1) goto L4e
            goto L70
        L4e:
            androidx.lifecycle.LiveData r6 = r5.$this_asFlow
            com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$asFlow$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$asFlow$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r6
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r5.L$1 = r6
            r5.label = r3
            java.lang.Object r5 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r5)
            if (r5 != r1) goto L71
        L70:
            return r1
        L71:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
