package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.NameResolver;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ManagedChannelBuilder {
    public abstract ManagedChannel build();

    public abstract ManagedChannelBuilder compressorRegistry(CompressorRegistry compressorRegistry);

    public abstract ManagedChannelBuilder decompressorRegistry(DecompressorRegistry decompressorRegistry);

    public abstract ManagedChannelBuilder defaultLoadBalancingPolicy(String str);

    public abstract ManagedChannelBuilder defaultServiceConfig(Map map);

    public abstract ManagedChannelBuilder directExecutor();

    public abstract ManagedChannelBuilder disableRetry();

    public abstract ManagedChannelBuilder disableServiceConfigLookUp();

    public ManagedChannelBuilder enableFullStreamDecompression() {
        throw new UnsupportedOperationException();
    }

    public abstract ManagedChannelBuilder enableRetry();

    public abstract ManagedChannelBuilder executor(Executor executor);

    public abstract ManagedChannelBuilder idleTimeout(long j, TimeUnit timeUnit);

    public abstract ManagedChannelBuilder intercept(List list);

    public abstract ManagedChannelBuilder intercept(ClientInterceptor... clientInterceptorArr);

    public abstract ManagedChannelBuilder maxHedgedAttempts(int i);

    public ManagedChannelBuilder maxInboundMessageSize(int i) {
        Preconditions.checkArgument(i >= 0, "bytes must be >= 0");
        return this;
    }

    public abstract ManagedChannelBuilder maxRetryAttempts(int i);

    public abstract ManagedChannelBuilder maxTraceEvents(int i);

    public abstract ManagedChannelBuilder nameResolverFactory(NameResolver.Factory factory);

    public abstract ManagedChannelBuilder offloadExecutor(Executor executor);

    public abstract ManagedChannelBuilder overrideAuthority(String str);

    public abstract ManagedChannelBuilder perRpcBufferLimit(long j);

    public abstract ManagedChannelBuilder proxyDetector(ProxyDetector proxyDetector);

    public abstract ManagedChannelBuilder retryBufferSize(long j);

    public ManagedChannelBuilder setBinaryLog(BinaryLog binaryLog) {
        throw new UnsupportedOperationException();
    }

    public abstract ManagedChannelBuilder userAgent(String str);
}
