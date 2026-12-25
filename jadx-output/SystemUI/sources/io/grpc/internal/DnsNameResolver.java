package io.grpc.internal;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Throwables;
import com.google.common.base.Verify;
import com.google.common.base.VerifyException;
import com.google.gson.stream.JsonReader;
import io.grpc.Attributes;
import io.grpc.EquivalentAddressGroup;
import io.grpc.NameResolver;
import io.grpc.ProxiedSocketAddress;
import io.grpc.ProxyDetector;
import io.grpc.Status;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import io.grpc.SynchronizationContext;
import io.grpc.internal.GrpcUtil;
import java.io.IOException;
import java.io.StringReader;
import java.lang.invoke.VarHandle;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DnsNameResolver extends NameResolver {
    public static final boolean enableJndi;
    public static final boolean enableJndiLocalhost;
    public static final boolean enableTxt;
    public static String localHostname;
    public volatile AddressResolver addressResolver;
    public String authority;
    public long cacheTtlNanos;
    public Executor executor;
    public GrpcUtil.AnonymousClass3 executorResource;
    public String host;
    public NameResolver.Listener2 listener;
    public int port;
    public ProxyDetector proxyDetector;
    public Random random;
    public boolean resolved;
    public boolean resolving;
    public AtomicReference resourceResolver;
    public NameResolver.ServiceConfigParser serviceConfigParser;
    public boolean shutdown;
    public Stopwatch stopwatch;
    public SynchronizationContext syncContext;
    public boolean usingExecutorResource;
    public static final Logger logger = Logger.getLogger(DnsNameResolver.class.getName());
    public static final Set SERVICE_CONFIG_CHOICE_KEYS = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AddressResolver {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternalResolutionResult {
        public List addresses;
        public NameResolver.ConfigOrError config;
        public Status error;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class JdkAddressResolver implements AddressResolver {
        public static final /* synthetic */ JdkAddressResolver[] $VALUES;
        public static final JdkAddressResolver INSTANCE;

        static {
            JdkAddressResolver jdkAddressResolver = new JdkAddressResolver("INSTANCE", 0);
            INSTANCE = jdkAddressResolver;
            $VALUES = new JdkAddressResolver[]{jdkAddressResolver};
        }

        public static JdkAddressResolver valueOf(String str) {
            return (JdkAddressResolver) Enum.valueOf(JdkAddressResolver.class, str);
        }

        public static JdkAddressResolver[] values() {
            return (JdkAddressResolver[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resolve implements Runnable {
        public NameResolver.Listener2 savedListener;
        public /* synthetic */ DnsNameResolver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            final boolean z;
            SynchronizationContext synchronizationContext;
            Runnable runnable;
            EquivalentAddressGroup equivalentAddressGroup;
            NameResolver.ResolutionResult.Builder builder;
            Logger logger = DnsNameResolver.logger;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                logger.finer("Attempting DNS resolution of " + this.this$0.host);
            }
            InternalResolutionResult internalResolutionResultDoResolve = null;
            try {
                try {
                    DnsNameResolver dnsNameResolver = this.this$0;
                    ProxiedSocketAddress proxiedSocketAddressProxyFor = dnsNameResolver.proxyDetector.proxyFor(InetSocketAddress.createUnresolved(dnsNameResolver.host, dnsNameResolver.port));
                    equivalentAddressGroup = proxiedSocketAddressProxyFor != null ? new EquivalentAddressGroup(proxiedSocketAddressProxyFor) : null;
                    builder = new NameResolver.ResolutionResult.Builder();
                    builder.addresses = Collections.EMPTY_LIST;
                    builder.attributes = Attributes.EMPTY;
                } catch (IOException e) {
                    this.savedListener.onError(Status.UNAVAILABLE.withDescription("Unable to resolve host " + this.this$0.host).withCause(e));
                    z = 0 != 0 && internalResolutionResultDoResolve.error == null;
                    synchronizationContext = this.this$0.syncContext;
                    runnable = new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (z) {
                                DnsNameResolver dnsNameResolver2 = Resolve.this.this$0;
                                dnsNameResolver2.resolved = true;
                                if (dnsNameResolver2.cacheTtlNanos > 0) {
                                    Stopwatch stopwatch = dnsNameResolver2.stopwatch;
                                    stopwatch.getClass();
                                    stopwatch.isRunning = false;
                                    stopwatch.start();
                                }
                            }
                            Resolve.this.this$0.resolving = false;
                        }
                    };
                }
                if (equivalentAddressGroup != null) {
                    if (logger.isLoggable(level)) {
                        logger.finer("Using proxy address " + equivalentAddressGroup);
                    }
                    builder.setAddresses(Collections.singletonList(equivalentAddressGroup));
                } else {
                    internalResolutionResultDoResolve = this.this$0.doResolve();
                    Status status = internalResolutionResultDoResolve.error;
                    if (status != null) {
                        this.savedListener.onError(status);
                        z = internalResolutionResultDoResolve.error == null;
                        synchronizationContext = this.this$0.syncContext;
                        runnable = new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (z) {
                                    DnsNameResolver dnsNameResolver2 = Resolve.this.this$0;
                                    dnsNameResolver2.resolved = true;
                                    if (dnsNameResolver2.cacheTtlNanos > 0) {
                                        Stopwatch stopwatch = dnsNameResolver2.stopwatch;
                                        stopwatch.getClass();
                                        stopwatch.isRunning = false;
                                        stopwatch.start();
                                    }
                                }
                                Resolve.this.this$0.resolving = false;
                            }
                        };
                        synchronizationContext.queue.add(runnable);
                        synchronizationContext.drain();
                    }
                    List<EquivalentAddressGroup> list = internalResolutionResultDoResolve.addresses;
                    if (list != null) {
                        builder.setAddresses(list);
                    }
                    NameResolver.ConfigOrError configOrError = internalResolutionResultDoResolve.config;
                    if (configOrError != null) {
                        builder.setServiceConfig(configOrError);
                    }
                }
                this.savedListener.onResult(builder.build());
                z = internalResolutionResultDoResolve != null && internalResolutionResultDoResolve.error == null;
                synchronizationContext = this.this$0.syncContext;
                runnable = new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            DnsNameResolver dnsNameResolver2 = Resolve.this.this$0;
                            dnsNameResolver2.resolved = true;
                            if (dnsNameResolver2.cacheTtlNanos > 0) {
                                Stopwatch stopwatch = dnsNameResolver2.stopwatch;
                                stopwatch.getClass();
                                stopwatch.isRunning = false;
                                stopwatch.start();
                            }
                        }
                        Resolve.this.this$0.resolving = false;
                    }
                };
                synchronizationContext.queue.add(runnable);
                synchronizationContext.drain();
            } catch (Throwable th) {
                z = 0 != 0 && internalResolutionResultDoResolve.error == null;
                SynchronizationContext synchronizationContext2 = this.this$0.syncContext;
                synchronizationContext2.queue.add(new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            DnsNameResolver dnsNameResolver2 = Resolve.this.this$0;
                            dnsNameResolver2.resolved = true;
                            if (dnsNameResolver2.cacheTtlNanos > 0) {
                                Stopwatch stopwatch = dnsNameResolver2.stopwatch;
                                stopwatch.getClass();
                                stopwatch.isRunning = false;
                                stopwatch.start();
                            }
                        }
                        Resolve.this.this$0.resolving = false;
                    }
                });
                synchronizationContext2.drain();
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ResourceResolver {
    }

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        enableJndi = Boolean.parseBoolean(property);
        enableJndiLocalhost = Boolean.parseBoolean(property2);
        enableTxt = Boolean.parseBoolean(property3);
        try {
            try {
                Class[] clsArr = new Class[0];
                try {
                    if (Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, DnsNameResolver.class.getClassLoader()).asSubclass(JndiResourceResolverFactory.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                }
            } catch (Exception e2) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
            }
        } catch (ClassCastException e3) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
        } catch (ClassNotFoundException e4) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
        }
    }

    private static String getLocalHostname() {
        if (localHostname == null) {
            try {
                localHostname = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e) {
                Status$$ExternalSyntheticBUOutline0.m(e);
                return null;
            }
        }
        return localHostname;
    }

    public static Map maybeChooseServiceConfig(Map map, Random random, String str) {
        for (Map.Entry entry : map.entrySet()) {
            Verify.verify(entry, SERVICE_CONFIG_CHOICE_KEYS.contains(entry.getKey()), "Bad key: %s");
        }
        List listOfStrings = JsonUtil.getListOfStrings("clientLanguage", map);
        if (listOfStrings != null && !listOfStrings.isEmpty()) {
            Iterator it = listOfStrings.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase((String) it.next())) {
                }
            }
            return null;
        }
        Double numberAsDouble = JsonUtil.getNumberAsDouble("percentage", map);
        if (numberAsDouble != null) {
            int iIntValue = numberAsDouble.intValue();
            Verify.verify(numberAsDouble, iIntValue >= 0 && iIntValue <= 100, "Bad percentage: %s");
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List listOfStrings2 = JsonUtil.getListOfStrings("clientHostname", map);
        if (listOfStrings2 != null && !listOfStrings2.isEmpty()) {
            Iterator it2 = listOfStrings2.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).equals(str)) {
                }
            }
            return null;
        }
        Map object = JsonUtil.getObject("serviceConfig", map);
        if (object != null) {
            return object;
        }
        throw new VerifyException(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
    }

    public static List parseTxtResults() {
        List<String> list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith("grpc_config=")) {
                String strSubstring = str.substring(12);
                Logger logger2 = JsonParser.logger;
                JsonReader jsonReader = new JsonReader(new StringReader(strSubstring));
                try {
                    Object recursive = JsonParser.parseRecursive(jsonReader);
                    if (!(recursive instanceof List)) {
                        throw new ClassCastException(OpaqueKey$$ExternalSyntheticOutline0.m(recursive, "wrong type "));
                    }
                    List list2 = (List) recursive;
                    JsonUtil.checkObjectList(list2);
                    arrayList.addAll(list2);
                } finally {
                    try {
                        jsonReader.close();
                    } catch (IOException e) {
                        JsonParser.logger.log(Level.WARNING, "Failed to close", (Throwable) e);
                    }
                }
            } else {
                logger.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    public final InternalResolutionResult doResolve() {
        NameResolver.ConfigOrError configOrErrorFromError;
        String str = this.host;
        InternalResolutionResult internalResolutionResult = new InternalResolutionResult();
        try {
            internalResolutionResult.addresses = resolveAddresses();
            if (enableTxt) {
                List list = Collections.EMPTY_LIST;
                getResourceResolver();
                NameResolver.ConfigOrError configOrErrorFromError2 = null;
                if (list.isEmpty()) {
                    logger.log(Level.FINE, "No TXT records found for {0}", new Object[]{str});
                } else {
                    Random random = this.random;
                    String localHostname2 = getLocalHostname();
                    try {
                        Iterator it = parseTxtResults().iterator();
                        Map mapMaybeChooseServiceConfig = null;
                        while (it.hasNext()) {
                            try {
                                mapMaybeChooseServiceConfig = maybeChooseServiceConfig((Map) it.next(), random, localHostname2);
                                if (mapMaybeChooseServiceConfig != null) {
                                    break;
                                }
                            } catch (RuntimeException e) {
                                configOrErrorFromError = NameResolver.ConfigOrError.fromError(Status.UNKNOWN.withDescription("failed to pick service config choice").withCause(e));
                            }
                        }
                        configOrErrorFromError = mapMaybeChooseServiceConfig == null ? null : NameResolver.ConfigOrError.fromConfig(mapMaybeChooseServiceConfig);
                    } catch (IOException | RuntimeException e2) {
                        configOrErrorFromError = NameResolver.ConfigOrError.fromError(Status.UNKNOWN.withDescription("failed to parse TXT records").withCause(e2));
                    }
                    if (configOrErrorFromError != null) {
                        configOrErrorFromError2 = configOrErrorFromError.getError() != null ? NameResolver.ConfigOrError.fromError(configOrErrorFromError.getError()) : this.serviceConfigParser.parseServiceConfig((Map) configOrErrorFromError.getConfig());
                    }
                }
                internalResolutionResult.config = configOrErrorFromError2;
            }
            return internalResolutionResult;
        } catch (Exception e3) {
            internalResolutionResult.error = Status.UNAVAILABLE.withDescription("Unable to resolve host " + str).withCause(e3);
            return internalResolutionResult;
        }
    }

    public String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public ResourceResolver getResourceResolver() {
        String str = this.host;
        boolean z = false;
        if (enableJndi) {
            if ("localhost".equalsIgnoreCase(str)) {
                z = enableJndiLocalhost;
            } else if (!str.contains(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) {
                boolean z2 = true;
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '.') {
                        z2 &= cCharAt >= '0' && cCharAt <= '9';
                    }
                }
                z = !z2;
            }
        }
        if (!z || this.resourceResolver.get() == null) {
            return null;
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // io.grpc.NameResolver
    public String getServiceAuthority() {
        return this.authority;
    }

    @Override // io.grpc.NameResolver
    public final void refresh() {
        Preconditions.checkState(this.listener != null, "not started");
        resolve();
    }

    public final void resolve() {
        if (this.resolving || this.shutdown) {
            return;
        }
        long j = this.cacheTtlNanos;
        if (this.resolved) {
            if (j != 0) {
                if (j <= 0) {
                    return;
                }
                Stopwatch stopwatch = this.stopwatch;
                if ((stopwatch.isRunning ? System.nanoTime() - stopwatch.startTick : 0L) <= j) {
                    return;
                }
            }
        }
        this.resolving = true;
        Executor executor = this.executor;
        NameResolver.Listener2 listener2 = this.listener;
        Resolve resolve = new Resolve();
        resolve.this$0 = this;
        listener2.getClass();
        resolve.savedListener = listener2;
        VarHandle.storeStoreFence();
        executor.execute(resolve);
    }

    public final List resolveAddresses() {
        try {
            try {
                AddressResolver addressResolver = this.addressResolver;
                String str = this.host;
                ((JdkAddressResolver) addressResolver).getClass();
                List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
                ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new EquivalentAddressGroup(new InetSocketAddress((InetAddress) it.next(), this.port)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e) {
                Throwables.throwIfUnchecked(e);
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                logger.log(Level.FINE, "Address resolution failure", (Throwable) null);
            }
            throw th;
        }
    }

    public void setAddressResolver(AddressResolver addressResolver) {
        this.addressResolver = addressResolver;
    }

    public void setResourceResolver(ResourceResolver resourceResolver) {
        this.resourceResolver.set(resourceResolver);
    }

    @Override // io.grpc.NameResolver
    public final void shutdown() {
        if (this.shutdown) {
            return;
        }
        this.shutdown = true;
        Executor executor = this.executor;
        if (executor == null || !this.usingExecutorResource) {
            return;
        }
        SharedResourceHolder.release(this.executorResource, executor);
        this.executor = null;
    }

    @Override // io.grpc.NameResolver
    public final void start(NameResolver.Listener2 listener2) {
        Preconditions.checkState(this.listener == null, "already started");
        if (this.usingExecutorResource) {
            this.executor = (Executor) SharedResourceHolder.get(this.executorResource);
        }
        this.listener = listener2;
        resolve();
    }
}
