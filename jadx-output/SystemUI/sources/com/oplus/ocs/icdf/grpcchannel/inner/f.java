package com.oplus.ocs.icdf.grpcchannel.inner;

import com.oplus.ocs.icdf.model.PeerAgent;
import io.grpc.ChannelCredentials;
import io.grpc.ChannelLogger;
import io.grpc.ForwardingChannelBuilder2;
import io.grpc.InternalChannelz;
import io.grpc.ManagedChannelBuilder;
import io.grpc.NameResolverRegistry;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.ManagedChannelImplBuilder;
import io.grpc.internal.SharedResourceHolder;
import io.grpc.internal.SharedResourcePool;
import java.lang.invoke.VarHandle;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class f extends ForwardingChannelBuilder2 {
    private ManagedChannelImplBuilder a;
    private final PeerAgent b;
    private com.oplus.ocs.icdf.grpcchannel.inner.b c;
    private Map<String, p> d = new ConcurrentHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class b implements ManagedChannelImplBuilder.ClientTransportFactoryBuilder {
        private b() {
        }

        @Override // io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder
        public ClientTransportFactory buildClientTransportFactory() {
            return f.this.a();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class c implements ClientTransportFactory {
        private final PeerAgent a;
        private final com.oplus.ocs.icdf.grpcchannel.inner.b b;
        private final ScheduledExecutorService c;
        private final boolean d;
        private boolean e;
        private Map<String, p> f;

        private c(PeerAgent peerAgent, com.oplus.ocs.icdf.grpcchannel.inner.b bVar, Map<String, p> map, ScheduledExecutorService scheduledExecutorService, int i) {
            this.f = new ConcurrentHashMap();
            this.a = peerAgent;
            this.b = bVar;
            boolean z = scheduledExecutorService == null;
            this.d = z;
            this.c = z ? (ScheduledExecutorService) SharedResourceHolder.get(GrpcUtil.TIMER_SERVICE) : scheduledExecutorService;
            this.f.putAll(map);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            this.e = true;
            if (this.d) {
                SharedResourceHolder.release(GrpcUtil.TIMER_SERVICE, this.c);
            }
        }

        @Override // io.grpc.internal.ClientTransportFactory
        public ScheduledExecutorService getScheduledExecutorService() {
            return this.c;
        }

        @Override // io.grpc.internal.ClientTransportFactory
        public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
            return null;
        }

        public ConnectionClientTransport newClientTransport(SocketAddress socketAddress, ClientTransportFactory.ClientTransportOptions clientTransportOptions, ChannelLogger channelLogger) {
            if (!this.e) {
                return new d(this.a, this.b, this.f, this.c, clientTransportOptions);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("The transport factory is closed.");
            return null;
        }

        public ClientTransportFactory.SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCredentials) {
            return null;
        }
    }

    private f(PeerAgent peerAgent) {
        n nVar = new n(peerAgent);
        b bVar = new b();
        ManagedChannelImplBuilder managedChannelImplBuilder = new ManagedChannelImplBuilder();
        SharedResourcePool sharedResourcePool = ManagedChannelImplBuilder.DEFAULT_EXECUTOR_POOL;
        managedChannelImplBuilder.executorPool = sharedResourcePool;
        managedChannelImplBuilder.offloadExecutorPool = sharedResourcePool;
        managedChannelImplBuilder.interceptors = new ArrayList();
        managedChannelImplBuilder.nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
        managedChannelImplBuilder.defaultLbPolicy = "pick_first";
        managedChannelImplBuilder.decompressorRegistry = ManagedChannelImplBuilder.DEFAULT_DECOMPRESSOR_REGISTRY;
        managedChannelImplBuilder.compressorRegistry = ManagedChannelImplBuilder.DEFAULT_COMPRESSOR_REGISTRY;
        managedChannelImplBuilder.idleTimeoutMillis = ManagedChannelImplBuilder.IDLE_MODE_DEFAULT_TIMEOUT_MILLIS;
        managedChannelImplBuilder.maxRetryAttempts = 5;
        managedChannelImplBuilder.maxHedgedAttempts = 5;
        managedChannelImplBuilder.retryEnabled = true;
        managedChannelImplBuilder.channelz = InternalChannelz.INSTANCE;
        managedChannelImplBuilder.lookUpServiceConfig = true;
        managedChannelImplBuilder.statsEnabled = true;
        managedChannelImplBuilder.recordStartedRpcs = true;
        managedChannelImplBuilder.recordFinishedRpcs = true;
        managedChannelImplBuilder.recordRealTimeMetrics = false;
        managedChannelImplBuilder.recordRetryMetrics = true;
        managedChannelImplBuilder.tracingEnabled = true;
        try {
            managedChannelImplBuilder.target = new URI("directaddress", "", "/" + nVar, null).toString();
            managedChannelImplBuilder.clientTransportFactoryBuilder = bVar;
            managedChannelImplBuilder.directServerAddress = nVar;
            NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
            ManagedChannelImplBuilder.DirectAddressNameResolverProvider directAddressNameResolverProvider = new ManagedChannelImplBuilder.DirectAddressNameResolverProvider();
            directAddressNameResolverProvider.address = nVar;
            directAddressNameResolverProvider.producedSocketAddressTypes = Collections.singleton(n.class);
            VarHandle.storeStoreFence();
            nameResolverRegistry.register(directAddressNameResolverProvider);
            managedChannelImplBuilder.nameResolverRegistry = nameResolverRegistry;
            managedChannelImplBuilder.channelBuilderDefaultPortProvider = new ManagedChannelImplBuilder.ManagedChannelDefaultPortProvider();
            VarHandle.storeStoreFence();
            this.a = managedChannelImplBuilder;
            peerAgent.getClass();
            this.b = peerAgent;
        } catch (URISyntaxException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
            throw null;
        }
    }

    public ClientTransportFactory a() {
        return new c(this.b, this.c, this.d, Integer.MAX_VALUE);
    }

    @Override // io.grpc.ForwardingChannelBuilder2
    public ManagedChannelBuilder delegate() {
        return this.a;
    }

    public ManagedChannelBuilder keepAliveTime(long j, TimeUnit timeUnit) {
        return this;
    }

    public ManagedChannelBuilder keepAliveTimeout(long j, TimeUnit timeUnit) {
        return this;
    }

    public ManagedChannelBuilder keepAliveWithoutCalls(boolean z) {
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelBuilder maxInboundMessageSize(int i) {
        delegate().maxInboundMessageSize(i);
        return this;
    }

    public ManagedChannelBuilder maxInboundMetadataSize(int i) {
        throw new UnsupportedOperationException("maxInboundMetadataSize() is not allowed for client");
    }

    public ManagedChannelBuilder usePlaintext() {
        return this;
    }

    public ManagedChannelBuilder useTransportSecurity() {
        return this;
    }

    public f a(com.oplus.ocs.icdf.grpcchannel.inner.b bVar) {
        this.c = bVar;
        return this;
    }

    public f a(Map<String, p> map) {
        this.d.putAll(map);
        return this;
    }

    public static f a(PeerAgent peerAgent) {
        return new f(peerAgent);
    }

    public final f a(int i) {
        delegate().maxInboundMessageSize(i);
        return this;
    }
}
