package com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TrafficShaperQueueImpl$startDepletion$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TrafficShaperQueueImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrafficShaperQueueImpl$startDepletion$1(TrafficShaperQueueImpl trafficShaperQueueImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = trafficShaperQueueImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TrafficShaperQueueImpl$startDepletion$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrafficShaperQueueImpl$startDepletion$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        if (kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r5, r7) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049 A[Catch: CancellationException -> 0x001c, PHI: r1 r8
  0x0049: PHI (r1v1 kotlinx.coroutines.channels.ChannelIterator) = (r1v4 kotlinx.coroutines.channels.ChannelIterator), (r1v7 kotlinx.coroutines.channels.ChannelIterator) binds: [B:19:0x0046, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x0049: PHI (r8v5 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:19:0x0046, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {CancellationException -> 0x001c, blocks: (B:7:0x0017, B:18:0x0039, B:21:0x0049, B:23:0x0051, B:14:0x0028, B:17:0x002f), top: B:30:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[Catch: CancellationException -> 0x001c, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x001c, blocks: (B:7:0x0017, B:18:0x0039, B:21:0x0049, B:23:0x0051, B:14:0x0028, B:17:0x002f), top: B:30:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006e -> B:8:0x001a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 == r4) goto L24
            if (r1 != r2) goto L1e
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L1c
        L1a:
            r8 = r1
            goto L39
        L1c:
            r8 = move-exception
            goto L74
        L1e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L24:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L1c
            goto L49
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl r8 = r7.this$0     // Catch: java.util.concurrent.CancellationException -> L1c
            kotlinx.coroutines.channels.Channel r8 = com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl.access$getQueue$p(r8)     // Catch: java.util.concurrent.CancellationException -> L1c
            kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()     // Catch: java.util.concurrent.CancellationException -> L1c
        L39:
            r7.L$0 = r8     // Catch: java.util.concurrent.CancellationException -> L1c
            r7.L$1 = r3     // Catch: java.util.concurrent.CancellationException -> L1c
            r7.label = r4     // Catch: java.util.concurrent.CancellationException -> L1c
            r1 = r8
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1     // Catch: java.util.concurrent.CancellationException -> L1c
            java.lang.Object r8 = r1.hasNext(r7)     // Catch: java.util.concurrent.CancellationException -> L1c
            if (r8 != r0) goto L49
            goto L70
        L49:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.util.concurrent.CancellationException -> L1c
            boolean r8 = r8.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L1c
            if (r8 == 0) goto L71
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1     // Catch: java.util.concurrent.CancellationException -> L1c
            java.lang.Object r8 = r1.next()     // Catch: java.util.concurrent.CancellationException -> L1c
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8     // Catch: java.util.concurrent.CancellationException -> L1c
            r8.invoke()     // Catch: java.util.concurrent.CancellationException -> L1c
            com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl r5 = r7.this$0     // Catch: java.util.concurrent.CancellationException -> L1c
            long r5 = r5.interval     // Catch: java.util.concurrent.CancellationException -> L1c
            r7.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L1c
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.util.concurrent.CancellationException -> L1c
            r7.L$1 = r8     // Catch: java.util.concurrent.CancellationException -> L1c
            r7.label = r2     // Catch: java.util.concurrent.CancellationException -> L1c
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r5, r7)     // Catch: java.util.concurrent.CancellationException -> L1c
            if (r8 != r0) goto L1a
        L70:
            return r0
        L71:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L74:
            com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl r7 = r7.this$0
            kotlinx.coroutines.channels.Channel r7 = com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl.access$getQueue$p(r7)
            r7.close(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueueImpl$startDepletion$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
