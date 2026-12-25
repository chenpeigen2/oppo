package io.grpc;

import io.grpc.Context;
import io.grpc.internal.ServerImpl;
import java.lang.invoke.VarHandle;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class Server {
    public static final Context.Key SERVER_CONTEXT_KEY;

    static {
        Context.Key key = new Context.Key();
        Logger logger = Context.log;
        VarHandle.storeStoreFence();
        SERVER_CONTEXT_KEY = key;
    }

    public List<ServerServiceDefinition> getImmutableServices() {
        return Collections.EMPTY_LIST;
    }

    public List<? extends SocketAddress> getListenSockets() {
        throw new UnsupportedOperationException();
    }

    public List<ServerServiceDefinition> getMutableServices() {
        return Collections.EMPTY_LIST;
    }

    public int getPort() {
        return -1;
    }

    public List<ServerServiceDefinition> getServices() {
        return Collections.EMPTY_LIST;
    }

    public abstract ServerImpl shutdownNow();

    public abstract ServerImpl start();
}
