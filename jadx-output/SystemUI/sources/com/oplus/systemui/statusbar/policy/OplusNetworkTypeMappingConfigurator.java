package com.oplus.systemui.statusbar.policy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNetworkTypeMappingConfigurator {
    public static final OplusNetworkTypeMappingConfigurator INSTANCE = new OplusNetworkTypeMappingConfigurator();

    public final OplusNetworkTypeMappingProvider createProvider() {
        return OplusDefaultNetworkTypeMappingProvider.INSTANCE;
    }
}
