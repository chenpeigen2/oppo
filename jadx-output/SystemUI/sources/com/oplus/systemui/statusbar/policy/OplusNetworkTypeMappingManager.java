package com.oplus.systemui.statusbar.policy;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNetworkTypeMappingManager {
    public static final OplusNetworkTypeMappingManager INSTANCE = new OplusNetworkTypeMappingManager();
    private static volatile OplusNetworkTypeMappingProvider activeProvider;

    public final OplusNetworkTypeText getNetworkTypeText(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
        Map<String, OplusNetworkTypeText> mapProviderNetworkTypeMap;
        if (activeProvider == null) {
            activeProvider = OplusNetworkTypeMappingConfigurator.INSTANCE.createProvider();
        }
        String str = signalIcon$MobileIconGroup.name;
        OplusNetworkTypeMappingProvider oplusNetworkTypeMappingProvider = activeProvider;
        if (oplusNetworkTypeMappingProvider == null || (mapProviderNetworkTypeMap = ((OplusDefaultNetworkTypeMappingProvider) oplusNetworkTypeMappingProvider).providerNetworkTypeMap()) == null) {
            return null;
        }
        return mapProviderNetworkTypeMap.get(str);
    }
}
