package io.grpc.internal;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Verify;
import com.google.common.base.VerifyException;
import com.oplus.compatui.FantasyWindowDBConstants;
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancerRegistry;
import io.grpc.NameResolver;
import io.grpc.Status;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServiceConfigUtil {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LbConfig {
        public String policyName;
        public Map rawConfigValue;

        public final boolean equals(Object obj) {
            if (!(obj instanceof LbConfig)) {
                return false;
            }
            LbConfig lbConfig = (LbConfig) obj;
            return this.policyName.equals(lbConfig.policyName) && this.rawConfigValue.equals(lbConfig.rawConfigValue);
        }

        public String getPolicyName() {
            return this.policyName;
        }

        public Map<String, ?> getRawConfigValue() {
            return this.rawConfigValue;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.policyName, this.rawConfigValue});
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add(this.policyName, "policyName");
            stringHelper.add(this.rawConfigValue, "rawConfigValue");
            return stringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PolicySelection {
        public Object config;
        public LoadBalancerProvider provider;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || PolicySelection.class != obj.getClass()) {
                return false;
            }
            PolicySelection policySelection = (PolicySelection) obj;
            return Objects.equal(this.provider, policySelection.provider) && Objects.equal(this.config, policySelection.config);
        }

        public Object getConfig() {
            return this.config;
        }

        public LoadBalancerProvider getProvider() {
            return this.provider;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.provider, this.config});
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add(this.provider, "provider");
            stringHelper.add(this.config, FantasyWindowDBConstants.ClientField.CONFIG);
            return stringHelper.toString();
        }
    }

    public static Set getListOfStatusCodesAsSet(String str, Map map) {
        Status.Code codeValueOf;
        List list = JsonUtil.getList(str, map);
        if (list == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(Status.Code.class);
        for (Object obj : list) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                Verify.verify(obj, ((double) iIntValue) == d.doubleValue(), "Status code %s is not integral");
                codeValueOf = Status.fromCodeValue(iIntValue).getCode();
                Verify.verify(obj, codeValueOf.value() == d.intValue(), "Status code %s is not valid");
            } else {
                if (!(obj instanceof String)) {
                    StringBuilder sb = new StringBuilder("Can not convert status code ");
                    sb.append(obj);
                    Class<?> cls = obj.getClass();
                    sb.append(" to Status.Code, because its type is ");
                    sb.append(cls);
                    throw new VerifyException(sb.toString());
                }
                try {
                    codeValueOf = Status.Code.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    throw new VerifyException(Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "Status code ", " is not valid"), e);
                }
            }
            enumSetNoneOf.add(codeValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    public static List getLoadBalancingConfigsFromServiceConfig(Map map) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List list = JsonUtil.getList("loadBalancingConfig", map);
            if (list == null) {
                list = null;
            } else {
                JsonUtil.checkObjectList(list);
            }
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty() && (string = JsonUtil.getString("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(string.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static NameResolver.ConfigOrError selectLbPolicyFromList(List list, LoadBalancerRegistry loadBalancerRegistry) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LbConfig lbConfig = (LbConfig) it.next();
            String policyName = lbConfig.getPolicyName();
            LoadBalancerProvider provider = loadBalancerRegistry.getProvider(policyName);
            if (provider != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(ServiceConfigUtil.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                NameResolver.ConfigOrError loadBalancingPolicyConfig = provider.parseLoadBalancingPolicyConfig(lbConfig.getRawConfigValue());
                if (loadBalancingPolicyConfig.getError() != null) {
                    return loadBalancingPolicyConfig;
                }
                Object config = loadBalancingPolicyConfig.getConfig();
                PolicySelection policySelection = new PolicySelection();
                policySelection.provider = provider;
                policySelection.config = config;
                return NameResolver.ConfigOrError.fromConfig(policySelection);
            }
            arrayList.add(policyName);
        }
        return NameResolver.ConfigOrError.fromError(Status.UNKNOWN.withDescription("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List unwrapLoadBalancingConfigList(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() != 1) {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
            String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
            Map object = JsonUtil.getObject(str, map);
            LbConfig lbConfig = new LbConfig();
            str.getClass();
            lbConfig.policyName = str;
            object.getClass();
            lbConfig.rawConfigValue = object;
            VarHandle.storeStoreFence();
            arrayList.add(lbConfig);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
