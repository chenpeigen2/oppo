package com.oplus.ocs.icdf.grpcchannel.inner;

import io.grpc.Deadline;
import io.grpc.ForwardingServerBuilder;
import io.grpc.InternalChannelz;
import io.grpc.ServerBuilder;
import io.grpc.ServerStreamTracer$Factory;
import io.grpc.internal.CallTracer;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.InternalHandlerRegistry;
import io.grpc.internal.InternalServer;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerImplBuilder;
import io.grpc.internal.SharedResourcePool;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class l extends ForwardingServerBuilder {
    private ServerImplBuilder a;
    final String b;
    k c;
    ObjectPool d;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class b implements ServerImplBuilder.ClientTransportServersBuilder {
        private b() {
        }

        @Override // io.grpc.internal.ServerImplBuilder.ClientTransportServersBuilder
        public InternalServer buildClientTransportServers(List<? extends ServerStreamTracer$Factory> list) {
            l lVar = l.this;
            lVar.getClass();
            return new j(lVar, list);
        }
    }

    private l(String str) {
        GrpcUtil.AnonymousClass3 anonymousClass3 = GrpcUtil.TIMER_SERVICE;
        SharedResourcePool sharedResourcePool = new SharedResourcePool();
        sharedResourcePool.resource = anonymousClass3;
        VarHandle.storeStoreFence();
        this.d = sharedResourcePool;
        str.getClass();
        this.b = str;
        b bVar = new b();
        ServerImplBuilder serverImplBuilder = new ServerImplBuilder();
        InternalHandlerRegistry.Builder builder = new InternalHandlerRegistry.Builder();
        builder.services = new LinkedHashMap();
        VarHandle.storeStoreFence();
        serverImplBuilder.registryBuilder = builder;
        serverImplBuilder.transportFilters = new ArrayList();
        serverImplBuilder.interceptors = new ArrayList();
        serverImplBuilder.streamTracerFactories = new ArrayList();
        serverImplBuilder.fallbackRegistry = ServerImplBuilder.DEFAULT_FALLBACK_REGISTRY;
        serverImplBuilder.executorPool = ServerImplBuilder.DEFAULT_EXECUTOR_POOL;
        serverImplBuilder.decompressorRegistry = ServerImplBuilder.DEFAULT_DECOMPRESSOR_REGISTRY;
        serverImplBuilder.compressorRegistry = ServerImplBuilder.DEFAULT_COMPRESSOR_REGISTRY;
        serverImplBuilder.handshakeTimeoutMillis = ServerImplBuilder.DEFAULT_HANDSHAKE_TIMEOUT_MILLIS;
        serverImplBuilder.ticker = Deadline.getSystemTicker();
        serverImplBuilder.statsEnabled = true;
        serverImplBuilder.recordStartedRpcs = true;
        serverImplBuilder.recordFinishedRpcs = true;
        serverImplBuilder.recordRealTimeMetrics = false;
        serverImplBuilder.tracingEnabled = true;
        serverImplBuilder.channelz = InternalChannelz.INSTANCE;
        serverImplBuilder.callTracerFactory = CallTracer.getDefaultFactory();
        serverImplBuilder.clientTransportServersBuilder = bVar;
        VarHandle.storeStoreFence();
        this.a = serverImplBuilder;
        handshakeTimeout(Long.MAX_VALUE, TimeUnit.SECONDS);
    }

    public static l a(String str) {
        return new l(str);
    }

    @Override // io.grpc.ForwardingServerBuilder
    public ServerBuilder delegate() {
        return this.a;
    }

    public ServerBuilder maxInboundMetadataSize(int i) {
        throw new UnsupportedOperationException("maxInboundMetadataSize() is not allowed for server");
    }

    public ServerBuilder useTransportSecurity(File file, File file2) {
        throw new UnsupportedOperationException("TLS not supported in InProcessServer");
    }

    public l a(k kVar) {
        this.c = kVar;
        return this;
    }
}
