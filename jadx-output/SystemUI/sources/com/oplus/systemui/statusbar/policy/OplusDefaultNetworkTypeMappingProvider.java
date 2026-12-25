package com.oplus.systemui.statusbar.policy;

import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusDefaultNetworkTypeMappingProvider implements OplusNetworkTypeMappingProvider {
    public static final OplusDefaultNetworkTypeMappingProvider INSTANCE = new OplusDefaultNetworkTypeMappingProvider();
    private static final Lazy networkTypeMap$delegate = LazyKt__LazyJVMKt.lazy(new OplusDefaultNetworkTypeMappingProvider$$ExternalSyntheticLambda0());

    private final Map<String, OplusNetworkTypeText> getNetworkTypeMap() {
        return (Map) networkTypeMap$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusNetworkTypeMappingProvider
    public Map<String, OplusNetworkTypeText> providerNetworkTypeMap() {
        return getNetworkTypeMap();
    }
}
