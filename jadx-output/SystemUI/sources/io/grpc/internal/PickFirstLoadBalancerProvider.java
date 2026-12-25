package io.grpc.internal;

import com.google.common.base.Platform;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.PickFirstLoadBalancer;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PickFirstLoadBalancerProvider extends LoadBalancerProvider {
    public static final boolean enableNewPickFirst;

    static {
        enableNewPickFirst = !Platform.stringIsNullOrEmpty(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"));
    }

    @Override // io.grpc.LoadBalancerProvider
    public String getPolicyName() {
        return "pick_first";
    }

    @Override // io.grpc.LoadBalancerProvider
    public int getPriority() {
        return 5;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final LoadBalancer newLoadBalancer(ManagedChannelImpl.LbHelperImpl lbHelperImpl) {
        if (!enableNewPickFirst) {
            PickFirstLoadBalancer pickFirstLoadBalancer = new PickFirstLoadBalancer();
            pickFirstLoadBalancer.helper = lbHelperImpl;
            VarHandle.storeStoreFence();
            return pickFirstLoadBalancer;
        }
        PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer = new PickFirstLeafLoadBalancer();
        pickFirstLeafLoadBalancer.subchannels = new HashMap();
        pickFirstLeafLoadBalancer.concludedState = ConnectivityState.IDLE;
        pickFirstLeafLoadBalancer.helper = lbHelperImpl;
        VarHandle.storeStoreFence();
        return pickFirstLeafLoadBalancer;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(Map map) {
        try {
            JsonUtil.getBoolean("shuffleAddressList", map);
            return NameResolver.ConfigOrError.fromConfig(new PickFirstLoadBalancer.PickFirstLoadBalancerConfig());
        } catch (RuntimeException e) {
            return NameResolver.ConfigOrError.fromError(Status.UNAVAILABLE.withCause(e).withDescription("Failed parsing configuration for " + this.getPolicyName()));
        }
    }
}
