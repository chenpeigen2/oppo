package io.grpc.internal;

import io.grpc.ClientStreamTracer;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StatsTraceContext {
    public static final StatsTraceContext NOOP = new StatsTraceContext(new ClientStreamTracer[0]);
    public final AtomicBoolean closed = new AtomicBoolean(false);
    public final ClientStreamTracer[] tracers;

    public StatsTraceContext(ClientStreamTracer[] clientStreamTracerArr) {
        this.tracers = clientStreamTracerArr;
    }

    public List<ClientStreamTracer> getTracersForTest() {
        return new ArrayList(Arrays.asList(this.tracers));
    }

    public final void streamClosed(Status status) {
        if (this.closed.compareAndSet(false, true)) {
            for (ClientStreamTracer clientStreamTracer : this.tracers) {
                clientStreamTracer.getClass();
            }
        }
    }
}
