package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2 {
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ JobSupport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(Continuation continuation, JobSupport jobSupport) {
        super(2, continuation);
        this.this$0 = jobSupport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(continuation, this.this$0);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JobSupport$children$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
    
        if (r0.yield(r2, r11) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ad, code lost:
    
        if (r0.yield(r12, r11) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00af, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0082 -> B:27:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ad -> B:27:0x00b0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2e
            int r2 = r11.I$1
            int r4 = r11.I$0
            java.lang.Object r6 = r11.L$5
            kotlinx.coroutines.internal.LockFreeLinkedListNode r6 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r6
            java.lang.Object r6 = r11.L$4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r6 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r6
            java.lang.Object r7 = r11.L$3
            kotlinx.coroutines.internal.LockFreeLinkedListHead r7 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r7
            java.lang.Object r8 = r11.L$2
            kotlinx.coroutines.NodeList r8 = (kotlinx.coroutines.NodeList) r8
            java.lang.Object r9 = r11.L$1
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb0
        L2e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb5
        L3a:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.JobSupport r12 = r11.this$0
            java.lang.Object r12 = r12.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            boolean r2 = r12 instanceof kotlinx.coroutines.ChildHandleNode
            if (r2 == 0) goto L61
            r2 = r12
            kotlinx.coroutines.ChildHandleNode r2 = (kotlinx.coroutines.ChildHandleNode) r2
            kotlinx.coroutines.ChildJob r2 = r2.childJob
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r3
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$1 = r12
            r11.label = r4
            java.lang.Object r11 = r0.yield(r2, r11)
            if (r11 != r1) goto Lb5
            goto Laf
        L61:
            boolean r2 = r12 instanceof kotlinx.coroutines.Incomplete
            if (r2 == 0) goto Lb5
            r2 = r12
            kotlinx.coroutines.Incomplete r2 = (kotlinx.coroutines.Incomplete) r2
            kotlinx.coroutines.NodeList r2 = r2.getList()
            if (r2 == 0) goto Lb5
            java.lang.Object r4 = r2.getNext()
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r4
            r9 = r12
            r7 = r2
            r8 = r7
            r6 = r4
            r2 = r5
            r4 = r2
        L7a:
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r12 != 0) goto Lb5
            boolean r12 = r6 instanceof kotlinx.coroutines.ChildHandleNode
            if (r12 == 0) goto Lb0
            r12 = r6
            kotlinx.coroutines.ChildHandleNode r12 = (kotlinx.coroutines.ChildHandleNode) r12
            kotlinx.coroutines.ChildJob r12 = r12.childJob
            r11.L$0 = r0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r11.L$1 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r11.L$2 = r10
            r11.L$3 = r7
            r11.L$4 = r6
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r11.L$5 = r10
            r11.I$0 = r4
            r11.I$1 = r2
            r11.I$2 = r5
            r11.label = r3
            java.lang.Object r12 = r0.yield(r12, r11)
            if (r12 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r6 = r6.getNextNode()
            goto L7a
        Lb5:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
