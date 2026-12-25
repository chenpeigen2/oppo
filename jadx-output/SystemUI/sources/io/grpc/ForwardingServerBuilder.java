package io.grpc;

import com.google.common.base.MoreObjects;
import java.io.InputStream;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ForwardingServerBuilder extends ServerBuilder {
    public static ServerBuilder forPort(int i) {
        throw new UnsupportedOperationException("Subclass failed to hide static factory");
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder addService(ServerServiceDefinition serverServiceDefinition) {
        delegate().addService(serverServiceDefinition);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder addStreamTracerFactory(ServerStreamTracer$Factory serverStreamTracer$Factory) {
        delegate().addStreamTracerFactory(serverStreamTracer$Factory);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder addTransportFilter(ServerTransportFilter serverTransportFilter) {
        delegate().addTransportFilter(serverTransportFilter);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public Server build() {
        return delegate().build();
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder callExecutor(ServerCallExecutorSupplier serverCallExecutorSupplier) {
        delegate().callExecutor(serverCallExecutorSupplier);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder compressorRegistry(CompressorRegistry compressorRegistry) {
        delegate().compressorRegistry(compressorRegistry);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder decompressorRegistry(DecompressorRegistry decompressorRegistry) {
        delegate().decompressorRegistry(decompressorRegistry);
        return this;
    }

    public abstract ServerBuilder delegate();

    @Override // io.grpc.ServerBuilder
    public ServerBuilder directExecutor() {
        delegate().directExecutor();
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder executor(Executor executor) {
        delegate().executor(executor);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder fallbackHandlerRegistry(HandlerRegistry handlerRegistry) {
        delegate().fallbackHandlerRegistry(handlerRegistry);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder handshakeTimeout(long j, TimeUnit timeUnit) {
        delegate().handshakeTimeout(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder intercept(ServerInterceptor serverInterceptor) {
        delegate().intercept(serverInterceptor);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder keepAliveTime(long j, TimeUnit timeUnit) {
        delegate().keepAliveTime(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder keepAliveTimeout(long j, TimeUnit timeUnit) {
        delegate().keepAliveTimeout(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder maxConnectionAge(long j, TimeUnit timeUnit) {
        delegate().maxConnectionAge(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder maxConnectionAgeGrace(long j, TimeUnit timeUnit) {
        delegate().maxConnectionAgeGrace(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder maxConnectionIdle(long j, TimeUnit timeUnit) {
        delegate().maxConnectionIdle(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder maxInboundMessageSize(int i) {
        delegate().maxInboundMessageSize(i);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder permitKeepAliveTime(long j, TimeUnit timeUnit) {
        delegate().permitKeepAliveTime(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder permitKeepAliveWithoutCalls(boolean z) {
        delegate().permitKeepAliveWithoutCalls(z);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder setBinaryLog(BinaryLog binaryLog) {
        delegate().setBinaryLog(binaryLog);
        return this;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(delegate(), "delegate");
        return stringHelper.toString();
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder useTransportSecurity(InputStream inputStream, InputStream inputStream2) {
        delegate().useTransportSecurity(inputStream, inputStream2);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public ServerBuilder addService(BindableService bindableService) {
        delegate().addService(bindableService);
        return this;
    }
}
