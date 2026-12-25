package io.grpc.internal;

import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.Status;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ServerTransport extends InternalInstrumented {
    @Override // io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    /* synthetic */ InternalLogId getLogId();

    ScheduledExecutorService getScheduledExecutorService();

    @Override // io.grpc.InternalInstrumented
    /* synthetic */ ListenableFuture getStats();

    void shutdown();

    void shutdownNow(Status status);
}
