package io.grpc.util;

import com.google.common.base.Preconditions;
import io.grpc.ChannelLogger;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.JsonUtil;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.ServiceConfigUtil;
import io.grpc.util.GracefulSwitchLoadBalancer;
import io.grpc.util.OutlierDetectionLoadBalancer;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OutlierDetectionLoadBalancerProvider extends LoadBalancerProvider {
    public static NameResolver.ConfigOrError parseLoadBalancingPolicyConfigInternal(Map map) {
        Long stringAsDuration = JsonUtil.getStringAsDuration("interval", map);
        Long stringAsDuration2 = JsonUtil.getStringAsDuration("baseEjectionTime", map);
        Long stringAsDuration3 = JsonUtil.getStringAsDuration("maxEjectionTime", map);
        Integer numberAsInteger = JsonUtil.getNumberAsInteger("maxEjectionPercentage", map);
        OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.Builder builder = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.Builder();
        if (stringAsDuration != null) {
            builder.setIntervalNanos(stringAsDuration);
        }
        if (stringAsDuration2 != null) {
            builder.setBaseEjectionTimeNanos(stringAsDuration2);
        }
        if (stringAsDuration3 != null) {
            builder.setMaxEjectionTimeNanos(stringAsDuration3);
        }
        if (numberAsInteger != null) {
            builder.setMaxEjectionPercent(numberAsInteger);
        }
        Map object = JsonUtil.getObject("successRateEjection", map);
        if (object != null) {
            OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder builder2 = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder();
            Integer numberAsInteger2 = JsonUtil.getNumberAsInteger("stdevFactor", object);
            Integer numberAsInteger3 = JsonUtil.getNumberAsInteger("enforcementPercentage", object);
            Integer numberAsInteger4 = JsonUtil.getNumberAsInteger("minimumHosts", object);
            Integer numberAsInteger5 = JsonUtil.getNumberAsInteger("requestVolume", object);
            if (numberAsInteger2 != null) {
                builder2.setStdevFactor(numberAsInteger2);
            }
            if (numberAsInteger3 != null) {
                builder2.setEnforcementPercentage(numberAsInteger3);
            }
            if (numberAsInteger4 != null) {
                builder2.setMinimumHosts(numberAsInteger4);
            }
            if (numberAsInteger5 != null) {
                builder2.setRequestVolume(numberAsInteger5);
            }
            builder.setSuccessRateEjection(new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection());
        }
        Map object2 = JsonUtil.getObject("failurePercentageEjection", map);
        if (object2 != null) {
            OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder builder3 = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder();
            Integer numberAsInteger6 = JsonUtil.getNumberAsInteger("threshold", object2);
            Integer numberAsInteger7 = JsonUtil.getNumberAsInteger("enforcementPercentage", object2);
            Integer numberAsInteger8 = JsonUtil.getNumberAsInteger("minimumHosts", object2);
            Integer numberAsInteger9 = JsonUtil.getNumberAsInteger("requestVolume", object2);
            if (numberAsInteger6 != null) {
                builder3.setThreshold(numberAsInteger6);
            }
            if (numberAsInteger7 != null) {
                builder3.setEnforcementPercentage(numberAsInteger7);
            }
            if (numberAsInteger8 != null) {
                builder3.setMinimumHosts(numberAsInteger8);
            }
            if (numberAsInteger9 != null) {
                builder3.setRequestVolume(numberAsInteger9);
            }
            builder.setFailurePercentageEjection(new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection());
        }
        List list = JsonUtil.getList("childPolicy", map);
        if (list == null) {
            list = null;
        } else {
            JsonUtil.checkObjectList(list);
        }
        List listUnwrapLoadBalancingConfigList = ServiceConfigUtil.unwrapLoadBalancingConfigList(list);
        if (listUnwrapLoadBalancingConfigList == null || listUnwrapLoadBalancingConfigList.isEmpty()) {
            return NameResolver.ConfigOrError.fromError(Status.INTERNAL.withDescription("No child policy in outlier_detection_experimental LB policy: " + map));
        }
        NameResolver.ConfigOrError configOrErrorSelectLbPolicyFromList = ServiceConfigUtil.selectLbPolicyFromList(listUnwrapLoadBalancingConfigList, LoadBalancerRegistry.getDefaultRegistry());
        if (configOrErrorSelectLbPolicyFromList.getError() != null) {
            return configOrErrorSelectLbPolicyFromList;
        }
        builder.setChildPolicy((ServiceConfigUtil.PolicySelection) configOrErrorSelectLbPolicyFromList.getConfig());
        Preconditions.checkState(builder.childPolicy != null);
        return NameResolver.ConfigOrError.fromConfig(new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig());
    }

    @Override // io.grpc.LoadBalancerProvider
    public String getPolicyName() {
        return "outlier_detection_experimental";
    }

    @Override // io.grpc.LoadBalancerProvider
    public int getPriority() {
        return 5;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final LoadBalancer newLoadBalancer(ManagedChannelImpl.LbHelperImpl lbHelperImpl) {
        OutlierDetectionLoadBalancer outlierDetectionLoadBalancer = new OutlierDetectionLoadBalancer();
        ChannelLogger channelLogger = lbHelperImpl.getChannelLogger();
        OutlierDetectionLoadBalancer.ChildHelper childHelper = new OutlierDetectionLoadBalancer.ChildHelper();
        HealthProducerHelper healthProducerHelper = new HealthProducerHelper();
        healthProducerHelper.delegate = lbHelperImpl;
        VarHandle.storeStoreFence();
        childHelper.delegate = healthProducerHelper;
        VarHandle.storeStoreFence();
        outlierDetectionLoadBalancer.childHelper = childHelper;
        GracefulSwitchLoadBalancer gracefulSwitchLoadBalancer = new GracefulSwitchLoadBalancer();
        GracefulSwitchLoadBalancer.AnonymousClass1 anonymousClass1 = new GracefulSwitchLoadBalancer.AnonymousClass1();
        anonymousClass1.this$0 = gracefulSwitchLoadBalancer;
        VarHandle.storeStoreFence();
        gracefulSwitchLoadBalancer.defaultBalancer = anonymousClass1;
        gracefulSwitchLoadBalancer.currentLb = anonymousClass1;
        gracefulSwitchLoadBalancer.pendingLb = anonymousClass1;
        gracefulSwitchLoadBalancer.helper = childHelper;
        VarHandle.storeStoreFence();
        outlierDetectionLoadBalancer.switchLb = gracefulSwitchLoadBalancer;
        new HashMap();
        lbHelperImpl.getSynchronizationContext().getClass();
        lbHelperImpl.getScheduledExecutorService().getClass();
        channelLogger.log(ChannelLogger.ChannelLogLevel.DEBUG, "OutlierDetection lb created.");
        VarHandle.storeStoreFence();
        return outlierDetectionLoadBalancer;
    }

    @Override // io.grpc.LoadBalancerProvider
    public final NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(Map map) {
        try {
            return parseLoadBalancingPolicyConfigInternal(map);
        } catch (RuntimeException e) {
            return NameResolver.ConfigOrError.fromError(Status.UNAVAILABLE.withCause(e).withDescription("Failed parsing configuration for " + this.getPolicyName()));
        }
    }
}
