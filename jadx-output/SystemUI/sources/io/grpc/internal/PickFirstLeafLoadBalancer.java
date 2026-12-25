package io.grpc.internal;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.google.common.base.MoreObjects;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import io.grpc.internal.ManagedChannelImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PickFirstLeafLoadBalancer extends LoadBalancer {
    public ConnectivityState concludedState;
    public ManagedChannelImpl.LbHelperImpl helper;
    public Map subchannels;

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

    static {
        Logger.getLogger(PickFirstLeafLoadBalancer.class.getName());
    }

    public ConnectivityState getConcludedConnectivityState() {
        return this.concludedState;
    }

    @Override // io.grpc.LoadBalancer
    public final void handleNameResolutionError(Status status) {
        Iterator it = this.subchannels.values().iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.subchannels.clear();
        LoadBalancer.PickResult pickResultWithError = LoadBalancer.PickResult.withError(status);
        Picker picker = new Picker();
        picker.result = pickResultWithError;
        VarHandle.storeStoreFence();
        ConnectivityState connectivityState = ConnectivityState.TRANSIENT_FAILURE;
        this.concludedState = connectivityState;
        this.helper.updateBalancingState(connectivityState, picker);
    }

    @Override // io.grpc.LoadBalancer
    public final void shutdown() {
        Iterator it = this.subchannels.values().iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.subchannels.clear();
    }
}
