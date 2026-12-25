package io.grpc.util;

import io.grpc.LoadBalancer;
import io.grpc.internal.ManagedChannelImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HealthProducerHelper extends ForwardingLoadBalancerHelper {
    public ManagedChannelImpl.LbHelperImpl delegate;

    @Override // io.grpc.util.ForwardingLoadBalancerHelper
    public final LoadBalancer.Helper delegate() {
        return this.delegate;
    }
}
