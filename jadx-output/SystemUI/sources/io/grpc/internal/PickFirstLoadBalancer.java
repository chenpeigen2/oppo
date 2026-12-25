package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import io.grpc.internal.ManagedChannelImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PickFirstLoadBalancer extends LoadBalancer {
    public ManagedChannelImpl.LbHelperImpl helper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PickFirstLoadBalancerConfig {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Picker extends LoadBalancer.SubchannelPicker {
        public LoadBalancer.PickResult result;

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult pickSubchannel(PickSubchannelArgsImpl pickSubchannelArgsImpl) {
            return this.result;
        }

        public final String toString() {
            MoreObjects.ToStringHelper toStringHelper = new MoreObjects.ToStringHelper(Picker.class.getSimpleName());
            toStringHelper.add(this.result, "result");
            return toStringHelper.toString();
        }
    }

    @Override // io.grpc.LoadBalancer
    public final void handleNameResolutionError(Status status) {
        LoadBalancer.PickResult pickResultWithError = LoadBalancer.PickResult.withError(status);
        Picker picker = new Picker();
        picker.result = pickResultWithError;
        VarHandle.storeStoreFence();
        this.helper.updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, picker);
    }

    @Override // io.grpc.LoadBalancer
    public final void shutdown() {
    }
}
