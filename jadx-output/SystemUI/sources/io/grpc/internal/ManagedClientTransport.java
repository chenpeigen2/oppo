package io.grpc.internal;

import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.InternalLogId;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ManagedClientTransport extends ClientTransport {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
    }

    @Override // io.grpc.internal.ClientTransport, io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    /* synthetic */ InternalLogId getLogId();

    @Override // io.grpc.internal.ClientTransport, io.grpc.InternalInstrumented
    /* synthetic */ ListenableFuture getStats();
}
