package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.base.Verify;
import com.google.common.collect.ImmutableSet;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import io.grpc.InternalConfigSelector;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ManagedChannelServiceConfig {
    public final MethodInfo defaultMethodConfig;
    public final Map healthCheckingConfig;
    public final Object loadBalancingConfig;
    public final RetriableStream$Throttle retryThrottling;
    public final Map serviceMap;
    public final Map serviceMethodMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MethodInfo {
        public HedgingPolicy hedgingPolicy;
        public Integer maxInboundMessageSize;
        public Integer maxOutboundMessageSize;
        public RetryPolicy retryPolicy;
        public Long timeoutNanos;
        public Boolean waitForReady;

        public final boolean equals(Object obj) {
            if (!(obj instanceof MethodInfo)) {
                return false;
            }
            MethodInfo methodInfo = (MethodInfo) obj;
            return Objects.equal(this.timeoutNanos, methodInfo.timeoutNanos) && Objects.equal(this.waitForReady, methodInfo.waitForReady) && Objects.equal(this.maxInboundMessageSize, methodInfo.maxInboundMessageSize) && Objects.equal(this.maxOutboundMessageSize, methodInfo.maxOutboundMessageSize) && Objects.equal(this.retryPolicy, methodInfo.retryPolicy) && Objects.equal(this.hedgingPolicy, methodInfo.hedgingPolicy);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.timeoutNanos, this.waitForReady, this.maxInboundMessageSize, this.maxOutboundMessageSize, this.retryPolicy, this.hedgingPolicy});
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add(this.timeoutNanos, "timeoutNanos");
            stringHelper.add(this.waitForReady, "waitForReady");
            stringHelper.add(this.maxInboundMessageSize, "maxInboundMessageSize");
            stringHelper.add(this.maxOutboundMessageSize, "maxOutboundMessageSize");
            stringHelper.add(this.retryPolicy, "retryPolicy");
            stringHelper.add(this.hedgingPolicy, "hedgingPolicy");
            return stringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServiceConfigConvertedSelector extends InternalConfigSelector {
    }

    public ManagedChannelServiceConfig(MethodInfo methodInfo, Map map, Map map2, RetriableStream$Throttle retriableStream$Throttle, Object obj, Map map3) {
        this.defaultMethodConfig = methodInfo;
        this.serviceMethodMap = Collections.unmodifiableMap(new HashMap(map));
        this.serviceMap = Collections.unmodifiableMap(new HashMap(map2));
        this.retryThrottling = retriableStream$Throttle;
        this.loadBalancingConfig = obj;
        this.healthCheckingConfig = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.Map] */
    public static ManagedChannelServiceConfig fromServiceConfig(Map map, boolean z, int i, int i2, Object obj) {
        RetriableStream$Throttle retriableStream$Throttle;
        boolean z2;
        Iterator it;
        MethodInfo methodInfo;
        RetriableStream$Throttle retriableStream$Throttle2;
        boolean z3;
        Map map2;
        String str;
        HashMap map3;
        boolean z4;
        HashMap map4;
        RetryPolicy retryPolicy;
        HedgingPolicy hedgingPolicy;
        ?? r10;
        HashMap map5;
        Map object;
        RetriableStream$Throttle retriableStream$Throttle3;
        if (z) {
            if (map == null || (object = JsonUtil.getObject("retryThrottling", map)) == null) {
                retriableStream$Throttle3 = null;
            } else {
                float fFloatValue = JsonUtil.getNumberAsDouble("maxTokens", object).floatValue();
                float fFloatValue2 = JsonUtil.getNumberAsDouble("tokenRatio", object).floatValue();
                Preconditions.checkState(fFloatValue > 0.0f, "maxToken should be greater than zero");
                Preconditions.checkState(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
                retriableStream$Throttle3 = new RetriableStream$Throttle();
                AtomicInteger atomicInteger = new AtomicInteger();
                retriableStream$Throttle3.tokenRatio = (int) (fFloatValue2 * 1000.0f);
                int i3 = (int) (fFloatValue * 1000.0f);
                retriableStream$Throttle3.maxTokens = i3;
                atomicInteger.set(i3);
                VarHandle.storeStoreFence();
            }
            retriableStream$Throttle = retriableStream$Throttle3;
        } else {
            retriableStream$Throttle = null;
        }
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        Map object2 = map == null ? null : JsonUtil.getObject("healthCheckConfig", map);
        List list = JsonUtil.getList("methodConfig", map);
        if (list == null) {
            list = null;
        } else {
            JsonUtil.checkObjectList(list);
        }
        if (list == null) {
            return new ManagedChannelServiceConfig(null, map6, map7, retriableStream$Throttle, obj, object2);
        }
        Iterator it2 = list.iterator();
        MethodInfo methodInfo2 = null;
        while (it2.hasNext()) {
            Map map8 = (Map) it2.next();
            MethodInfo methodInfo3 = new MethodInfo();
            methodInfo3.timeoutNanos = JsonUtil.getStringAsDuration("timeout", map8);
            methodInfo3.waitForReady = JsonUtil.getBoolean("waitForReady", map8);
            Integer numberAsInteger = JsonUtil.getNumberAsInteger("maxResponseMessageBytes", map8);
            methodInfo3.maxInboundMessageSize = numberAsInteger;
            if (numberAsInteger != null) {
                Preconditions.checkArgument(numberAsInteger, numberAsInteger.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds");
            }
            Integer numberAsInteger2 = JsonUtil.getNumberAsInteger("maxRequestMessageBytes", map8);
            methodInfo3.maxOutboundMessageSize = numberAsInteger2;
            if (numberAsInteger2 != null) {
                Preconditions.checkArgument(numberAsInteger2, numberAsInteger2.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds");
            }
            Map object3 = z ? JsonUtil.getObject("retryPolicy", map8) : null;
            if (object3 == null) {
                it = it2;
                methodInfo = methodInfo2;
                map3 = map6;
                map4 = map7;
                retriableStream$Throttle2 = retriableStream$Throttle;
                map2 = object2;
                str = "maxAttempts must be greater than 1: %s";
                retryPolicy = null;
                z2 = true;
            } else {
                Integer numberAsInteger3 = JsonUtil.getNumberAsInteger("maxAttempts", object3);
                numberAsInteger3.getClass();
                z2 = true;
                int iIntValue = numberAsInteger3.intValue();
                Preconditions.checkArgument(iIntValue, "maxAttempts must be greater than 1: %s", iIntValue >= 2);
                int iMin = Math.min(iIntValue, i);
                Long stringAsDuration = JsonUtil.getStringAsDuration("initialBackoff", object3);
                stringAsDuration.getClass();
                it = it2;
                long jLongValue = stringAsDuration.longValue();
                methodInfo = methodInfo2;
                Preconditions.checkArgument("initialBackoffNanos must be greater than 0: %s", jLongValue, jLongValue > 0);
                Long stringAsDuration2 = JsonUtil.getStringAsDuration("maxBackoff", object3);
                stringAsDuration2.getClass();
                HashMap map9 = map6;
                long jLongValue2 = stringAsDuration2.longValue();
                if (jLongValue2 > 0) {
                    retriableStream$Throttle2 = retriableStream$Throttle;
                    z3 = true;
                } else {
                    retriableStream$Throttle2 = retriableStream$Throttle;
                    z3 = false;
                }
                map2 = object2;
                Preconditions.checkArgument("maxBackoff must be greater than 0: %s", jLongValue2, z3);
                Double numberAsDouble = JsonUtil.getNumberAsDouble("backoffMultiplier", object3);
                numberAsDouble.getClass();
                str = "maxAttempts must be greater than 1: %s";
                double dDoubleValue = numberAsDouble.doubleValue();
                if (dDoubleValue > 0.0d) {
                    map3 = map9;
                    z4 = true;
                } else {
                    map3 = map9;
                    z4 = false;
                }
                map4 = map7;
                Preconditions.checkArgument(numberAsDouble, z4, "backoffMultiplier must be greater than 0: %s");
                Long stringAsDuration3 = JsonUtil.getStringAsDuration("perAttemptRecvTimeout", object3);
                Preconditions.checkArgument(stringAsDuration3, stringAsDuration3 == null || stringAsDuration3.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s");
                Set listOfStatusCodesAsSet = ServiceConfigUtil.getListOfStatusCodesAsSet("retryableStatusCodes", object3);
                Verify.verify("retryableStatusCodes", listOfStatusCodesAsSet != null, "%s is required in retry policy");
                Verify.verify("retryableStatusCodes", !listOfStatusCodesAsSet.contains(Status.Code.OK), "%s must not contain OK");
                Preconditions.checkArgument((stringAsDuration3 == null && listOfStatusCodesAsSet.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
                retryPolicy = new RetryPolicy();
                retryPolicy.maxAttempts = iMin;
                retryPolicy.initialBackoffNanos = jLongValue;
                retryPolicy.maxBackoffNanos = jLongValue2;
                retryPolicy.backoffMultiplier = dDoubleValue;
                retryPolicy.perAttemptRecvTimeoutNanos = stringAsDuration3;
                retryPolicy.retryableStatusCodes = ImmutableSet.copyOf((Collection) listOfStatusCodesAsSet);
                VarHandle.storeStoreFence();
            }
            methodInfo3.retryPolicy = retryPolicy;
            Map object4 = z ? JsonUtil.getObject("hedgingPolicy", map8) : null;
            if (object4 == null) {
                hedgingPolicy = null;
            } else {
                Integer numberAsInteger4 = JsonUtil.getNumberAsInteger("maxAttempts", object4);
                numberAsInteger4.getClass();
                int iIntValue2 = numberAsInteger4.intValue();
                Preconditions.checkArgument(iIntValue2, str, iIntValue2 >= 2 ? z2 : false);
                int iMin2 = Math.min(iIntValue2, i2);
                Long stringAsDuration4 = JsonUtil.getStringAsDuration("hedgingDelay", object4);
                stringAsDuration4.getClass();
                long jLongValue3 = stringAsDuration4.longValue();
                Preconditions.checkArgument("hedgingDelay must not be negative: %s", jLongValue3, jLongValue3 >= 0 ? z2 : false);
                Set listOfStatusCodesAsSet2 = ServiceConfigUtil.getListOfStatusCodesAsSet("nonFatalStatusCodes", object4);
                if (listOfStatusCodesAsSet2 == null) {
                    listOfStatusCodesAsSet2 = Collections.unmodifiableSet(EnumSet.noneOf(Status.Code.class));
                } else {
                    Verify.verify("nonFatalStatusCodes", !listOfStatusCodesAsSet2.contains(Status.Code.OK), "%s must not contain OK");
                }
                hedgingPolicy = new HedgingPolicy();
                hedgingPolicy.maxAttempts = iMin2;
                hedgingPolicy.hedgingDelayNanos = jLongValue3;
                hedgingPolicy.nonFatalStatusCodes = ImmutableSet.copyOf((Collection) listOfStatusCodesAsSet2);
                VarHandle.storeStoreFence();
            }
            methodInfo3.hedgingPolicy = hedgingPolicy;
            VarHandle.storeStoreFence();
            List<Map> list2 = JsonUtil.getList(EarphoneController.COLUMN_NAME, map8);
            if (list2 == null) {
                list2 = null;
            } else {
                JsonUtil.checkObjectList(list2);
            }
            if (list2 == null || list2.isEmpty()) {
                map6 = map3;
                map7 = map4;
                it2 = it;
                methodInfo2 = methodInfo;
                retriableStream$Throttle = retriableStream$Throttle2;
                object2 = map2;
            } else {
                methodInfo2 = methodInfo;
                for (Map map10 : list2) {
                    String string = JsonUtil.getString("service", map10);
                    String string2 = JsonUtil.getString("method", map10);
                    if (Platform.stringIsNullOrEmpty(string)) {
                        Preconditions.checkArgument(string2, Platform.stringIsNullOrEmpty(string2), "missing service name for method %s");
                        Preconditions.checkArgument(map, methodInfo2 == null ? z2 : false, "Duplicate default method config in service config %s");
                        methodInfo2 = methodInfo3;
                        map5 = map3;
                        r10 = map4;
                    } else if (Platform.stringIsNullOrEmpty(string2)) {
                        r10 = map4;
                        Preconditions.checkArgument(string, !r10.containsKey(string), "Duplicate service %s");
                        r10.put(string, methodInfo3);
                        map5 = map3;
                    } else {
                        r10 = map4;
                        String strGenerateFullMethodName = MethodDescriptor.generateFullMethodName(string, string2);
                        map5 = map3;
                        Preconditions.checkArgument(strGenerateFullMethodName, !map5.containsKey(strGenerateFullMethodName), "Duplicate method name %s");
                        map5.put(strGenerateFullMethodName, methodInfo3);
                    }
                    map3 = map5;
                    map4 = r10;
                }
                it2 = it;
                retriableStream$Throttle = retriableStream$Throttle2;
                object2 = map2;
                map6 = map3;
                map7 = map4;
            }
        }
        return new ManagedChannelServiceConfig(methodInfo2, map6, map7, retriableStream$Throttle, obj, object2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ManagedChannelServiceConfig.class == obj.getClass()) {
            ManagedChannelServiceConfig managedChannelServiceConfig = (ManagedChannelServiceConfig) obj;
            if (Objects.equal(this.defaultMethodConfig, managedChannelServiceConfig.defaultMethodConfig) && Objects.equal(this.serviceMethodMap, managedChannelServiceConfig.serviceMethodMap) && Objects.equal(this.serviceMap, managedChannelServiceConfig.serviceMap) && Objects.equal(this.retryThrottling, managedChannelServiceConfig.retryThrottling) && Objects.equal(this.loadBalancingConfig, managedChannelServiceConfig.loadBalancingConfig)) {
                return true;
            }
        }
        return false;
    }

    public InternalConfigSelector getDefaultConfigSelector() {
        if (this.serviceMap.isEmpty() && this.serviceMethodMap.isEmpty() && this.defaultMethodConfig == null) {
            return null;
        }
        return new ServiceConfigConvertedSelector();
    }

    public Map<String, ?> getHealthCheckingConfig() {
        return this.healthCheckingConfig;
    }

    public Object getLoadBalancingConfig() {
        return this.loadBalancingConfig;
    }

    public RetriableStream$Throttle getRetryThrottling() {
        return this.retryThrottling;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.defaultMethodConfig, this.serviceMethodMap, this.serviceMap, this.retryThrottling, this.loadBalancingConfig});
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.defaultMethodConfig, "defaultMethodConfig");
        stringHelper.add(this.serviceMethodMap, "serviceMethodMap");
        stringHelper.add(this.serviceMap, "serviceMap");
        stringHelper.add(this.retryThrottling, "retryThrottling");
        stringHelper.add(this.loadBalancingConfig, "loadBalancingConfig");
        return stringHelper.toString();
    }
}
