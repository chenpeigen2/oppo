package io.grpc.util;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.google.common.collect.ImmutableMap;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.Status;
import io.grpc.internal.ManagedChannelImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class MultiChildLoadBalancer extends LoadBalancer {
    public static final Logger logger = Logger.getLogger(MultiChildLoadBalancer.class.getName());
    public Map childLbStates;
    public ManagedChannelImpl.LbHelperImpl helper;
    public final LoadBalancerProvider pickFirstLbProvider;

    public Collection<Object> getChildLbStates() {
        return this.childLbStates.values();
    }

    public LoadBalancer.Helper getHelper() {
        return this.helper;
    }

    public ImmutableMap<Object, Object> getImmutableChildMap() {
        return ImmutableMap.copyOf(this.childLbStates);
    }

    public LoadBalancer.SubchannelPicker getInitialPicker() {
        LoadBalancer.PickResult pickResult = LoadBalancer.PickResult.NO_RESULT;
        LoadBalancer.FixedResultPicker fixedResultPicker = new LoadBalancer.FixedResultPicker();
        pickResult.getClass();
        fixedResultPicker.result = pickResult;
        return fixedResultPicker;
    }

    public List<Object> getReadyChildren() {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = getChildLbStates().iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        return arrayList;
    }

    @Override // io.grpc.LoadBalancer
    public final void handleNameResolutionError(Status status) {
        ManagedChannelImpl.LbHelperImpl lbHelperImpl = this.helper;
        LoadBalancer.PickResult pickResultWithError = LoadBalancer.PickResult.withError(status);
        LoadBalancer.FixedResultPicker fixedResultPicker = new LoadBalancer.FixedResultPicker();
        fixedResultPicker.result = pickResultWithError;
        VarHandle.storeStoreFence();
        lbHelperImpl.updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, fixedResultPicker);
    }

    @Override // io.grpc.LoadBalancer
    public final void shutdown() {
        logger.log(Level.INFO, "Shutdown");
        Iterator it = this.childLbStates.values().iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.childLbStates.clear();
    }
}
