package io.grpc.internal;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.Channel;
import io.grpc.ChannelCredentials;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.EquivalentAddressGroup;
import io.grpc.InternalChannelz;
import io.grpc.InternalConfigSelector;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.ManagedChannel;
import io.grpc.NameResolver;
import io.grpc.NameResolverProvider;
import io.grpc.NameResolverRegistry;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.internal.AutoConfiguredLoadBalancerFactory;
import io.grpc.internal.CallTracer;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.DelayedClientTransport;
import io.grpc.internal.ExponentialBackoffPolicy;
import io.grpc.internal.ManagedClientTransport;
import io.grpc.internal.Rescheduler.FutureRunnable;
import io.grpc.internal.RetryingNameResolver;
import io.grpc.internal.RetryingNameResolver.DelayedNameResolverRefresh;
import java.io.IOException;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ManagedChannelImpl extends ManagedChannel implements InternalInstrumented {
    public static final ManagedChannelServiceConfig EMPTY_SERVICE_CONFIG;
    public static final AnonymousClass1 INITIAL_PENDING_SELECTOR;
    public static final Status SHUTDOWN_NOW_STATUS;
    public static final Status SHUTDOWN_STATUS;
    public String authorityOverride;
    public ExecutorHolder balancerRpcExecutorHolder;
    public ChannelStreamProvider callTracerFactory;
    public CallTracer channelCallTracer;
    public ChannelLoggerImpl channelLogger;
    public ConnectivityStateManager channelStateManager;
    public ChannelTracer channelTracer;
    public InternalChannelz channelz;
    public ManagedChannelServiceConfig defaultServiceConfig;
    public DelayedClientTransport delayedTransport;
    public DelayedTransportListener delayedTransportListener;
    public Executor executor;
    public ObjectPool executorPool;
    public long idleTimeoutMillis;
    public Rescheduler idleTimer;
    public IdleModeStateAggregator inUseStateAggregator;
    public RealChannel interceptorChannel;
    public ResolutionState lastResolutionState;
    public ManagedChannelServiceConfig lastServiceConfig;
    public LbHelperImpl lbHelper;
    public AutoConfiguredLoadBalancerFactory loadBalancerFactory;
    public InternalLogId logId;
    public boolean lookUpServiceConfig;
    public ForwardingNameResolver nameResolver;
    public NameResolver.Args nameResolverArgs;
    public NameResolverRegistry nameResolverRegistry;
    public boolean nameResolverStarted;
    public ExecutorHolder offloadExecutorHolder;
    public Set oobChannels;
    public boolean panicMode;
    public Object pendingCallsInUseObject;
    public RealChannel realChannel;
    public RestrictedScheduledExecutor scheduledExecutor;
    public boolean serviceConfigUpdated;
    public AtomicBoolean shutdown;
    public boolean shutdownNowed;
    public Set subchannels;
    public SynchronizationContext syncContext;
    public String target;
    public volatile boolean terminated;
    public CountDownLatch terminatedLatch;
    public CallCredentialsApplyingTransportFactory transportFactory;
    public ChannelStreamProvider transportProvider;
    public UncommittedRetriableStreamsRegistry uncommittedRetriableStreamsRegistry;
    public static final Logger logger = Logger.getLogger(ManagedChannelImpl.class.getName());
    public static final Pattern URI_PATTERN = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ManagedChannelImpl$1, reason: invalid class name */
    public final class AnonymousClass1 extends InternalConfigSelector {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ManagedChannelImpl$1PanicSubchannelPicker, reason: invalid class name */
    public final class C1PanicSubchannelPicker extends LoadBalancer.SubchannelPicker {
        public LoadBalancer.PickResult panicPickResult;

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult pickSubchannel(PickSubchannelArgsImpl pickSubchannelArgsImpl) {
            return this.panicPickResult;
        }

        public final String toString() {
            MoreObjects.ToStringHelper toStringHelper = new MoreObjects.ToStringHelper(C1PanicSubchannelPicker.class.getSimpleName());
            toStringHelper.add(this.panicPickResult, "panicPickResult");
            return toStringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ManagedChannelImpl$1Shutdown, reason: invalid class name */
    public final class C1Shutdown implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ManagedChannelImpl this$0;

        public /* synthetic */ C1Shutdown(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.$r8$classId;
            ChannelLogger.ChannelLogLevel channelLogLevel = ChannelLogger.ChannelLogLevel.INFO;
            switch (i) {
                case 0:
                    this.this$0.channelLogger.log(channelLogLevel, "Entering SHUTDOWN state");
                    this.this$0.channelStateManager.gotoState(ConnectivityState.SHUTDOWN);
                    break;
                case 1:
                    this.this$0.cancelIdleTimer(true);
                    break;
                case 2:
                    ManagedChannelImpl managedChannelImpl = this.this$0;
                    if (!managedChannelImpl.shutdownNowed) {
                        managedChannelImpl.shutdownNowed = true;
                        ManagedChannelImpl.access$3100(managedChannelImpl);
                        break;
                    }
                    break;
                default:
                    ManagedChannelImpl managedChannelImpl2 = this.this$0;
                    if (managedChannelImpl2.lbHelper != null) {
                        managedChannelImpl2.shutdownNameResolverAndLoadBalancer(true);
                        DelayedClientTransport delayedClientTransport = managedChannelImpl2.delayedTransport;
                        delayedClientTransport.reprocess(null);
                        managedChannelImpl2.channelLogger.log(channelLogLevel, "Entering IDLE state");
                        managedChannelImpl2.channelStateManager.gotoState(ConnectivityState.IDLE);
                        if (managedChannelImpl2.inUseStateAggregator.anyObjectInUse(managedChannelImpl2.pendingCallsInUseObject, delayedClientTransport)) {
                            managedChannelImpl2.exitIdleMode();
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ManagedChannelImpl$1StatsFetcher, reason: invalid class name */
    public final class C1StatsFetcher implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;
        public /* synthetic */ Object val$ret;

        public /* synthetic */ C1StatsFetcher(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ManagedChannelServiceConfig managedChannelServiceConfig;
            boolean z = true;
            switch (this.$r8$classId) {
                case 0:
                    InternalChannelz.ChannelStats.Builder builder = new InternalChannelz.ChannelStats.Builder();
                    List list = Collections.EMPTY_LIST;
                    builder.subchannels = list;
                    builder.sockets = list;
                    CallTracer callTracer = ((ManagedChannelImpl) this.this$0).channelCallTracer;
                    builder.setCallsStarted(callTracer.callsStarted.value()).setCallsSucceeded(callTracer.callsSucceeded.value()).setCallsFailed(callTracer.callsFailed.value()).setLastCallStartedNanos(callTracer.lastCallStartedNanos);
                    ChannelTracer channelTracer = ((ManagedChannelImpl) this.this$0).channelTracer;
                    synchronized (channelTracer.lock) {
                        try {
                            if (channelTracer.events != null) {
                                int i = channelTracer.eventsLogged;
                                ArrayList arrayList = new ArrayList(channelTracer.events);
                                InternalChannelz.ChannelTrace.Builder builder2 = new InternalChannelz.ChannelTrace.Builder();
                                builder2.events = list;
                                InternalChannelz.ChannelTrace.Builder events = builder2.setNumEventsLogged(i).setCreationTimeNanos(channelTracer.channelCreationTimeNanos).setEvents(arrayList);
                                events.numEventsLogged.getClass();
                                events.creationTimeNanos.getClass();
                                events.numEventsLogged.getClass();
                                events.creationTimeNanos.getClass();
                                List list2 = events.events;
                                InternalChannelz.ChannelTrace channelTrace = new InternalChannelz.ChannelTrace();
                                channelTrace.events = list2;
                                VarHandle.storeStoreFence();
                                builder.setChannelTrace(channelTrace);
                            }
                        } finally {
                        }
                    }
                    builder.setTarget(((ManagedChannelImpl) this.this$0).target).setState(((ManagedChannelImpl) this.this$0).channelStateManager.getState());
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(((ManagedChannelImpl) this.this$0).subchannels);
                    arrayList2.addAll(((ManagedChannelImpl) this.this$0).oobChannels);
                    builder.setSubchannels(arrayList2);
                    SettableFuture settableFuture = (SettableFuture) this.val$ret;
                    List list3 = builder.subchannels;
                    List list4 = builder.sockets;
                    InternalChannelz.ChannelStats channelStats = new InternalChannelz.ChannelStats();
                    if (!list3.isEmpty() && !list4.isEmpty()) {
                        z = false;
                    }
                    Preconditions.checkState(z, "channels can have subchannels only, subchannels can have either sockets OR subchannels, neither can have both");
                    channelStats.subchannels = list3;
                    list4.getClass();
                    channelStats.sockets = list4;
                    VarHandle.storeStoreFence();
                    settableFuture.set(channelStats);
                    return;
                case 1:
                    NameResolverListener nameResolverListener = (NameResolverListener) this.this$0;
                    Status status = (Status) this.val$ret;
                    Logger logger = ManagedChannelImpl.logger;
                    Level level = Level.WARNING;
                    ManagedChannelImpl managedChannelImpl = nameResolverListener.this$0;
                    logger.log(level, "[{0}] Failed to resolve name. status={1}", new Object[]{managedChannelImpl.getLogId(), status});
                    RealChannel realChannel = managedChannelImpl.realChannel;
                    if (realChannel.configSelector.get() == ManagedChannelImpl.INITIAL_PENDING_SELECTOR) {
                        realChannel.updateConfigSelector(null);
                    }
                    ResolutionState resolutionState = managedChannelImpl.lastResolutionState;
                    ResolutionState resolutionState2 = ResolutionState.ERROR;
                    if (resolutionState != resolutionState2) {
                        managedChannelImpl.channelLogger.log(ChannelLogger.ChannelLogLevel.WARNING, "Failed to resolve name: {0}", status);
                        managedChannelImpl.lastResolutionState = resolutionState2;
                    }
                    LbHelperImpl lbHelperImpl = nameResolverListener.helper;
                    if (lbHelperImpl != managedChannelImpl.lbHelper) {
                        return;
                    }
                    lbHelperImpl.lb.getDelegate().handleNameResolutionError(status);
                    return;
                default:
                    ChannelLogger.ChannelLogLevel channelLogLevel = ChannelLogger.ChannelLogLevel.INFO;
                    NameResolverListener nameResolverListener2 = (NameResolverListener) this.this$0;
                    if (nameResolverListener2.this$0.nameResolver != nameResolverListener2.resolver) {
                        return;
                    }
                    List<EquivalentAddressGroup> addresses = ((NameResolver.ResolutionResult) this.val$ret).getAddresses();
                    ChannelLoggerImpl channelLoggerImpl = ((NameResolverListener) this.this$0).this$0.channelLogger;
                    ChannelLogger.ChannelLogLevel channelLogLevel2 = ChannelLogger.ChannelLogLevel.DEBUG;
                    channelLoggerImpl.log(channelLogLevel2, "Resolved address: {0}, config={1}", addresses, ((NameResolver.ResolutionResult) this.val$ret).getAttributes());
                    ManagedChannelImpl managedChannelImpl2 = ((NameResolverListener) this.this$0).this$0;
                    ResolutionState resolutionState3 = managedChannelImpl2.lastResolutionState;
                    ResolutionState resolutionState4 = ResolutionState.SUCCESS;
                    if (resolutionState3 != resolutionState4) {
                        managedChannelImpl2.channelLogger.log(channelLogLevel, "Address resolved: {0}", addresses);
                        ((NameResolverListener) this.this$0).this$0.lastResolutionState = resolutionState4;
                    }
                    NameResolver.ConfigOrError serviceConfig = ((NameResolver.ResolutionResult) this.val$ret).getServiceConfig();
                    RetryingNameResolver.ResolutionResultListener resolutionResultListener = (RetryingNameResolver.ResolutionResultListener) ((NameResolver.ResolutionResult) this.val$ret).getAttributes().data.get(RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY);
                    InternalConfigSelector internalConfigSelector = (InternalConfigSelector) ((NameResolver.ResolutionResult) this.val$ret).getAttributes().data.get(InternalConfigSelector.KEY);
                    ManagedChannelServiceConfig managedChannelServiceConfig2 = (serviceConfig == null || serviceConfig.getConfig() == null) ? null : (ManagedChannelServiceConfig) serviceConfig.getConfig();
                    Status error = serviceConfig != null ? serviceConfig.getError() : null;
                    ManagedChannelImpl managedChannelImpl3 = ((NameResolverListener) this.this$0).this$0;
                    ChannelLoggerImpl channelLoggerImpl2 = managedChannelImpl3.channelLogger;
                    RealChannel realChannel2 = managedChannelImpl3.realChannel;
                    if (managedChannelImpl3.lookUpServiceConfig) {
                        if (managedChannelServiceConfig2 == null) {
                            managedChannelServiceConfig2 = managedChannelImpl3.defaultServiceConfig;
                            if (managedChannelServiceConfig2 != null) {
                                realChannel2.updateConfigSelector(managedChannelServiceConfig2.getDefaultConfigSelector());
                                ((NameResolverListener) this.this$0).this$0.channelLogger.log(channelLogLevel, "Received no service config, using default service config");
                            } else if (error == null) {
                                managedChannelServiceConfig2 = ManagedChannelImpl.EMPTY_SERVICE_CONFIG;
                                realChannel2.updateConfigSelector(null);
                            } else {
                                if (!managedChannelImpl3.serviceConfigUpdated) {
                                    channelLoggerImpl2.log(channelLogLevel, "Fallback to error due to invalid first service config without default config");
                                    ((NameResolverListener) this.this$0).onError(serviceConfig.getError());
                                    if (resolutionResultListener != null) {
                                        boolean zIsOk = serviceConfig.getError().isOk();
                                        RetryingNameResolver retryingNameResolver = resolutionResultListener.this$0;
                                        BackoffPolicyRetryScheduler backoffPolicyRetryScheduler = retryingNameResolver.retryScheduler;
                                        if (!zIsOk) {
                                            backoffPolicyRetryScheduler.schedule(retryingNameResolver.new DelayedNameResolverRefresh());
                                            return;
                                        }
                                        SynchronizationContext synchronizationContext = backoffPolicyRetryScheduler.syncContext;
                                        synchronizationContext.throwIfNotInThisSynchronizationContext();
                                        BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0 backoffPolicyRetryScheduler$$ExternalSyntheticLambda0 = new BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0();
                                        backoffPolicyRetryScheduler$$ExternalSyntheticLambda0.f$0 = backoffPolicyRetryScheduler;
                                        VarHandle.storeStoreFence();
                                        synchronizationContext.executeLater(backoffPolicyRetryScheduler$$ExternalSyntheticLambda0);
                                        synchronizationContext.drain();
                                        return;
                                    }
                                    return;
                                }
                                managedChannelServiceConfig2 = managedChannelImpl3.lastServiceConfig;
                            }
                        } else if (internalConfigSelector != null) {
                            realChannel2.updateConfigSelector(internalConfigSelector);
                            if (managedChannelServiceConfig2.getDefaultConfigSelector() != null) {
                                ((NameResolverListener) this.this$0).this$0.channelLogger.log(channelLogLevel2, "Method configs in service config will be discarded due to presence ofconfig-selector");
                            }
                        } else {
                            realChannel2.updateConfigSelector(managedChannelServiceConfig2.getDefaultConfigSelector());
                        }
                        if (!managedChannelServiceConfig2.equals(((NameResolverListener) this.this$0).this$0.lastServiceConfig)) {
                            ((NameResolverListener) this.this$0).this$0.channelLogger.log(channelLogLevel, "Service config changed{0}", managedChannelServiceConfig2 == ManagedChannelImpl.EMPTY_SERVICE_CONFIG ? " to empty" : "");
                            ManagedChannelImpl managedChannelImpl4 = ((NameResolverListener) this.this$0).this$0;
                            managedChannelImpl4.lastServiceConfig = managedChannelServiceConfig2;
                            ChannelStreamProvider channelStreamProvider = managedChannelImpl4.transportProvider;
                            managedChannelServiceConfig2.getRetryThrottling();
                            channelStreamProvider.getClass();
                        }
                        try {
                            ((NameResolverListener) this.this$0).this$0.serviceConfigUpdated = true;
                        } catch (RuntimeException e) {
                            ManagedChannelImpl.logger.log(Level.WARNING, "[" + ((NameResolverListener) this.this$0).this$0.getLogId() + "] Unexpected exception from parsing service config", (Throwable) e);
                        }
                        managedChannelServiceConfig = managedChannelServiceConfig2;
                    } else {
                        if (managedChannelServiceConfig2 != null) {
                            channelLoggerImpl2.log(channelLogLevel, "Service config from name resolver discarded by channel settings");
                        }
                        ManagedChannelImpl managedChannelImpl5 = ((NameResolverListener) this.this$0).this$0;
                        managedChannelServiceConfig = managedChannelImpl5.defaultServiceConfig;
                        if (managedChannelServiceConfig == null) {
                            managedChannelServiceConfig = ManagedChannelImpl.EMPTY_SERVICE_CONFIG;
                        }
                        if (internalConfigSelector != null) {
                            managedChannelImpl5.channelLogger.log(channelLogLevel, "Config selector from name resolver discarded by channel settings");
                        }
                        ((NameResolverListener) this.this$0).this$0.realChannel.updateConfigSelector(managedChannelServiceConfig.getDefaultConfigSelector());
                    }
                    Attributes attributes = ((NameResolver.ResolutionResult) this.val$ret).getAttributes();
                    NameResolverListener nameResolverListener3 = (NameResolverListener) this.this$0;
                    if (nameResolverListener3.helper == nameResolverListener3.this$0.lbHelper) {
                        attributes.getClass();
                        Attributes.Builder builder3 = new Attributes.Builder();
                        builder3.base = attributes;
                        Attributes.Key key = InternalConfigSelector.KEY;
                        if (attributes.data.containsKey(key)) {
                            IdentityHashMap identityHashMap = new IdentityHashMap(builder3.base.data);
                            identityHashMap.remove(key);
                            builder3.base = new Attributes(identityHashMap);
                        }
                        IdentityHashMap identityHashMap2 = builder3.newdata;
                        if (identityHashMap2 != null) {
                            identityHashMap2.remove(key);
                        }
                        Map<String, ?> healthCheckingConfig = managedChannelServiceConfig.getHealthCheckingConfig();
                        if (healthCheckingConfig != null) {
                            Attributes.Key key2 = LoadBalancer.ATTR_HEALTH_CHECKING_CONFIG;
                            if (builder3.newdata == null) {
                                builder3.newdata = new IdentityHashMap(1);
                            }
                            builder3.newdata.put(key2, healthCheckingConfig);
                            builder3.build();
                        }
                        Attributes attributesBuild = builder3.build();
                        AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer autoConfiguredLoadBalancer = ((NameResolverListener) this.this$0).helper.lb;
                        LoadBalancer.ResolvedAddresses.Builder builder4 = new LoadBalancer.ResolvedAddresses.Builder();
                        builder4.attributes = Attributes.EMPTY;
                        Status statusTryAcceptResolvedAddresses = autoConfiguredLoadBalancer.tryAcceptResolvedAddresses(builder4.setAddresses(addresses).setAttributes(attributesBuild).setLoadBalancingPolicyConfig(managedChannelServiceConfig.getLoadBalancingConfig()).build());
                        if (resolutionResultListener != null) {
                            boolean zIsOk2 = statusTryAcceptResolvedAddresses.isOk();
                            RetryingNameResolver retryingNameResolver2 = resolutionResultListener.this$0;
                            BackoffPolicyRetryScheduler backoffPolicyRetryScheduler2 = retryingNameResolver2.retryScheduler;
                            if (!zIsOk2) {
                                backoffPolicyRetryScheduler2.schedule(retryingNameResolver2.new DelayedNameResolverRefresh());
                                return;
                            }
                            SynchronizationContext synchronizationContext2 = backoffPolicyRetryScheduler2.syncContext;
                            synchronizationContext2.throwIfNotInThisSynchronizationContext();
                            BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0 backoffPolicyRetryScheduler$$ExternalSyntheticLambda02 = new BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0();
                            backoffPolicyRetryScheduler$$ExternalSyntheticLambda02.f$0 = backoffPolicyRetryScheduler2;
                            VarHandle.storeStoreFence();
                            synchronizationContext2.executeLater(backoffPolicyRetryScheduler$$ExternalSyntheticLambda02);
                            synchronizationContext2.drain();
                            return;
                        }
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ManagedChannelImpl$2, reason: invalid class name */
    public final class AnonymousClass2 implements Thread.UncaughtExceptionHandler {
        public /* synthetic */ ManagedChannelImpl this$0;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            ManagedChannelImpl.logger.log(Level.SEVERE, "[" + this.this$0.getLogId() + "] Uncaught exception in the SynchronizationContext. Panic!", th);
            ManagedChannelImpl managedChannelImpl = this.this$0;
            if (managedChannelImpl.panicMode) {
                return;
            }
            managedChannelImpl.panicMode = true;
            managedChannelImpl.cancelIdleTimer(true);
            managedChannelImpl.shutdownNameResolverAndLoadBalancer(false);
            C1PanicSubchannelPicker c1PanicSubchannelPicker = new C1PanicSubchannelPicker();
            Status statusWithCause = Status.INTERNAL.withDescription("Panic! This is a bug!").withCause(th);
            LoadBalancer.PickResult pickResult = LoadBalancer.PickResult.NO_RESULT;
            Preconditions.checkArgument(!statusWithCause.isOk(), "drop status shouldn't be OK");
            c1PanicSubchannelPicker.panicPickResult = new LoadBalancer.PickResult(statusWithCause, true);
            VarHandle.storeStoreFence();
            managedChannelImpl.delayedTransport.reprocess(c1PanicSubchannelPicker);
            managedChannelImpl.realChannel.updateConfigSelector(null);
            managedChannelImpl.channelLogger.log(ChannelLogger.ChannelLogLevel.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
            managedChannelImpl.channelStateManager.gotoState(ConnectivityState.TRANSIENT_FAILURE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ManagedChannelImpl$3, reason: invalid class name */
    public final class AnonymousClass3 extends ForwardingNameResolver {
        public /* synthetic */ String val$overrideAuthority;

        @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
        public String getServiceAuthority() {
            return this.val$overrideAuthority;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChannelStreamProvider implements CallTracer.Factory {
        @Override // io.grpc.internal.CallTracer.Factory
        public CallTracer create() {
            return new CallTracer();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DelayedTransportListener implements ManagedClientTransport.Listener {
        public /* synthetic */ ManagedChannelImpl this$0;

        public final void transportTerminated() throws IOException {
            Preconditions.checkState(this.this$0.shutdown.get(), "Channel must have been shut down");
            this.this$0.shutdownNameResolverAndLoadBalancer(false);
            ManagedChannelImpl.access$3100(this.this$0);
            ManagedChannelImpl managedChannelImpl = this.this$0;
            if (!managedChannelImpl.terminated && managedChannelImpl.shutdown.get() && managedChannelImpl.subchannels.isEmpty() && managedChannelImpl.oobChannels.isEmpty()) {
                managedChannelImpl.channelLogger.log(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
                managedChannelImpl.executorPool.returnObject(managedChannelImpl.executor);
                managedChannelImpl.balancerRpcExecutorHolder.release();
                managedChannelImpl.offloadExecutorHolder.release();
                managedChannelImpl.transportFactory.close();
                managedChannelImpl.terminated = true;
                managedChannelImpl.terminatedLatch.countDown();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExecutorHolder implements Executor {
        public Executor executor;
        public ObjectPool pool;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            getExecutor().execute(runnable);
        }

        public synchronized Executor getExecutor() {
            try {
                if (this.executor == null) {
                    Executor executor = (Executor) this.pool.getObject();
                    executor.getClass();
                    this.executor = executor;
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.executor;
        }

        public final synchronized void release() {
            Executor executor = this.executor;
            if (executor != null) {
                this.pool.returnObject(executor);
                this.executor = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IdleModeStateAggregator extends InUseStateAggregator {
        public IdleModeStateAggregator() {
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public final void handleInUse() {
            ManagedChannelImpl.this.exitIdleMode();
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public final void handleNotInUse() {
            ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
            if (managedChannelImpl.shutdown.get()) {
                return;
            }
            managedChannelImpl.rescheduleIdleTimer();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LbHelperImpl extends LoadBalancer.Helper {
        public AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer lb;
        public /* synthetic */ ManagedChannelImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ManagedChannelImpl$LbHelperImpl$1UpdateBalancingState, reason: invalid class name */
        public final class C1UpdateBalancingState implements Runnable {
            public /* synthetic */ LbHelperImpl this$1;
            public /* synthetic */ LoadBalancer.SubchannelPicker val$newPicker;
            public /* synthetic */ ConnectivityState val$newState;

            @Override // java.lang.Runnable
            public final void run() {
                LbHelperImpl lbHelperImpl = this.this$1;
                ManagedChannelImpl managedChannelImpl = lbHelperImpl.this$0;
                if (lbHelperImpl != managedChannelImpl.lbHelper) {
                    return;
                }
                managedChannelImpl.delayedTransport.reprocess(this.val$newPicker);
                ConnectivityState connectivityState = this.val$newState;
                if (connectivityState != ConnectivityState.SHUTDOWN) {
                    this.this$1.this$0.channelLogger.log(ChannelLogger.ChannelLogLevel.INFO, "Entering {0} state with picker: {1}", connectivityState, this.val$newPicker);
                    this.this$1.this$0.channelStateManager.gotoState(this.val$newState);
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DefaultChannelCreds extends ChannelCredentials {
        }

        @Override // io.grpc.LoadBalancer.Helper
        public String getAuthority() {
            return this.this$0.interceptorChannel.authority;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public ChannelLogger getChannelLogger() {
            return this.this$0.channelLogger;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public NameResolver.Args getNameResolverArgs() {
            return this.this$0.nameResolverArgs;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public NameResolverRegistry getNameResolverRegistry() {
            return this.this$0.nameResolverRegistry;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public ScheduledExecutorService getScheduledExecutorService() {
            return this.this$0.scheduledExecutor;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public SynchronizationContext getSynchronizationContext() {
            return this.this$0.syncContext;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public ChannelCredentials getUnsafeChannelCredentials() {
            return new DefaultChannelCreds();
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final void updateBalancingState(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
            SynchronizationContext synchronizationContext = this.this$0.syncContext;
            synchronizationContext.throwIfNotInThisSynchronizationContext();
            C1UpdateBalancingState c1UpdateBalancingState = new C1UpdateBalancingState();
            c1UpdateBalancingState.this$1 = this;
            c1UpdateBalancingState.val$newPicker = subchannelPicker;
            c1UpdateBalancingState.val$newState = connectivityState;
            VarHandle.storeStoreFence();
            synchronizationContext.queue.add(c1UpdateBalancingState);
            synchronizationContext.drain();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NameResolverListener extends NameResolver.Listener2 {
        public LbHelperImpl helper;
        public ForwardingNameResolver resolver;
        public /* synthetic */ ManagedChannelImpl this$0;

        @Override // io.grpc.NameResolver.Listener2
        public final void onError(Status status) {
            Preconditions.checkArgument(!status.isOk(), "the error status must not be OK");
            SynchronizationContext synchronizationContext = this.this$0.syncContext;
            C1StatsFetcher c1StatsFetcher = new C1StatsFetcher(1);
            c1StatsFetcher.this$0 = this;
            c1StatsFetcher.val$ret = status;
            VarHandle.storeStoreFence();
            synchronizationContext.queue.add(c1StatsFetcher);
            synchronizationContext.drain();
        }

        @Override // io.grpc.NameResolver.Listener2
        public final void onResult(NameResolver.ResolutionResult resolutionResult) {
            SynchronizationContext synchronizationContext = this.this$0.syncContext;
            C1StatsFetcher c1StatsFetcher = new C1StatsFetcher(2);
            c1StatsFetcher.this$0 = this;
            c1StatsFetcher.val$ret = resolutionResult;
            VarHandle.storeStoreFence();
            synchronizationContext.queue.add(c1StatsFetcher);
            synchronizationContext.drain();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RealChannel extends Channel {
        public String authority;
        public AtomicReference configSelector;
        public /* synthetic */ ManagedChannelImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.internal.ManagedChannelImpl$RealChannel$1RealChannelShutdown, reason: invalid class name */
        public final class C1RealChannelShutdown implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ RealChannel this$1;

            public /* synthetic */ C1RealChannelShutdown(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList;
                Collection<DelayedClientTransport.PendingStream> collection;
                DelayedClientTransport.AnonymousClass1 anonymousClass1;
                switch (this.$r8$classId) {
                    case 0:
                        RealChannel realChannel = this.this$1;
                        ManagedChannelImpl managedChannelImpl = realChannel.this$0;
                        Logger logger = ManagedChannelImpl.logger;
                        if (realChannel.configSelector.get() == ManagedChannelImpl.INITIAL_PENDING_SELECTOR) {
                            this.this$1.configSelector.set(null);
                        }
                        this.this$1.this$0.uncommittedRetriableStreamsRegistry.onShutdown(ManagedChannelImpl.SHUTDOWN_STATUS);
                        return;
                    default:
                        if (this.this$1.configSelector.get() == ManagedChannelImpl.INITIAL_PENDING_SELECTOR) {
                            this.this$1.configSelector.set(null);
                        }
                        UncommittedRetriableStreamsRegistry uncommittedRetriableStreamsRegistry = this.this$1.this$0.uncommittedRetriableStreamsRegistry;
                        Status status = ManagedChannelImpl.SHUTDOWN_NOW_STATUS;
                        uncommittedRetriableStreamsRegistry.onShutdown(status);
                        synchronized (uncommittedRetriableStreamsRegistry.lock) {
                            arrayList = new ArrayList(uncommittedRetriableStreamsRegistry.uncommittedRetriableStreams);
                        }
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((ClientStream) obj).cancel(status);
                        }
                        DelayedClientTransport delayedClientTransport = uncommittedRetriableStreamsRegistry.this$0.delayedTransport;
                        delayedClientTransport.shutdown(status);
                        synchronized (delayedClientTransport.lock) {
                            try {
                                collection = delayedClientTransport.pendingStreams;
                                anonymousClass1 = delayedClientTransport.reportTransportTerminated;
                                delayedClientTransport.reportTransportTerminated = null;
                                if (!collection.isEmpty()) {
                                    delayedClientTransport.pendingStreams = Collections.EMPTY_LIST;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (anonymousClass1 != null) {
                            for (DelayedClientTransport.PendingStream pendingStream : collection) {
                                ClientStreamListener.RpcProgress rpcProgress = ClientStreamListener.RpcProgress.REFUSED;
                                pendingStream.getClass();
                                Runnable stream = pendingStream.setStream(new FailingClientStream(status, rpcProgress));
                                if (stream != null) {
                                    stream.run();
                                }
                            }
                            SynchronizationContext synchronizationContext = delayedClientTransport.syncContext;
                            synchronizationContext.queue.add(anonymousClass1);
                            synchronizationContext.drain();
                            return;
                        }
                        return;
                }
            }
        }

        public final void updateConfigSelector(InternalConfigSelector internalConfigSelector) {
            this.configSelector.set(internalConfigSelector);
            Logger logger = ManagedChannelImpl.logger;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ResolutionState {
        public static final /* synthetic */ ResolutionState[] $VALUES;
        public static final ResolutionState ERROR;
        public static final ResolutionState NO_RESOLUTION;
        public static final ResolutionState SUCCESS;

        static {
            ResolutionState resolutionState = new ResolutionState("NO_RESOLUTION", 0);
            NO_RESOLUTION = resolutionState;
            ResolutionState resolutionState2 = new ResolutionState("SUCCESS", 1);
            SUCCESS = resolutionState2;
            ResolutionState resolutionState3 = new ResolutionState("ERROR", 2);
            ERROR = resolutionState3;
            $VALUES = new ResolutionState[]{resolutionState, resolutionState2, resolutionState3};
        }

        public static ResolutionState valueOf(String str) {
            return (ResolutionState) Enum.valueOf(ResolutionState.class, str);
        }

        public static ResolutionState[] values() {
            return (ResolutionState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UncommittedRetriableStreamsRegistry {
        public Object lock;
        public Status shutdownStatus;
        public /* synthetic */ ManagedChannelImpl this$0;
        public Collection uncommittedRetriableStreams;

        public final void onShutdown(Status status) {
            synchronized (this.lock) {
                try {
                    if (this.shutdownStatus != null) {
                        return;
                    }
                    this.shutdownStatus = status;
                    boolean zIsEmpty = this.uncommittedRetriableStreams.isEmpty();
                    if (zIsEmpty) {
                        this.this$0.delayedTransport.shutdown(status);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static {
        Status status = Status.UNAVAILABLE;
        SHUTDOWN_NOW_STATUS = status.withDescription("Channel shutdownNow invoked");
        SHUTDOWN_STATUS = status.withDescription("Channel shutdown invoked");
        status.withDescription("Subchannel shutdown invoked");
        EMPTY_SERVICE_CONFIG = new ManagedChannelServiceConfig(null, new HashMap(), new HashMap(), null, null, null);
        INITIAL_PENDING_SELECTOR = new AnonymousClass1();
    }

    public static void access$3100(ManagedChannelImpl managedChannelImpl) {
        if (managedChannelImpl.shutdownNowed) {
            Iterator it = ((HashSet) managedChannelImpl.subchannels).iterator();
            if (it.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
            }
            Iterator it2 = ((HashSet) managedChannelImpl.oobChannels).iterator();
            if (it2.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
            }
        }
    }

    public static NameResolver getNameResolver(String str, NameResolverRegistry nameResolverRegistry, NameResolver.Args args, Collection collection) {
        URI uri;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e) {
            sb.append(e.getMessage());
            uri = null;
        }
        NameResolverProvider providerForScheme = uri != null ? nameResolverRegistry.getProviderForScheme(uri.getScheme()) : null;
        String str2 = "";
        if (providerForScheme == null && !URI_PATTERN.matcher(str).matches()) {
            try {
                uri = new URI(nameResolverRegistry.getDefaultScheme(), "", "/" + str, null);
                providerForScheme = nameResolverRegistry.getProviderForScheme(uri.getScheme());
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        if (providerForScheme == null) {
            if (sb.length() > 0) {
                str2 = " (" + ((Object) sb) + ")";
            }
            throw new IllegalArgumentException(Bundler$$ExternalSyntheticOutline0.m("Could not find a NameResolverProvider for ", str, str2));
        }
        if (collection != null && !collection.containsAll(providerForScheme.getProducedSocketAddressTypes())) {
            Path$$ExternalSyntheticBUOutline0.m(CarZone$$ExternalSyntheticOutline0.m("Address types of NameResolver '", uri.getScheme(), "' for '", str, "' not supported by transport"));
            return null;
        }
        NameResolver nameResolverNewNameResolver = providerForScheme.newNameResolver(uri, args);
        if (nameResolverNewNameResolver != null) {
            return nameResolverNewNameResolver;
        }
        if (sb.length() > 0) {
            str2 = " (" + ((Object) sb) + ")";
        }
        throw new IllegalArgumentException(Bundler$$ExternalSyntheticOutline0.m("cannot create a NameResolver for ", str, str2));
    }

    @Override // io.grpc.ManagedChannel
    public final boolean awaitTermination() {
        return this.terminatedLatch.await(500L, TimeUnit.MILLISECONDS);
    }

    public final void cancelIdleTimer(boolean z) {
        ScheduledFuture scheduledFuture;
        Rescheduler rescheduler = this.idleTimer;
        rescheduler.enabled = false;
        if (!z || (scheduledFuture = rescheduler.wakeUp) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        rescheduler.wakeUp = null;
    }

    public final void exitIdleMode() {
        this.syncContext.throwIfNotInThisSynchronizationContext();
        if (this.shutdown.get() || this.panicMode) {
            return;
        }
        if (this.inUseStateAggregator.isInUse()) {
            cancelIdleTimer(false);
        } else {
            rescheduleIdleTimer();
        }
        if (this.lbHelper != null) {
            return;
        }
        this.channelLogger.log(ChannelLogger.ChannelLogLevel.INFO, "Exiting idle mode");
        LbHelperImpl lbHelperImpl = new LbHelperImpl();
        lbHelperImpl.this$0 = this;
        VarHandle.storeStoreFence();
        AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = this.loadBalancerFactory;
        autoConfiguredLoadBalancerFactory.getClass();
        AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer autoConfiguredLoadBalancer = new AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer();
        autoConfiguredLoadBalancer.this$0 = autoConfiguredLoadBalancerFactory;
        autoConfiguredLoadBalancer.helper = lbHelperImpl;
        LoadBalancerRegistry loadBalancerRegistry = autoConfiguredLoadBalancerFactory.registry;
        String str = autoConfiguredLoadBalancerFactory.defaultPolicy;
        LoadBalancerProvider provider = loadBalancerRegistry.getProvider(str);
        autoConfiguredLoadBalancer.delegateProvider = provider;
        if (provider == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(Bundler$$ExternalSyntheticOutline0.m("Could not find policy '", str, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
            return;
        }
        autoConfiguredLoadBalancer.delegate = provider.newLoadBalancer(lbHelperImpl);
        VarHandle.storeStoreFence();
        lbHelperImpl.lb = autoConfiguredLoadBalancer;
        this.lbHelper = lbHelperImpl;
        ForwardingNameResolver forwardingNameResolver = this.nameResolver;
        NameResolverListener nameResolverListener = new NameResolverListener();
        nameResolverListener.this$0 = this;
        nameResolverListener.helper = lbHelperImpl;
        forwardingNameResolver.getClass();
        nameResolverListener.resolver = forwardingNameResolver;
        VarHandle.storeStoreFence();
        this.nameResolver.start(nameResolverListener);
        this.nameResolverStarted = true;
    }

    public InternalConfigSelector getConfigSelector() {
        return (InternalConfigSelector) this.realChannel.configSelector.get();
    }

    @Override // io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.logId;
    }

    @Override // io.grpc.InternalInstrumented
    public ListenableFuture getStats() {
        SettableFuture settableFuture = new SettableFuture();
        SynchronizationContext synchronizationContext = this.syncContext;
        C1StatsFetcher c1StatsFetcher = new C1StatsFetcher(0);
        c1StatsFetcher.this$0 = this;
        c1StatsFetcher.val$ret = settableFuture;
        VarHandle.storeStoreFence();
        synchronizationContext.executeLater(c1StatsFetcher);
        synchronizationContext.drain();
        return settableFuture;
    }

    public final void rescheduleIdleTimer() {
        long j = this.idleTimeoutMillis;
        if (j == -1) {
            return;
        }
        Rescheduler rescheduler = this.idleTimer;
        rescheduler.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(j);
        Stopwatch stopwatch = rescheduler.stopwatch;
        long jNanoTime = (stopwatch.isRunning ? System.nanoTime() - stopwatch.startTick : 0L) + nanos;
        rescheduler.enabled = true;
        if (jNanoTime - rescheduler.runAtNanos < 0 || rescheduler.wakeUp == null) {
            ScheduledFuture scheduledFuture = rescheduler.wakeUp;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            rescheduler.wakeUp = rescheduler.scheduler.schedule(rescheduler.new FutureRunnable(), nanos, TimeUnit.NANOSECONDS);
        }
        rescheduler.runAtNanos = jNanoTime;
    }

    public final void shutdownNameResolverAndLoadBalancer(boolean z) {
        this.syncContext.throwIfNotInThisSynchronizationContext();
        if (z) {
            Preconditions.checkState(this.nameResolverStarted, "nameResolver is not started");
            Preconditions.checkState(this.lbHelper != null, "lbHelper is null");
        }
        ForwardingNameResolver forwardingNameResolver = this.nameResolver;
        if (forwardingNameResolver != null) {
            forwardingNameResolver.shutdown();
            this.nameResolverStarted = false;
            if (z) {
                this.nameResolver = getNameResolver(this.target, this.authorityOverride, this.nameResolverRegistry, this.nameResolverArgs, this.transportFactory.getSupportedSocketAddressTypes());
            } else {
                this.nameResolver = null;
            }
        }
        LbHelperImpl lbHelperImpl = this.lbHelper;
        if (lbHelperImpl != null) {
            AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer autoConfiguredLoadBalancer = lbHelperImpl.lb;
            autoConfiguredLoadBalancer.delegate.shutdown();
            autoConfiguredLoadBalancer.delegate = null;
            this.lbHelper = null;
        }
    }

    @Override // io.grpc.ManagedChannel
    public final ManagedChannel shutdownNow() {
        RealChannel realChannel = this.realChannel;
        ChannelLoggerImpl channelLoggerImpl = this.channelLogger;
        ChannelLogger.ChannelLogLevel channelLogLevel = ChannelLogger.ChannelLogLevel.DEBUG;
        channelLoggerImpl.log(channelLogLevel, "shutdownNow() called");
        SynchronizationContext synchronizationContext = this.syncContext;
        channelLoggerImpl.log(channelLogLevel, "shutdown() called");
        int i = 0;
        int i2 = 1;
        if (this.shutdown.compareAndSet(false, true)) {
            C1Shutdown c1Shutdown = new C1Shutdown(i);
            c1Shutdown.this$0 = this;
            VarHandle.storeStoreFence();
            synchronizationContext.queue.add(c1Shutdown);
            synchronizationContext.drain();
            SynchronizationContext synchronizationContext2 = realChannel.this$0.syncContext;
            RealChannel.C1RealChannelShutdown c1RealChannelShutdown = new RealChannel.C1RealChannelShutdown(i);
            c1RealChannelShutdown.this$1 = realChannel;
            VarHandle.storeStoreFence();
            synchronizationContext2.queue.add(c1RealChannelShutdown);
            synchronizationContext2.drain();
            C1Shutdown c1Shutdown2 = new C1Shutdown(i2);
            c1Shutdown2.this$0 = this;
            VarHandle.storeStoreFence();
            synchronizationContext.queue.add(c1Shutdown2);
            synchronizationContext.drain();
        }
        SynchronizationContext synchronizationContext3 = realChannel.this$0.syncContext;
        RealChannel.C1RealChannelShutdown c1RealChannelShutdown2 = new RealChannel.C1RealChannelShutdown(i2);
        c1RealChannelShutdown2.this$1 = realChannel;
        VarHandle.storeStoreFence();
        synchronizationContext3.queue.add(c1RealChannelShutdown2);
        synchronizationContext3.drain();
        C1Shutdown c1Shutdown3 = new C1Shutdown(2);
        c1Shutdown3.this$0 = this;
        VarHandle.storeStoreFence();
        synchronizationContext.queue.add(c1Shutdown3);
        synchronizationContext.drain();
        return this;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.logId.getId(), "logId");
        stringHelper.add(this.target, "target");
        return stringHelper.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RestrictedScheduledExecutor implements ScheduledExecutorService {
        public ScheduledExecutorService delegate;

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) {
            return this.delegate.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.delegate.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final List invokeAll(Collection collection) {
            return this.delegate.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public final Object invokeAny(Collection collection) {
            return this.delegate.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.delegate.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.delegate.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
            return this.delegate.schedule(callable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.delegate.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.delegate.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public final Future submit(Callable callable) {
            return this.delegate.submit(callable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
            return this.delegate.invokeAll(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
            return this.delegate.invokeAny(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.delegate.schedule(runnable, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final Future submit(Runnable runnable) {
            return this.delegate.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final Future submit(Runnable runnable, Object obj) {
            return this.delegate.submit(runnable, obj);
        }
    }

    public static ForwardingNameResolver getNameResolver(String str, String str2, NameResolverRegistry nameResolverRegistry, NameResolver.Args args, Collection collection) {
        NameResolver nameResolver = getNameResolver(str, nameResolverRegistry, args, collection);
        ExponentialBackoffPolicy.Provider provider = new ExponentialBackoffPolicy.Provider();
        ScheduledExecutorService scheduledExecutorService = args.getScheduledExecutorService();
        SynchronizationContext synchronizationContext = args.getSynchronizationContext();
        BackoffPolicyRetryScheduler backoffPolicyRetryScheduler = new BackoffPolicyRetryScheduler();
        backoffPolicyRetryScheduler.policyProvider = provider;
        backoffPolicyRetryScheduler.scheduledExecutorService = scheduledExecutorService;
        backoffPolicyRetryScheduler.syncContext = synchronizationContext;
        VarHandle.storeStoreFence();
        SynchronizationContext synchronizationContext2 = args.getSynchronizationContext();
        RetryingNameResolver retryingNameResolver = new RetryingNameResolver();
        retryingNameResolver.delegate = nameResolver;
        retryingNameResolver.retriedNameResolver = nameResolver;
        retryingNameResolver.retryScheduler = backoffPolicyRetryScheduler;
        retryingNameResolver.syncContext = synchronizationContext2;
        VarHandle.storeStoreFence();
        if (str2 == null) {
            return retryingNameResolver;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.val$overrideAuthority = str2;
        anonymousClass3.delegate = retryingNameResolver;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }
}
