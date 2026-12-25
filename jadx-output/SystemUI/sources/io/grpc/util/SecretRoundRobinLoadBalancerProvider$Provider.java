package io.grpc.util;

import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SecretRoundRobinLoadBalancerProvider$Provider extends LoadBalancerProvider {
    public static final /* synthetic */ int $r8$clinit = 0;

    @Override // io.grpc.LoadBalancerProvider
    public String getPolicyName() {
        return "round_robin";
    }

    @Override // io.grpc.LoadBalancerProvider
    public int getPriority() {
        return 5;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final LoadBalancer newLoadBalancer(ManagedChannelImpl.LbHelperImpl lbHelperImpl) {
        RoundRobinLoadBalancer roundRobinLoadBalancer = new RoundRobinLoadBalancer();
        roundRobinLoadBalancer.childLbStates = new LinkedHashMap();
        new PickFirstLoadBalancerProvider();
        roundRobinLoadBalancer.helper = lbHelperImpl;
        MultiChildLoadBalancer.logger.log(Level.FINE, "Created");
        new AtomicInteger(new Random().nextInt());
        return roundRobinLoadBalancer;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(Map map) {
        return NameResolver.ConfigOrError.fromConfig("no service config");
    }
}
