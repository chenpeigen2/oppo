package io.grpc.internal;

import io.grpc.NameResolver;
import io.grpc.Status;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScParser extends NameResolver.ServiceConfigParser {
    public AutoConfiguredLoadBalancerFactory autoLoadBalancerFactory;
    public int maxHedgedAttemptsLimit;
    public int maxRetryAttemptsLimit;
    public boolean retryEnabled;

    @Override // io.grpc.NameResolver.ServiceConfigParser
    public final NameResolver.ConfigOrError parseServiceConfig(Map map) {
        List listUnwrapLoadBalancingConfigList;
        NameResolver.ConfigOrError configOrErrorFromError;
        try {
            AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = this.autoLoadBalancerFactory;
            Object config = null;
            if (map != null) {
                try {
                    listUnwrapLoadBalancingConfigList = ServiceConfigUtil.unwrapLoadBalancingConfigList(ServiceConfigUtil.getLoadBalancingConfigsFromServiceConfig(map));
                } catch (RuntimeException e) {
                    configOrErrorFromError = NameResolver.ConfigOrError.fromError(Status.UNKNOWN.withDescription("can't parse load balancer configuration").withCause(e));
                }
            } else {
                listUnwrapLoadBalancingConfigList = null;
            }
            configOrErrorFromError = (listUnwrapLoadBalancingConfigList == null || listUnwrapLoadBalancingConfigList.isEmpty()) ? null : ServiceConfigUtil.selectLbPolicyFromList(listUnwrapLoadBalancingConfigList, autoConfiguredLoadBalancerFactory.registry);
            if (configOrErrorFromError != null) {
                if (configOrErrorFromError.getError() != null) {
                    return NameResolver.ConfigOrError.fromError(configOrErrorFromError.getError());
                }
                config = configOrErrorFromError.getConfig();
            }
            return NameResolver.ConfigOrError.fromConfig(ManagedChannelServiceConfig.fromServiceConfig(map, this.retryEnabled, this.maxRetryAttemptsLimit, this.maxHedgedAttemptsLimit, config));
        } catch (RuntimeException e2) {
            return NameResolver.ConfigOrError.fromError(Status.UNKNOWN.withDescription("failed to parse service config").withCause(e2));
        }
    }
}
