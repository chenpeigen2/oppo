package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Network;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MutableEvents$emit$2$newEmit$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<Job> $jobOrNull;
    final /* synthetic */ Network $network;
    final /* synthetic */ Object $value;
    int label;
    final /* synthetic */ MutableEvents this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableEvents$emit$2$newEmit$1(Ref$ObjectRef ref$ObjectRef, Network network, MutableEvents mutableEvents, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$jobOrNull = ref$ObjectRef;
        this.$network = network;
        this.this$0 = mutableEvents;
        this.$value = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MutableEvents$emit$2$newEmit$1(this.$jobOrNull, this.$network, this.this$0, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutableEvents$emit$2$newEmit$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if (r6.await(r5) == r0) goto L17;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L13:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r2
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L31
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.Job> r6 = r5.$jobOrNull
            T r6 = r6.element
            kotlinx.coroutines.Job r6 = (kotlinx.coroutines.Job) r6
            if (r6 == 0) goto L31
            r5.label = r4
            java.lang.Object r6 = r6.join(r5)
            if (r6 != r0) goto L31
            goto L55
        L31:
            kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.Job> r6 = r5.$jobOrNull
            r6.element = r2
            com.android.systemui.kairos.internal.Network r6 = r5.$network
            com.android.systemui.kairos.MutableEvents r1 = r5.this$0
            java.lang.Object r2 = r5.$value
            com.android.systemui.kairos.MutableEvents$emit$2$newEmit$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.kairos.MutableEvents$emit$2$newEmit$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r1
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.String r1 = "MutableEvents.emit"
            kotlinx.coroutines.Deferred r6 = r6.transaction(r1, r4)
            r5.label = r3
            java.lang.Object r5 = r6.await(r5)
            if (r5 != r0) goto L56
        L55:
            return r0
        L56:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.MutableEvents$emit$2$newEmit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
