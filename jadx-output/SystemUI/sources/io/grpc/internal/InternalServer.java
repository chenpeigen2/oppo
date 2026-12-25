package io.grpc.internal;

import io.grpc.InternalInstrumented;
import java.net.SocketAddress;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface InternalServer {
    SocketAddress getListenSocketAddress();

    List<? extends SocketAddress> getListenSocketAddresses();

    InternalInstrumented getListenSocketStats();

    List<InternalInstrumented> getListenSocketStatsList();

    void shutdown();

    void start(ServerListener serverListener);
}
