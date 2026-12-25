package io.grpc;

import com.google.common.base.MoreObjects;
import com.heytap.accessory.constant.AFConstants;
import io.grpc.NameResolver;
import io.grpc.internal.ManagedChannelImpl;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LoadBalancerProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnknownConfig {
        public final String toString() {
            return "service config is unused";
        }
    }

    static {
        NameResolver.ConfigOrError.fromConfig(new UnknownConfig());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public abstract String getPolicyName();

    public abstract int getPriority();

    public abstract LoadBalancer newLoadBalancer(ManagedChannelImpl.LbHelperImpl lbHelperImpl);

    public abstract NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(Map map);

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(getPolicyName(), "policy");
        stringHelper.add(getPriority(), AFConstants.EXTRA_PRIORITY);
        stringHelper.add("available", true);
        return stringHelper.toString();
    }
}
