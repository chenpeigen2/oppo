package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import io.grpc.BinaryLog;
import io.grpc.BindableService;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.HandlerRegistry;
import io.grpc.InternalChannelz;
import io.grpc.InternalGlobalInterceptors;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.ServerCallExecutorSupplier;
import io.grpc.ServerInterceptor;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import io.grpc.ServerStreamTracer$Factory;
import io.grpc.ServerTransportFilter;
import io.grpc.internal.CallTracer;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.InternalHandlerRegistry;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServerImplBuilder extends ServerBuilder {
    public static final CompressorRegistry DEFAULT_COMPRESSOR_REGISTRY;
    public static final DecompressorRegistry DEFAULT_DECOMPRESSOR_REGISTRY;
    public static final SharedResourcePool DEFAULT_EXECUTOR_POOL;
    public static final DefaultFallbackRegistry DEFAULT_FALLBACK_REGISTRY;
    public static final long DEFAULT_HANDSHAKE_TIMEOUT_MILLIS;
    public static final Logger log = Logger.getLogger(ServerImplBuilder.class.getName());
    public CallTracer.Factory callTracerFactory;
    public InternalChannelz channelz;
    public ClientTransportServersBuilder clientTransportServersBuilder;
    public CompressorRegistry compressorRegistry;
    public DecompressorRegistry decompressorRegistry;
    public ObjectPool executorPool;
    public HandlerRegistry fallbackRegistry;
    public long handshakeTimeoutMillis;
    public List interceptors;
    public boolean recordFinishedRpcs;
    public boolean recordRealTimeMetrics;
    public boolean recordStartedRpcs;
    public InternalHandlerRegistry.Builder registryBuilder;
    public boolean statsEnabled;
    public List streamTracerFactories;
    public Deadline.Ticker ticker;
    public boolean tracingEnabled;
    public List transportFilters;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ClientTransportServersBuilder {
        InternalServer buildClientTransportServers(List list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultFallbackRegistry extends HandlerRegistry {
        @Override // io.grpc.HandlerRegistry
        public List<ServerServiceDefinition> getServices() {
            return Collections.EMPTY_LIST;
        }

        @Override // io.grpc.HandlerRegistry
        public final ServerMethodDefinition lookupMethod(String str) {
            return null;
        }
    }

    static {
        GrpcUtil.AnonymousClass3 anonymousClass3 = GrpcUtil.SHARED_CHANNEL_EXECUTOR;
        SharedResourcePool sharedResourcePool = new SharedResourcePool();
        sharedResourcePool.resource = anonymousClass3;
        VarHandle.storeStoreFence();
        DEFAULT_EXECUTOR_POOL = sharedResourcePool;
        DEFAULT_FALLBACK_REGISTRY = new DefaultFallbackRegistry();
        DEFAULT_DECOMPRESSOR_REGISTRY = DecompressorRegistry.getDefaultInstance();
        DEFAULT_COMPRESSOR_REGISTRY = CompressorRegistry.getDefaultInstance();
        DEFAULT_HANDSHAKE_TIMEOUT_MILLIS = 120000L;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder addService(BindableService bindableService) {
        bindableService.getClass();
        ServerServiceDefinition serverServiceDefinitionBindService = bindableService.bindService();
        InternalHandlerRegistry.Builder builder = this.registryBuilder;
        serverServiceDefinitionBindService.getClass();
        builder.services.put(serverServiceDefinitionBindService.getServiceDescriptor().getName(), serverServiceDefinitionBindService);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder addStreamTracerFactory(ServerStreamTracer$Factory serverStreamTracer$Factory) {
        throw null;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder addTransportFilter(ServerTransportFilter serverTransportFilter) {
        throw null;
    }

    @Override // io.grpc.ServerBuilder
    public final Server build() {
        return new ServerImpl(this, this.clientTransportServersBuilder.buildClientTransportServers(getTracerFactories()), Context.ROOT);
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder callExecutor(ServerCallExecutorSupplier serverCallExecutorSupplier) {
        throw null;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder compressorRegistry(CompressorRegistry compressorRegistry) {
        if (compressorRegistry == null) {
            compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
        }
        this.compressorRegistry = compressorRegistry;
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder decompressorRegistry(DecompressorRegistry decompressorRegistry) {
        if (decompressorRegistry == null) {
            decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
        }
        this.decompressorRegistry = decompressorRegistry;
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder directExecutor() {
        Executor executorDirectExecutor = MoreExecutors.directExecutor();
        FixedObjectPool fixedObjectPool = new FixedObjectPool();
        fixedObjectPool.object = executorDirectExecutor;
        VarHandle.storeStoreFence();
        this.executorPool = fixedObjectPool;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.grpc.ServerBuilder
    public final ServerBuilder executor(Executor executor) {
        SharedResourcePool sharedResourcePool;
        if (executor != null) {
            FixedObjectPool fixedObjectPool = new FixedObjectPool();
            fixedObjectPool.object = executor;
            VarHandle.storeStoreFence();
            sharedResourcePool = fixedObjectPool;
        } else {
            sharedResourcePool = DEFAULT_EXECUTOR_POOL;
        }
        this.executorPool = sharedResourcePool;
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder fallbackHandlerRegistry(HandlerRegistry handlerRegistry) {
        if (handlerRegistry == null) {
            handlerRegistry = DEFAULT_FALLBACK_REGISTRY;
        }
        this.fallbackRegistry = handlerRegistry;
        return this;
    }

    public InternalChannelz getChannelz() {
        return this.channelz;
    }

    public ObjectPool getExecutorPool() {
        return this.executorPool;
    }

    public List<? extends ServerStreamTracer$Factory> getTracerFactories() throws ClassNotFoundException {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<ServerInterceptor> serverInterceptors = InternalGlobalInterceptors.getServerInterceptors();
        List<ServerStreamTracer$Factory> serverStreamTracerFactories = InternalGlobalInterceptors.getServerStreamTracerFactories();
        if (serverInterceptors != null) {
            arrayList.addAll(serverStreamTracerFactories);
            this.interceptors.addAll(serverInterceptors);
            z = true;
        } else {
            z = false;
        }
        if (!z && this.statsEnabled) {
            try {
                Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
                Class<?> cls2 = Boolean.TYPE;
                if (cls.getDeclaredMethod("getServerStreamTracerFactory", cls2, cls2, cls2).invoke(null, Boolean.valueOf(this.recordStartedRpcs), Boolean.valueOf(this.recordFinishedRpcs), Boolean.valueOf(this.recordRealTimeMetrics)) != null) {
                    throw new ClassCastException();
                }
            } catch (ClassNotFoundException e) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            } catch (IllegalAccessException e2) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            } catch (NoSuchMethodException e3) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            } catch (InvocationTargetException e4) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            }
        }
        if (!z && this.tracingEnabled) {
            try {
                Class[] clsArr = new Class[0];
                if (Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getServerStreamTracerFactory", null).invoke(null, null) != null) {
                    throw new ClassCastException();
                }
            } catch (ClassNotFoundException e5) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (IllegalAccessException e6) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            } catch (NoSuchMethodException e7) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
            } catch (InvocationTargetException e8) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e8);
            }
        }
        arrayList.addAll(this.streamTracerFactories);
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder handshakeTimeout(long j, TimeUnit timeUnit) {
        Preconditions.checkArgument("handshake timeout is %s, but must be positive", j, j > 0);
        timeUnit.getClass();
        this.handshakeTimeoutMillis = timeUnit.toMillis(j);
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder intercept(ServerInterceptor serverInterceptor) {
        throw null;
    }

    public void setDeadlineTicker(Deadline.Ticker ticker) {
        ticker.getClass();
        this.ticker = ticker;
    }

    public void setStatsEnabled(boolean z) {
        this.statsEnabled = z;
    }

    public void setStatsRecordFinishedRpcs(boolean z) {
        this.recordFinishedRpcs = z;
    }

    public void setStatsRecordRealTimeMetrics(boolean z) {
        this.recordRealTimeMetrics = z;
    }

    public void setStatsRecordStartedRpcs(boolean z) {
        this.recordStartedRpcs = z;
    }

    public void setTracingEnabled(boolean z) {
        this.tracingEnabled = z;
    }

    @Override // io.grpc.ServerBuilder
    public ServerImplBuilder setBinaryLog(BinaryLog binaryLog) {
        return this;
    }

    @Override // io.grpc.ServerBuilder
    public final ServerBuilder addService(ServerServiceDefinition serverServiceDefinition) {
        InternalHandlerRegistry.Builder builder = this.registryBuilder;
        serverServiceDefinition.getClass();
        builder.services.put(serverServiceDefinition.getServiceDescriptor().getName(), serverServiceDefinition);
        return this;
    }
}
