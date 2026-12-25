package com.oplus.ocs.icdf.grpcchannel.inner;

import io.grpc.ClientStreamTracer;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.DelayedStream$DelayedStreamListener;
import io.grpc.internal.NoopClientStream;
import io.grpc.internal.StatsTraceContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class e extends NoopClientStream {
    final /* synthetic */ StatsTraceContext a;
    final /* synthetic */ Status b;

    public e(d dVar, StatsTraceContext statsTraceContext, Status status) {
        this.a = statsTraceContext;
        this.b = status;
    }

    public void start(ClientStreamListener clientStreamListener) {
        for (ClientStreamTracer clientStreamTracer : this.a.tracers) {
            clientStreamTracer.outboundHeaders();
        }
        this.a.streamClosed(this.b);
        ((DelayedStream$DelayedStreamListener) clientStreamListener).closed(this.b, new Metadata(), ClientStreamListener.RpcProgress.PROCESSED);
    }
}
