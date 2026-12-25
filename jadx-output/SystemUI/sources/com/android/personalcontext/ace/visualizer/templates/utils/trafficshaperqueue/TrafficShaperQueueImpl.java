package com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrafficShaperQueueImpl implements TrafficShaperQueue {
    private final Job depletionJob;
    public final long interval;
    private final Channel queue = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    private final CoroutineScope scope;

    public TrafficShaperQueueImpl(CoroutineScope coroutineScope, long j) {
        this.scope = coroutineScope;
        this.interval = j;
        this.depletionJob = BuildersKt.launch$default(coroutineScope, null, null, new TrafficShaperQueueImpl$startDepletion$1(this, null), 3);
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue
    public void enqueue(Function0 function0, Function1 function1) {
        Channel channel = this.queue;
        TrafficShaperQueueImpl$$ExternalSyntheticLambda0 trafficShaperQueueImpl$$ExternalSyntheticLambda0 = new TrafficShaperQueueImpl$$ExternalSyntheticLambda0();
        trafficShaperQueueImpl$$ExternalSyntheticLambda0.f$0 = function0;
        trafficShaperQueueImpl$$ExternalSyntheticLambda0.f$1 = function1;
        VarHandle.storeStoreFence();
        channel.mo11133trySendJP2dKIU(trafficShaperQueueImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue
    public void enqueue(Function0 function0) {
        this.queue.mo11133trySendJP2dKIU(function0);
    }
}
