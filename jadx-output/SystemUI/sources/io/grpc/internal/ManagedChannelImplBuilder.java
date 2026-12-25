package io.grpc.internal;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import com.oplus.ocs.icdf.grpcchannel.inner.n;
import io.grpc.Attributes;
import io.grpc.BinaryLog;
import io.grpc.ChannelLogger;
import io.grpc.ClientInterceptor;
import io.grpc.CompressorRegistry;
import io.grpc.ConnectivityState;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.EquivalentAddressGroup;
import io.grpc.InternalChannelz;
import io.grpc.InternalGlobalInterceptors;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancerRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.NameResolver;
import io.grpc.NameResolverProvider;
import io.grpc.NameResolverRegistry;
import io.grpc.ProxyDetector;
import io.grpc.SynchronizationContext;
import io.grpc.internal.ChannelTracer;
import io.grpc.internal.ChannelTracer.AnonymousClass1;
import io.grpc.internal.DelayedClientTransport;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.ManagedChannelImpl.IdleModeStateAggregator;
import io.grpc.internal.ManagedChannelOrphanWrapper;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ManagedChannelImplBuilder extends ManagedChannelBuilder {
    public static final CompressorRegistry DEFAULT_COMPRESSOR_REGISTRY;
    public static final DecompressorRegistry DEFAULT_DECOMPRESSOR_REGISTRY;
    public static final SharedResourcePool DEFAULT_EXECUTOR_POOL;
    public static final Method GET_CLIENT_INTERCEPTOR_METHOD;
    public String authorityOverride;
    public ManagedChannelDefaultPortProvider channelBuilderDefaultPortProvider;
    public InternalChannelz channelz;
    public ClientTransportFactoryBuilder clientTransportFactoryBuilder;
    public CompressorRegistry compressorRegistry;
    public DecompressorRegistry decompressorRegistry;
    public String defaultLbPolicy;
    public Map defaultServiceConfig;
    public n directServerAddress;
    public ObjectPool executorPool;
    public long idleTimeoutMillis;
    public List interceptors;
    public boolean lookUpServiceConfig;
    public int maxHedgedAttempts;
    public int maxRetryAttempts;
    public int maxTraceEvents;
    public NameResolverRegistry nameResolverRegistry;
    public ObjectPool offloadExecutorPool;
    public ProxyDetector proxyDetector;
    public boolean recordFinishedRpcs;
    public boolean recordRealTimeMetrics;
    public boolean recordRetryMetrics;
    public boolean recordStartedRpcs;
    public boolean retryEnabled;
    public boolean statsEnabled;
    public String target;
    public boolean tracingEnabled;
    public static final Logger log = Logger.getLogger(ManagedChannelImplBuilder.class.getName());
    public static final long IDLE_MODE_DEFAULT_TIMEOUT_MILLIS = 1800000;
    public static final long IDLE_MODE_MIN_TIMEOUT_MILLIS = 1000;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ChannelBuilderDefaultPortProvider {
        int getDefaultPort();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ClientTransportFactoryBuilder {
        ClientTransportFactory buildClientTransportFactory();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DirectAddressNameResolverProvider extends NameResolverProvider {
        public n address;
        public Collection producedSocketAddressTypes;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ManagedChannelImplBuilder$DirectAddressNameResolverProvider$1, reason: invalid class name */
        public final class AnonymousClass1 extends NameResolver {
            public /* synthetic */ DirectAddressNameResolverProvider this$0;

            @Override // io.grpc.NameResolver
            public String getServiceAuthority() {
                return "localhost";
            }

            @Override // io.grpc.NameResolver
            public final void shutdown() {
            }

            @Override // io.grpc.NameResolver
            public final void start(NameResolver.Listener2 listener2) {
                NameResolver.ResolutionResult.Builder builder = new NameResolver.ResolutionResult.Builder();
                builder.addresses = Collections.EMPTY_LIST;
                Attributes attributes = Attributes.EMPTY;
                builder.attributes = attributes;
                listener2.onResult(builder.setAddresses(Collections.singletonList(new EquivalentAddressGroup(this.this$0.address))).setAttributes(attributes).build());
            }
        }

        @Override // io.grpc.NameResolver.Factory
        public String getDefaultScheme() {
            return "directaddress";
        }

        @Override // io.grpc.NameResolverProvider
        public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
            return this.producedSocketAddressTypes;
        }

        @Override // io.grpc.NameResolver.Factory
        public final NameResolver newNameResolver(URI uri, NameResolver.Args args) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            return anonymousClass1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ManagedChannelDefaultPortProvider implements ChannelBuilderDefaultPortProvider {
        @Override // io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider
        public int getDefaultPort() {
            return 443;
        }
    }

    static {
        Method declaredMethod;
        GrpcUtil.AnonymousClass3 anonymousClass3 = GrpcUtil.SHARED_CHANNEL_EXECUTOR;
        SharedResourcePool sharedResourcePool = new SharedResourcePool();
        sharedResourcePool.resource = anonymousClass3;
        VarHandle.storeStoreFence();
        DEFAULT_EXECUTOR_POOL = sharedResourcePool;
        DEFAULT_DECOMPRESSOR_REGISTRY = DecompressorRegistry.getDefaultInstance();
        DEFAULT_COMPRESSOR_REGISTRY = CompressorRegistry.getDefaultInstance();
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class<?> cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e) {
            log.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            declaredMethod = null;
            GET_CLIENT_INTERCEPTOR_METHOD = declaredMethod;
        } catch (NoSuchMethodException e2) {
            log.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
            GET_CLIENT_INTERCEPTOR_METHOD = declaredMethod;
        }
        GET_CLIENT_INTERCEPTOR_METHOD = declaredMethod;
    }

    public static List checkListEntryTypes(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            if (obj == null) {
                arrayList.add(null);
            } else if (obj instanceof Map) {
                arrayList.add(checkMapEntryTypes((Map) obj));
            } else if (obj instanceof List) {
                arrayList.add(checkListEntryTypes((List) obj));
            } else if (obj instanceof String) {
                arrayList.add(obj);
            } else if (obj instanceof Double) {
                arrayList.add(obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    StringBuilder sb = new StringBuilder("The entry '");
                    sb.append(obj);
                    Internal$$ExternalSyntheticBUOutline0.m(sb, "' is of type '", obj.getClass(), "', which is not supported");
                    return null;
                }
                arrayList.add(obj);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static Map checkMapEntryTypes(Map map) {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Preconditions.checkArgument(entry, entry.getKey() instanceof String, "The key of the entry '%s' is not of String type");
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                linkedHashMap.put(str, null);
            } else if (value instanceof Map) {
                linkedHashMap.put(str, checkMapEntryTypes((Map) value));
            } else if (value instanceof List) {
                linkedHashMap.put(str, checkListEntryTypes((List) value));
            } else if (value instanceof String) {
                linkedHashMap.put(str, value);
            } else if (value instanceof Double) {
                linkedHashMap.put(str, value);
            } else {
                if (!(value instanceof Boolean)) {
                    StringBuilder sb = new StringBuilder("The value of the map entry '");
                    sb.append(entry);
                    Internal$$ExternalSyntheticBUOutline0.m(sb, "' is of type '", value.getClass(), "', which is not supported");
                    return null;
                }
                linkedHashMap.put(str, value);
            }
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannel build() {
        ClientTransportFactory clientTransportFactoryBuildClientTransportFactory = this.clientTransportFactoryBuilder.buildClientTransportFactory();
        GrpcUtil.AnonymousClass3 anonymousClass3 = GrpcUtil.SHARED_CHANNEL_EXECUTOR;
        SharedResourcePool sharedResourcePool = new SharedResourcePool();
        sharedResourcePool.resource = anonymousClass3;
        VarHandle.storeStoreFence();
        GrpcUtil.AnonymousClass5 anonymousClass5 = GrpcUtil.STOPWATCH_SUPPLIER;
        List<ClientInterceptor> effectiveInterceptors = getEffectiveInterceptors();
        ManagedChannelImpl managedChannelImpl = new ManagedChannelImpl();
        ManagedChannelImpl.AnonymousClass2 anonymousClass2 = new ManagedChannelImpl.AnonymousClass2();
        anonymousClass2.this$0 = managedChannelImpl;
        VarHandle.storeStoreFence();
        SynchronizationContext synchronizationContext = new SynchronizationContext();
        synchronizationContext.queue = new ConcurrentLinkedQueue();
        synchronizationContext.drainingThread = new AtomicReference();
        synchronizationContext.uncaughtExceptionHandler = anonymousClass2;
        VarHandle.storeStoreFence();
        managedChannelImpl.syncContext = synchronizationContext;
        ConnectivityStateManager connectivityStateManager = new ConnectivityStateManager();
        connectivityStateManager.listeners = new ArrayList();
        connectivityStateManager.state = ConnectivityState.IDLE;
        managedChannelImpl.channelStateManager = connectivityStateManager;
        managedChannelImpl.subchannels = new HashSet(16, 0.75f);
        managedChannelImpl.pendingCallsInUseObject = new Object();
        managedChannelImpl.oobChannels = new HashSet(1, 0.75f);
        ManagedChannelImpl.UncommittedRetriableStreamsRegistry uncommittedRetriableStreamsRegistry = new ManagedChannelImpl.UncommittedRetriableStreamsRegistry();
        uncommittedRetriableStreamsRegistry.this$0 = managedChannelImpl;
        uncommittedRetriableStreamsRegistry.lock = new Object();
        uncommittedRetriableStreamsRegistry.uncommittedRetriableStreams = new HashSet();
        VarHandle.storeStoreFence();
        managedChannelImpl.uncommittedRetriableStreamsRegistry = uncommittedRetriableStreamsRegistry;
        managedChannelImpl.shutdown = new AtomicBoolean(false);
        managedChannelImpl.terminatedLatch = new CountDownLatch(1);
        managedChannelImpl.lastResolutionState = ManagedChannelImpl.ResolutionState.NO_RESOLUTION;
        managedChannelImpl.lastServiceConfig = ManagedChannelImpl.EMPTY_SERVICE_CONFIG;
        managedChannelImpl.serviceConfigUpdated = false;
        new AtomicLong();
        Deadline.getSystemTicker();
        ManagedChannelImpl.DelayedTransportListener delayedTransportListener = new ManagedChannelImpl.DelayedTransportListener();
        delayedTransportListener.this$0 = managedChannelImpl;
        VarHandle.storeStoreFence();
        managedChannelImpl.inUseStateAggregator = managedChannelImpl.new IdleModeStateAggregator();
        managedChannelImpl.transportProvider = new ManagedChannelImpl.ChannelStreamProvider();
        String str = this.target;
        str.getClass();
        managedChannelImpl.target = str;
        InternalLogId internalLogIdAllocate = InternalLogId.allocate("Channel", str);
        managedChannelImpl.logId = internalLogIdAllocate;
        ObjectPool objectPool = this.executorPool;
        objectPool.getClass();
        managedChannelImpl.executorPool = objectPool;
        Executor executor = (Executor) objectPool.getObject();
        executor.getClass();
        managedChannelImpl.executor = executor;
        ObjectPool objectPool2 = this.offloadExecutorPool;
        objectPool2.getClass();
        ManagedChannelImpl.ExecutorHolder executorHolder = new ManagedChannelImpl.ExecutorHolder();
        executorHolder.pool = objectPool2;
        VarHandle.storeStoreFence();
        managedChannelImpl.offloadExecutorHolder = executorHolder;
        CallCredentialsApplyingTransportFactory callCredentialsApplyingTransportFactory = new CallCredentialsApplyingTransportFactory();
        clientTransportFactoryBuildClientTransportFactory.getClass();
        callCredentialsApplyingTransportFactory.delegate = clientTransportFactoryBuildClientTransportFactory;
        VarHandle.storeStoreFence();
        managedChannelImpl.transportFactory = callCredentialsApplyingTransportFactory;
        ScheduledExecutorService scheduledExecutorService = callCredentialsApplyingTransportFactory.getScheduledExecutorService();
        ManagedChannelImpl.RestrictedScheduledExecutor restrictedScheduledExecutor = new ManagedChannelImpl.RestrictedScheduledExecutor();
        scheduledExecutorService.getClass();
        restrictedScheduledExecutor.delegate = scheduledExecutorService;
        VarHandle.storeStoreFence();
        managedChannelImpl.scheduledExecutor = restrictedScheduledExecutor;
        int i = this.maxTraceEvents;
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        String strM = Bundler$$ExternalSyntheticOutline0.m("Channel for '", str, "'");
        ChannelTracer channelTracer = new ChannelTracer();
        Object obj = new Object();
        channelTracer.lock = obj;
        channelTracer.logId = internalLogIdAllocate;
        if (i > 0) {
            channelTracer.events = channelTracer.new AnonymousClass1(i);
        } else {
            channelTracer.events = null;
        }
        channelTracer.channelCreationTimeNanos = nanos;
        InternalChannelz.ChannelTrace.Event eventBuild = new InternalChannelz.ChannelTrace.Event.Builder().setDescription(strM.concat(" created")).setSeverity(InternalChannelz.ChannelTrace.Event.Severity.CT_INFO).setTimestampNanos(nanos).build();
        int iOrdinal = eventBuild.severity.ordinal();
        Level level = iOrdinal != 2 ? iOrdinal != 3 ? Level.FINEST : Level.FINE : Level.FINER;
        synchronized (obj) {
            Collection collection = channelTracer.events;
            if (collection != null) {
                ((ChannelTracer.AnonymousClass1) collection).add(eventBuild);
            }
        }
        ChannelTracer.logOnly(internalLogIdAllocate, level, eventBuild.description);
        VarHandle.storeStoreFence();
        managedChannelImpl.channelTracer = channelTracer;
        ChannelLoggerImpl channelLoggerImpl = new ChannelLoggerImpl();
        channelLoggerImpl.tracer = channelTracer;
        VarHandle.storeStoreFence();
        managedChannelImpl.channelLogger = channelLoggerImpl;
        ProxyDetector proxyDetector = this.proxyDetector;
        if (proxyDetector == null) {
            proxyDetector = GrpcUtil.DEFAULT_PROXY_DETECTOR;
        }
        boolean z = this.retryEnabled;
        String str2 = this.defaultLbPolicy;
        LoadBalancerRegistry defaultRegistry = LoadBalancerRegistry.getDefaultRegistry();
        AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = new AutoConfiguredLoadBalancerFactory();
        defaultRegistry.getClass();
        autoConfiguredLoadBalancerFactory.registry = defaultRegistry;
        str2.getClass();
        autoConfiguredLoadBalancerFactory.defaultPolicy = str2;
        VarHandle.storeStoreFence();
        managedChannelImpl.loadBalancerFactory = autoConfiguredLoadBalancerFactory;
        NameResolverRegistry nameResolverRegistry = this.nameResolverRegistry;
        managedChannelImpl.nameResolverRegistry = nameResolverRegistry;
        int i2 = this.maxRetryAttempts;
        int i3 = this.maxHedgedAttempts;
        ScParser scParser = new ScParser();
        scParser.retryEnabled = z;
        scParser.maxRetryAttemptsLimit = i2;
        scParser.maxHedgedAttemptsLimit = i3;
        scParser.autoLoadBalancerFactory = autoConfiguredLoadBalancerFactory;
        VarHandle.storeStoreFence();
        String str3 = this.authorityOverride;
        managedChannelImpl.authorityOverride = str3;
        NameResolver.Args.Builder overrideAuthority = new NameResolver.Args.Builder().setDefaultPort(getDefaultPort()).setProxyDetector(proxyDetector).setSynchronizationContext(synchronizationContext).setScheduledExecutorService(restrictedScheduledExecutor).setServiceConfigParser(scParser).setChannelLogger(channelLoggerImpl).setOffloadExecutor(executorHolder).setOverrideAuthority(str3);
        Integer num = overrideAuthority.defaultPort;
        ProxyDetector proxyDetector2 = overrideAuthority.proxyDetector;
        SynchronizationContext synchronizationContext2 = overrideAuthority.syncContext;
        NameResolver.ServiceConfigParser serviceConfigParser = overrideAuthority.serviceConfigParser;
        ScheduledExecutorService scheduledExecutorService2 = overrideAuthority.scheduledExecutorService;
        ChannelLogger channelLogger = overrideAuthority.channelLogger;
        Executor executor2 = overrideAuthority.executor;
        String str4 = overrideAuthority.overrideAuthority;
        NameResolver.Args args = new NameResolver.Args();
        num.getClass();
        args.defaultPort = num.intValue();
        proxyDetector2.getClass();
        args.proxyDetector = proxyDetector2;
        synchronizationContext2.getClass();
        args.syncContext = synchronizationContext2;
        serviceConfigParser.getClass();
        args.serviceConfigParser = serviceConfigParser;
        args.scheduledExecutorService = scheduledExecutorService2;
        args.channelLogger = channelLogger;
        args.executor = executor2;
        args.overrideAuthority = str4;
        VarHandle.storeStoreFence();
        managedChannelImpl.nameResolverArgs = args;
        managedChannelImpl.nameResolver = ManagedChannelImpl.getNameResolver(str, str3, nameResolverRegistry, args, callCredentialsApplyingTransportFactory.getSupportedSocketAddressTypes());
        ManagedChannelImpl.ExecutorHolder executorHolder2 = new ManagedChannelImpl.ExecutorHolder();
        executorHolder2.pool = sharedResourcePool;
        VarHandle.storeStoreFence();
        managedChannelImpl.balancerRpcExecutorHolder = executorHolder2;
        DelayedClientTransport delayedClientTransport = new DelayedClientTransport();
        delayedClientTransport.logId = InternalLogId.allocate(DelayedClientTransport.class, (String) null);
        delayedClientTransport.lock = new Object();
        delayedClientTransport.pendingStreams = new LinkedHashSet();
        delayedClientTransport.defaultAppExecutor = executor;
        delayedClientTransport.syncContext = synchronizationContext;
        VarHandle.storeStoreFence();
        managedChannelImpl.delayedTransport = delayedClientTransport;
        delayedClientTransport.listener = delayedTransportListener;
        new DelayedClientTransport.AnonymousClass1(0).val$listener = delayedTransportListener;
        VarHandle.storeStoreFence();
        DelayedClientTransport.AnonymousClass1 anonymousClass1 = new DelayedClientTransport.AnonymousClass1(1);
        anonymousClass1.val$listener = delayedTransportListener;
        VarHandle.storeStoreFence();
        delayedClientTransport.reportTransportNotInUse = anonymousClass1;
        DelayedClientTransport.AnonymousClass1 anonymousClass12 = new DelayedClientTransport.AnonymousClass1(2);
        anonymousClass12.val$listener = delayedTransportListener;
        VarHandle.storeStoreFence();
        delayedClientTransport.reportTransportTerminated = anonymousClass12;
        Map map = this.defaultServiceConfig;
        if (map != null) {
            NameResolver.ConfigOrError serviceConfig = scParser.parseServiceConfig(map);
            Preconditions.checkState(serviceConfig.getError(), serviceConfig.getError() == null, "Default config is invalid: %s");
            ManagedChannelServiceConfig managedChannelServiceConfig = (ManagedChannelServiceConfig) serviceConfig.getConfig();
            managedChannelImpl.defaultServiceConfig = managedChannelServiceConfig;
            managedChannelImpl.lastServiceConfig = managedChannelServiceConfig;
        } else {
            managedChannelImpl.defaultServiceConfig = null;
        }
        boolean z2 = this.lookUpServiceConfig;
        managedChannelImpl.lookUpServiceConfig = z2;
        String serviceAuthority = managedChannelImpl.nameResolver.getServiceAuthority();
        ManagedChannelImpl.RealChannel realChannel = new ManagedChannelImpl.RealChannel();
        realChannel.this$0 = managedChannelImpl;
        realChannel.configSelector = new AtomicReference(ManagedChannelImpl.INITIAL_PENDING_SELECTOR);
        serviceAuthority.getClass();
        realChannel.authority = serviceAuthority;
        VarHandle.storeStoreFence();
        managedChannelImpl.realChannel = realChannel;
        Iterator<ClientInterceptor> it = effectiveInterceptors.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        managedChannelImpl.interceptorChannel = realChannel;
        anonymousClass5.getClass();
        long j = this.idleTimeoutMillis;
        if (j == -1) {
            managedChannelImpl.idleTimeoutMillis = j;
        } else {
            Preconditions.checkArgument("invalid idleTimeoutMillis %s", j, j >= IDLE_MODE_MIN_TIMEOUT_MILLIS);
            managedChannelImpl.idleTimeoutMillis = this.idleTimeoutMillis;
        }
        ManagedChannelImpl.C1Shutdown c1Shutdown = new ManagedChannelImpl.C1Shutdown(3);
        c1Shutdown.this$0 = managedChannelImpl;
        VarHandle.storeStoreFence();
        ScheduledExecutorService scheduledExecutorService3 = callCredentialsApplyingTransportFactory.getScheduledExecutorService();
        Stopwatch stopwatch = (Stopwatch) anonymousClass5.get();
        Rescheduler rescheduler = new Rescheduler();
        rescheduler.runnable = c1Shutdown;
        rescheduler.serializingExecutor = synchronizationContext;
        rescheduler.scheduler = scheduledExecutorService3;
        rescheduler.stopwatch = stopwatch;
        stopwatch.start();
        VarHandle.storeStoreFence();
        managedChannelImpl.idleTimer = rescheduler;
        this.decompressorRegistry.getClass();
        this.compressorRegistry.getClass();
        VarHandle.storeStoreFence();
        managedChannelImpl.channelCallTracer = new CallTracer();
        InternalChannelz internalChannelz = this.channelz;
        internalChannelz.getClass();
        managedChannelImpl.channelz = internalChannelz;
        if (!z2) {
            if (managedChannelImpl.defaultServiceConfig != null) {
                channelLoggerImpl.log(ChannelLogger.ChannelLogLevel.INFO, "Service config look-up disabled, using default service config");
            }
            managedChannelImpl.serviceConfigUpdated = true;
        }
        VarHandle.storeStoreFence();
        ReferenceQueue referenceQueue = ManagedChannelOrphanWrapper.refqueue;
        ConcurrentMap concurrentMap = ManagedChannelOrphanWrapper.refs;
        ManagedChannelOrphanWrapper managedChannelOrphanWrapper = new ManagedChannelOrphanWrapper();
        managedChannelOrphanWrapper.delegate = managedChannelImpl;
        ManagedChannelOrphanWrapper.ManagedChannelReference managedChannelReference = new ManagedChannelOrphanWrapper.ManagedChannelReference(managedChannelOrphanWrapper, referenceQueue);
        managedChannelReference.shutdown = new AtomicBoolean();
        managedChannelReference.allocationSite = new SoftReference(ManagedChannelOrphanWrapper.ManagedChannelReference.ENABLE_ALLOCATION_TRACKING ? new RuntimeException("ManagedChannel allocation site") : ManagedChannelOrphanWrapper.ManagedChannelReference.missingCallSite);
        managedChannelReference.channelStr = managedChannelImpl.toString();
        managedChannelReference.refqueue = referenceQueue;
        managedChannelReference.refs = concurrentMap;
        concurrentMap.put(managedChannelReference, managedChannelReference);
        ManagedChannelOrphanWrapper.ManagedChannelReference.cleanQueue(referenceQueue);
        VarHandle.storeStoreFence();
        managedChannelOrphanWrapper.phantom = managedChannelReference;
        VarHandle.storeStoreFence();
        return managedChannelOrphanWrapper;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder compressorRegistry(CompressorRegistry compressorRegistry) {
        if (compressorRegistry != null) {
            this.compressorRegistry = compressorRegistry;
            return this;
        }
        this.compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder decompressorRegistry(DecompressorRegistry decompressorRegistry) {
        if (decompressorRegistry != null) {
            this.decompressorRegistry = decompressorRegistry;
            return this;
        }
        this.decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder defaultLoadBalancingPolicy(String str) {
        n nVar = this.directServerAddress;
        Preconditions.checkState(nVar, nVar == null, "directServerAddress is set (%s), which forbids the use of load-balancing policy");
        Preconditions.checkArgument(str != null, "policy cannot be null");
        this.defaultLbPolicy = str;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder defaultServiceConfig(Map map) {
        this.defaultServiceConfig = checkMapEntryTypes(map);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder directExecutor() {
        Executor executorDirectExecutor = MoreExecutors.directExecutor();
        FixedObjectPool fixedObjectPool = new FixedObjectPool();
        fixedObjectPool.object = executorDirectExecutor;
        VarHandle.storeStoreFence();
        this.executorPool = fixedObjectPool;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder disableRetry() {
        this.retryEnabled = false;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder disableServiceConfigLookUp() {
        this.lookUpServiceConfig = false;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder enableRetry() {
        this.retryEnabled = true;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder executor(Executor executor) {
        if (executor == null) {
            this.executorPool = DEFAULT_EXECUTOR_POOL;
            return this;
        }
        FixedObjectPool fixedObjectPool = new FixedObjectPool();
        fixedObjectPool.object = executor;
        VarHandle.storeStoreFence();
        this.executorPool = fixedObjectPool;
        return this;
    }

    public int getDefaultPort() {
        return this.channelBuilderDefaultPortProvider.getDefaultPort();
    }

    public List<ClientInterceptor> getEffectiveInterceptors() {
        boolean z;
        Method method;
        ArrayList arrayList = new ArrayList(this.interceptors);
        List<ClientInterceptor> clientInterceptors = InternalGlobalInterceptors.getClientInterceptors();
        if (clientInterceptors != null) {
            arrayList.addAll(clientInterceptors);
            z = true;
        } else {
            z = false;
        }
        if (!z && this.statsEnabled && (method = GET_CLIENT_INTERCEPTOR_METHOD) != null) {
            try {
                if (method.invoke(null, Boolean.valueOf(this.recordStartedRpcs), Boolean.valueOf(this.recordFinishedRpcs), Boolean.valueOf(this.recordRealTimeMetrics), Boolean.valueOf(this.recordRetryMetrics)) != null) {
                    throw new ClassCastException();
                }
            } catch (IllegalAccessException e) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            } catch (InvocationTargetException e2) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            }
        }
        if (!z && this.tracingEnabled) {
            try {
                Class[] clsArr = new Class[0];
                if (Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null) != null) {
                    throw new ClassCastException();
                }
            } catch (ClassNotFoundException e3) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            } catch (IllegalAccessException e4) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            } catch (NoSuchMethodException e5) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (InvocationTargetException e6) {
                log.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            }
        }
        return arrayList;
    }

    public ObjectPool getOffloadExecutorPool() {
        return this.offloadExecutorPool;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder idleTimeout(long j, TimeUnit timeUnit) {
        Preconditions.checkArgument("idle timeout is %s, but must be positive", j, j > 0);
        if (timeUnit.toDays(j) >= 30) {
            this.idleTimeoutMillis = -1L;
            return this;
        }
        this.idleTimeoutMillis = Math.max(timeUnit.toMillis(j), IDLE_MODE_MIN_TIMEOUT_MILLIS);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder intercept(ClientInterceptor[] clientInterceptorArr) {
        this.interceptors.addAll(Arrays.asList(clientInterceptorArr));
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder maxHedgedAttempts(int i) {
        this.maxHedgedAttempts = i;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder maxRetryAttempts(int i) {
        this.maxRetryAttempts = i;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder maxTraceEvents(int i) {
        Preconditions.checkArgument(i >= 0, "maxTraceEvents must be non-negative");
        this.maxTraceEvents = i;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder nameResolverFactory(NameResolver.Factory factory) {
        n nVar = this.directServerAddress;
        Preconditions.checkState(nVar, nVar == null, "directServerAddress is set (%s), which forbids the use of NameResolverFactory");
        if (factory == null) {
            this.nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
            return this;
        }
        NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
        if (factory instanceof NameResolverProvider) {
            nameResolverRegistry.register((NameResolverProvider) factory);
        } else {
            NameResolverFactoryToProviderFacade nameResolverFactoryToProviderFacade = new NameResolverFactoryToProviderFacade();
            nameResolverFactoryToProviderFacade.factory = factory;
            nameResolverRegistry.register(nameResolverFactoryToProviderFacade);
        }
        this.nameResolverRegistry = nameResolverRegistry;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder offloadExecutor(Executor executor) {
        if (executor == null) {
            this.offloadExecutorPool = DEFAULT_EXECUTOR_POOL;
            return this;
        }
        FixedObjectPool fixedObjectPool = new FixedObjectPool();
        fixedObjectPool.object = executor;
        VarHandle.storeStoreFence();
        this.offloadExecutorPool = fixedObjectPool;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder overrideAuthority(String str) {
        String str2;
        Logger logger = GrpcUtil.log;
        str.getClass();
        try {
            str2 = str;
            try {
                Preconditions.checkArgument(str2, new URI(null, str2, null, null, null).getAuthority().indexOf(64) == -1, "Userinfo must not be present on authority: '%s'");
                this.authorityOverride = str2;
                return this;
            } catch (URISyntaxException e) {
                e = e;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e2) {
            e = e2;
            str2 = str;
        }
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder perRpcBufferLimit(long j) {
        Preconditions.checkArgument(j > 0, "per RPC buffer limit must be positive");
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder proxyDetector(ProxyDetector proxyDetector) {
        this.proxyDetector = proxyDetector;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder retryBufferSize(long j) {
        Preconditions.checkArgument(j > 0, "retry buffer size must be positive");
        return this;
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

    public void setStatsRecordRetryMetrics(boolean z) {
        this.recordRetryMetrics = z;
    }

    public void setStatsRecordStartedRpcs(boolean z) {
        this.recordStartedRpcs = z;
    }

    public void setTracingEnabled(boolean z) {
        this.tracingEnabled = z;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder userAgent(String str) {
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder setBinaryLog(BinaryLog binaryLog) {
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannelBuilder intercept(List list) {
        this.interceptors.addAll(list);
        return this;
    }
}
