package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FlowKt__DelayKt$timeoutInternal$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Flow $this_timeoutInternal;
    final /* synthetic */ long $timeout;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1(long j, Flow flow, Continuation continuation) {
        super(3, continuation);
        this.$timeout = j;
        this.$this_timeoutInternal = flow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt__DelayKt$timeoutInternal$1 flowKt__DelayKt$timeoutInternal$1 = new FlowKt__DelayKt$timeoutInternal$1(this.$timeout, this.$this_timeoutInternal, (Continuation) obj3);
        flowKt__DelayKt$timeoutInternal$1.L$0 = (CoroutineScope) obj;
        flowKt__DelayKt$timeoutInternal$1.L$1 = (FlowCollector) obj2;
        return flowKt__DelayKt$timeoutInternal$1.invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0086 -> B:14:0x0089). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = r12.L$1
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r12.label
            r4 = 1
            r5 = 0
            r6 = 0
            if (r3 == 0) goto L2b
            if (r3 != r4) goto L25
            int r3 = r12.I$0
            long r7 = r12.J$0
            java.lang.Object r9 = r12.L$3
            kotlinx.coroutines.selects.SelectImplementation r9 = (kotlinx.coroutines.selects.SelectImplementation) r9
            java.lang.Object r9 = r12.L$2
            kotlinx.coroutines.channels.ReceiveChannel r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9
            kotlin.ResultKt.throwOnFailure(r13)
            goto L89
        L25:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r5
        L2b:
            kotlin.ResultKt.throwOnFailure(r13)
            long r7 = r12.$timeout
            kotlin.time.Duration$Companion r13 = kotlin.time.Duration.Companion
            long r9 = r13.m11111getZEROUwyO8pc()
            int r13 = kotlin.time.Duration.m11080compareToLRDsOJo(r7, r9)
            if (r13 <= 0) goto L94
            kotlinx.coroutines.flow.Flow r13 = r12.$this_timeoutInternal
            r3 = 2
            kotlinx.coroutines.flow.Flow r13 = kotlinx.coroutines.flow.FlowKt.buffer$default(r6, r3, r13)
            kotlinx.coroutines.channels.ReceiveChannel r13 = kotlinx.coroutines.flow.FlowKt.produceIn(r13, r0)
            long r7 = r12.$timeout
            r9 = r13
            r3 = r6
        L4b:
            kotlinx.coroutines.selects.SelectImplementation r13 = new kotlinx.coroutines.selects.SelectImplementation
            kotlin.coroutines.CoroutineContext r10 = r12.getContext()
            r13.<init>(r10)
            kotlinx.coroutines.selects.SelectClause1 r10 = r9.getOnReceiveCatching()
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1 r11 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1
            r11.<init>(r1, r5)
            r13.invoke(r10, r11)
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2 r10 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2
            r10.<init>(r7, r5)
            kotlinx.coroutines.selects.OnTimeoutKt.m11165onTimeout8Mi8wO0(r13, r7, r10)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r12.L$0 = r10
            r12.L$1 = r1
            r12.L$2 = r9
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r12.L$3 = r10
            r12.J$0 = r7
            r12.I$0 = r3
            r12.I$1 = r6
            r12.I$2 = r6
            r12.label = r4
            java.lang.Object r13 = r13.doSelect(r12)
            if (r13 != r2) goto L89
            return r2
        L89:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L4b
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L94:
            kotlinx.coroutines.TimeoutCancellationException r12 = new kotlinx.coroutines.TimeoutCancellationException
            java.lang.String r13 = "Timed out immediately"
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
