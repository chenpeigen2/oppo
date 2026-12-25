package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.Attributes;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.Status;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.ServiceConfigUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoConfiguredLoadBalancerFactory {
    public String defaultPolicy;
    public LoadBalancerRegistry registry;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AutoConfiguredLoadBalancer {
        public LoadBalancer delegate;
        public LoadBalancerProvider delegateProvider;
        public ManagedChannelImpl.LbHelperImpl helper;
        public /* synthetic */ AutoConfiguredLoadBalancerFactory this$0;

        public LoadBalancer getDelegate() {
            return this.delegate;
        }

        public LoadBalancerProvider getDelegateProvider() {
            return this.delegateProvider;
        }

        public void setDelegate(LoadBalancer loadBalancer) {
            this.delegate = loadBalancer;
        }

        public final Status tryAcceptResolvedAddresses(LoadBalancer.ResolvedAddresses resolvedAddresses) {
            ManagedChannelImpl.LbHelperImpl lbHelperImpl = this.helper;
            ServiceConfigUtil.PolicySelection policySelection = (ServiceConfigUtil.PolicySelection) resolvedAddresses.getLoadBalancingPolicyConfig();
            if (policySelection == null) {
                try {
                    AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = this.this$0;
                    String str = autoConfiguredLoadBalancerFactory.defaultPolicy;
                    LoadBalancerProvider provider = autoConfiguredLoadBalancerFactory.registry.getProvider(str);
                    if (provider == null) {
                        throw new PolicyException("Trying to load '" + str + "' because using default policy, but it's unavailable", 0);
                    }
                    ServiceConfigUtil.PolicySelection policySelection2 = new ServiceConfigUtil.PolicySelection();
                    policySelection2.provider = provider;
                    policySelection2.config = null;
                    VarHandle.storeStoreFence();
                    policySelection = policySelection2;
                } catch (PolicyException e) {
                    Status statusWithDescription = Status.INTERNAL.withDescription(e.getMessage());
                    FailingPicker failingPicker = new FailingPicker();
                    failingPicker.failure = statusWithDescription;
                    VarHandle.storeStoreFence();
                    lbHelperImpl.updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, failingPicker);
                    this.delegate.shutdown();
                    this.delegateProvider = null;
                    this.delegate = new NoopLoadBalancer();
                    return Status.OK;
                }
            }
            Object obj = policySelection.config;
            LoadBalancerProvider loadBalancerProvider = policySelection.provider;
            if (this.delegateProvider == null || !loadBalancerProvider.getPolicyName().equals(this.delegateProvider.getPolicyName())) {
                lbHelperImpl.updateBalancingState(ConnectivityState.CONNECTING, new EmptyPicker());
                this.delegate.shutdown();
                this.delegateProvider = loadBalancerProvider;
                LoadBalancer loadBalancer = this.delegate;
                this.delegate = loadBalancerProvider.newLoadBalancer(lbHelperImpl);
                lbHelperImpl.getChannelLogger().log(ChannelLogger.ChannelLogLevel.INFO, "Load balancer changed from {0} to {1}", loadBalancer.getClass().getSimpleName(), this.delegate.getClass().getSimpleName());
            }
            if (obj != null) {
                lbHelperImpl.getChannelLogger().log(ChannelLogger.ChannelLogLevel.DEBUG, "Load-balancing config: {0}", obj);
            }
            LoadBalancer delegate = getDelegate();
            LoadBalancer.ResolvedAddresses.Builder builder = new LoadBalancer.ResolvedAddresses.Builder();
            builder.attributes = Attributes.EMPTY;
            return delegate.acceptResolvedAddresses(builder.setAddresses(resolvedAddresses.getAddresses()).setAttributes(resolvedAddresses.getAttributes()).setLoadBalancingPolicyConfig(obj).build());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmptyPicker extends LoadBalancer.SubchannelPicker {
        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult pickSubchannel(PickSubchannelArgsImpl pickSubchannelArgsImpl) {
            return LoadBalancer.PickResult.NO_RESULT;
        }

        public final String toString() {
            return new MoreObjects.ToStringHelper(EmptyPicker.class.getSimpleName()).toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FailingPicker extends LoadBalancer.SubchannelPicker {
        public Status failure;

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult pickSubchannel(PickSubchannelArgsImpl pickSubchannelArgsImpl) {
            return LoadBalancer.PickResult.withError(this.failure);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoopLoadBalancer extends LoadBalancer {
        @Override // io.grpc.LoadBalancer
        public final void handleNameResolutionError(Status status) {
        }

        @Override // io.grpc.LoadBalancer
        public final void shutdown() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class PolicyException extends Exception {
        private static final long serialVersionUID = 1;

        public /* synthetic */ PolicyException(String str, int i) {
            this(str);
        }

        private PolicyException(String str) {
            super(str);
        }
    }
}
