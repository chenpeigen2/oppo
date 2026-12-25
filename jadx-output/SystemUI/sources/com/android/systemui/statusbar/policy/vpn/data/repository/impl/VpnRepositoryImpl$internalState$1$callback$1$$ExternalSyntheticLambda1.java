package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.net.Network;
import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Network f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ VpnRepositoryImpl f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VpnRepositoryImpl.NetworkProperties networkProperties;
        Network network = this.f$0;
        String str = this.f$1;
        VpnRepositoryImpl vpnRepositoryImpl = this.f$2;
        VpnRepositoryImpl.VpnInternalState vpnInternalState = (VpnRepositoryImpl.VpnInternalState) obj;
        VpnRepositoryImpl.NetworkProperties networkProperties2 = vpnInternalState.getNetworkProperties().get(network);
        if (networkProperties2 == null || (networkProperties = VpnRepositoryImpl.NetworkProperties.copy$default(networkProperties2, str, false, 2)) == null) {
            networkProperties = new VpnRepositoryImpl.NetworkProperties(2, str, false);
        }
        Map<Network, VpnRepositoryImpl.NetworkProperties> mapPlus = MapsKt__MapsKt.plus(vpnInternalState.getNetworkProperties(), TuplesKt.to(network, networkProperties));
        return vpnInternalState.copy(mapPlus, VpnRepositoryImpl.access$computeVpnState(vpnRepositoryImpl, mapPlus));
    }
}
