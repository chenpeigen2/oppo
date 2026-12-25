package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import io.grpc.NameResolver;
import io.grpc.NameResolverProvider;
import io.grpc.ProxyDetector;
import io.grpc.SynchronizationContext;
import io.grpc.internal.DnsNameResolver;
import io.grpc.internal.GrpcUtil;
import java.lang.invoke.VarHandle;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DnsNameResolverProvider extends NameResolverProvider {
    public static final boolean IS_ANDROID;

    static {
        boolean z = false;
        try {
            Class.forName("android.app.Application", false, DnsNameResolverProvider.class.getClassLoader());
            z = true;
        } catch (Exception unused) {
        }
        IS_ANDROID = z;
    }

    @Override // io.grpc.NameResolver.Factory
    public String getDefaultScheme() {
        return "dns";
    }

    @Override // io.grpc.NameResolverProvider
    public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // io.grpc.NameResolver.Factory
    public final NameResolver newNameResolver(URI uri, NameResolver.Args args) throws NumberFormatException {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        path.getClass();
        Preconditions.checkArgument(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        String strSubstring = path.substring(1);
        uri.getAuthority();
        GrpcUtil.AnonymousClass3 anonymousClass3 = GrpcUtil.SHARED_CHANNEL_EXECUTOR;
        Stopwatch stopwatch = new Stopwatch();
        stopwatch.ticker = Ticker.SYSTEM_TICKER;
        VarHandle.storeStoreFence();
        boolean z = IS_ANDROID;
        DnsNameResolver dnsNameResolver = new DnsNameResolver();
        dnsNameResolver.random = new Random();
        dnsNameResolver.addressResolver = DnsNameResolver.JdkAddressResolver.INSTANCE;
        dnsNameResolver.resourceResolver = new AtomicReference();
        args.getClass();
        dnsNameResolver.executorResource = anonymousClass3;
        URI uriCreate = URI.create("//".concat(strSubstring));
        Preconditions.checkArgument(strSubstring, uriCreate.getHost() != null, "Invalid DNS name: %s");
        String authority = uriCreate.getAuthority();
        authority.getClass();
        dnsNameResolver.authority = authority;
        dnsNameResolver.host = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            dnsNameResolver.port = args.getDefaultPort();
        } else {
            dnsNameResolver.port = uriCreate.getPort();
        }
        ProxyDetector proxyDetector = args.getProxyDetector();
        proxyDetector.getClass();
        dnsNameResolver.proxyDetector = proxyDetector;
        long nanos = 0;
        if (!z) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j = 30;
            if (property != null) {
                try {
                    j = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    DnsNameResolver.logger.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            nanos = j > 0 ? TimeUnit.SECONDS.toNanos(j) : j;
        }
        dnsNameResolver.cacheTtlNanos = nanos;
        dnsNameResolver.stopwatch = stopwatch;
        SynchronizationContext synchronizationContext = args.getSynchronizationContext();
        synchronizationContext.getClass();
        dnsNameResolver.syncContext = synchronizationContext;
        Executor offloadExecutor = args.getOffloadExecutor();
        dnsNameResolver.executor = offloadExecutor;
        dnsNameResolver.usingExecutorResource = offloadExecutor == null;
        NameResolver.ServiceConfigParser serviceConfigParser = args.getServiceConfigParser();
        serviceConfigParser.getClass();
        dnsNameResolver.serviceConfigParser = serviceConfigParser;
        VarHandle.storeStoreFence();
        return dnsNameResolver;
    }
}
