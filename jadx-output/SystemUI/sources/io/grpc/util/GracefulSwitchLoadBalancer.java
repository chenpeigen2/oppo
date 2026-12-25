package io.grpc.util;

import com.google.common.base.MoreObjects;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import io.grpc.util.OutlierDetectionLoadBalancer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GracefulSwitchLoadBalancer extends LoadBalancer {
    public AnonymousClass1 currentLb;
    public AnonymousClass1 defaultBalancer;
    public OutlierDetectionLoadBalancer.ChildHelper helper;
    public AnonymousClass1 pendingLb;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.util.GracefulSwitchLoadBalancer$1, reason: invalid class name */
    public final class AnonymousClass1 extends LoadBalancer {
        public /* synthetic */ GracefulSwitchLoadBalancer this$0;

        @Override // io.grpc.LoadBalancer
        public final void handleNameResolutionError(Status status) {
            OutlierDetectionLoadBalancer.ChildHelper childHelper = this.this$0.helper;
            LoadBalancer.PickResult pickResultWithError = LoadBalancer.PickResult.withError(status);
            LoadBalancer.FixedResultPicker fixedResultPicker = new LoadBalancer.FixedResultPicker();
            fixedResultPicker.result = pickResultWithError;
            childHelper.updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, fixedResultPicker);
        }

        @Override // io.grpc.LoadBalancer
        public final void shutdown() {
        }
    }

    @Override // io.grpc.LoadBalancer
    public final void handleNameResolutionError(Status status) {
        AnonymousClass1 anonymousClass1 = this.pendingLb;
        if (anonymousClass1 == this.defaultBalancer) {
            anonymousClass1 = this.currentLb;
        }
        anonymousClass1.handleNameResolutionError(status);
    }

    @Override // io.grpc.LoadBalancer
    public final void shutdown() {
        this.pendingLb.getClass();
        this.currentLb.getClass();
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        AnonymousClass1 anonymousClass1 = this.pendingLb;
        if (anonymousClass1 == this.defaultBalancer) {
            anonymousClass1 = this.currentLb;
        }
        stringHelper.add(anonymousClass1, "delegate");
        return stringHelper.toString();
    }
}
