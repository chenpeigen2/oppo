package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.ClientStreamTracer;
import io.grpc.NameResolver;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.PickSubchannelArgsImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LoadBalancer {
    public static final Attributes.Key ATTR_HEALTH_CHECKING_CONFIG = Attributes.Key.create("internal:health-checking-config");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FixedResultPicker extends SubchannelPicker {
        public PickResult result;

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final PickResult pickSubchannel(PickSubchannelArgsImpl pickSubchannelArgsImpl) {
            return this.result;
        }

        public final String toString() {
            return "FixedResultPicker(" + this.result + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Helper {
        public abstract String getAuthority();

        public ChannelCredentials getChannelCredentials() {
            ManagedChannelImpl.LbHelperImpl.DefaultChannelCreds defaultChannelCreds = (ManagedChannelImpl.LbHelperImpl.DefaultChannelCreds) getUnsafeChannelCredentials();
            defaultChannelCreds.getClass();
            return defaultChannelCreds;
        }

        public ChannelLogger getChannelLogger() {
            throw new UnsupportedOperationException();
        }

        public NameResolver.Args getNameResolverArgs() {
            throw new UnsupportedOperationException();
        }

        public NameResolverRegistry getNameResolverRegistry() {
            throw new UnsupportedOperationException();
        }

        public ScheduledExecutorService getScheduledExecutorService() {
            throw new UnsupportedOperationException();
        }

        public SynchronizationContext getSynchronizationContext() {
            throw new UnsupportedOperationException();
        }

        public ChannelCredentials getUnsafeChannelCredentials() {
            throw new UnsupportedOperationException();
        }

        public abstract void updateBalancingState(ConnectivityState connectivityState, SubchannelPicker subchannelPicker);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PickResult {
        public static final PickResult NO_RESULT = new PickResult(Status.OK, false);
        public final boolean drop;
        public final Status status;

        public PickResult(Status status, boolean z) {
            status.getClass();
            this.status = status;
            this.drop = z;
        }

        public static PickResult withError(Status status) {
            Preconditions.checkArgument(!status.isOk(), "error status shouldn't be OK");
            return new PickResult(status, false);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof PickResult)) {
                return false;
            }
            PickResult pickResult = (PickResult) obj;
            return Objects.equal(null, null) && Objects.equal(this.status, pickResult.status) && Objects.equal(null, null) && this.drop == pickResult.drop;
        }

        public Status getStatus() {
            return this.status;
        }

        public ClientStreamTracer.Factory getStreamTracerFactory() {
            return null;
        }

        public Subchannel getSubchannel() {
            return null;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{null, this.status, null, Boolean.valueOf(this.drop)});
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add((Object) null, "subchannel");
            stringHelper.add((Object) null, "streamTracerFactory");
            stringHelper.add(this.status, "status");
            stringHelper.add("drop", this.drop);
            return stringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResolvedAddresses {
        public List addresses;
        public Attributes attributes;
        public Object loadBalancingPolicyConfig;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public List addresses;
            public Attributes attributes;
            public Object loadBalancingPolicyConfig;

            public final ResolvedAddresses build() {
                List list = this.addresses;
                Attributes attributes = this.attributes;
                Object obj = this.loadBalancingPolicyConfig;
                ResolvedAddresses resolvedAddresses = new ResolvedAddresses();
                list.getClass();
                resolvedAddresses.addresses = Collections.unmodifiableList(new ArrayList(list));
                attributes.getClass();
                resolvedAddresses.attributes = attributes;
                resolvedAddresses.loadBalancingPolicyConfig = obj;
                VarHandle.storeStoreFence();
                return resolvedAddresses;
            }

            public Builder setAddresses(List<EquivalentAddressGroup> list) {
                this.addresses = list;
                return this;
            }

            public Builder setAttributes(Attributes attributes) {
                this.attributes = attributes;
                return this;
            }

            public Builder setLoadBalancingPolicyConfig(Object obj) {
                this.loadBalancingPolicyConfig = obj;
                return this;
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ResolvedAddresses)) {
                return false;
            }
            ResolvedAddresses resolvedAddresses = (ResolvedAddresses) obj;
            return Objects.equal(this.addresses, resolvedAddresses.addresses) && Objects.equal(this.attributes, resolvedAddresses.attributes) && Objects.equal(this.loadBalancingPolicyConfig, resolvedAddresses.loadBalancingPolicyConfig);
        }

        public List<EquivalentAddressGroup> getAddresses() {
            return this.addresses;
        }

        public Attributes getAttributes() {
            return this.attributes;
        }

        public Object getLoadBalancingPolicyConfig() {
            return this.loadBalancingPolicyConfig;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.addresses, this.attributes, this.loadBalancingPolicyConfig});
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add(this.addresses, "addresses");
            stringHelper.add(this.attributes, "attributes");
            stringHelper.add(this.loadBalancingPolicyConfig, "loadBalancingPolicyConfig");
            return stringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Subchannel {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SubchannelPicker {
        public abstract PickResult pickSubchannel(PickSubchannelArgsImpl pickSubchannelArgsImpl);
    }

    public abstract void handleNameResolutionError(Status status);

    public abstract void shutdown();
}
