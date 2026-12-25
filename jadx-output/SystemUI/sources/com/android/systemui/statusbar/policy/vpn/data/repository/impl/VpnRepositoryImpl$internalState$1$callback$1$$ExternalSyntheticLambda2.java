package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.net.Network;
import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Network f$0;
    public /* synthetic */ VpnRepositoryImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Network network = this.f$0;
        VpnRepositoryImpl vpnRepositoryImpl = this.f$1;
        VpnRepositoryImpl.VpnInternalState vpnInternalState = (VpnRepositoryImpl.VpnInternalState) obj;
        Map<Network, VpnRepositoryImpl.NetworkProperties> mapMinus = MapsKt__MapsKt.minus(vpnInternalState.getNetworkProperties(), network);
        return vpnInternalState.copy(mapMinus, VpnRepositoryImpl.access$computeVpnState(vpnRepositoryImpl, mapMinus));
    }
}
