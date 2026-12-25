package io.grpc;

import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServerBuilder {
    public abstract ServerBuilder addService(BindableService bindableService);

    public abstract ServerBuilder addService(ServerServiceDefinition serverServiceDefinition);

    public final ServerBuilder addServices(List<ServerServiceDefinition> list) {
        list.getClass();
        Iterator<ServerServiceDefinition> it = list.iterator();
        while (it.hasNext()) {
            addService(it.next());
        }
        return this;
    }

    public abstract ServerBuilder addStreamTracerFactory(ServerStreamTracer$Factory serverStreamTracer$Factory);

    public abstract ServerBuilder addTransportFilter(ServerTransportFilter serverTransportFilter);

    public abstract Server build();

    public abstract ServerBuilder callExecutor(ServerCallExecutorSupplier serverCallExecutorSupplier);

    public abstract ServerBuilder compressorRegistry(CompressorRegistry compressorRegistry);

    public abstract ServerBuilder decompressorRegistry(DecompressorRegistry decompressorRegistry);

    public abstract ServerBuilder directExecutor();

    public abstract ServerBuilder executor(Executor executor);

    public abstract ServerBuilder fallbackHandlerRegistry(HandlerRegistry handlerRegistry);

    public abstract ServerBuilder handshakeTimeout(long j, TimeUnit timeUnit);

    public abstract ServerBuilder intercept(ServerInterceptor serverInterceptor);

    public ServerBuilder keepAliveTime(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder keepAliveTimeout(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder maxConnectionAge(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder maxConnectionAgeGrace(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder maxConnectionIdle(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder maxInboundMessageSize(int i) {
        Preconditions.checkArgument(i >= 0, "bytes must be >= 0");
        return this;
    }

    public ServerBuilder permitKeepAliveTime(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder permitKeepAliveWithoutCalls(boolean z) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder setBinaryLog(BinaryLog binaryLog) {
        throw new UnsupportedOperationException();
    }

    public ServerBuilder useTransportSecurity(InputStream inputStream, InputStream inputStream2) {
        throw new UnsupportedOperationException();
    }
}
