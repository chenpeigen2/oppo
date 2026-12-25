package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VpnRepositoryImpl f$0;
    public /* synthetic */ VpnRepositoryImpl$internalState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        VpnRepositoryImpl vpnRepositoryImpl = this.f$0;
        vpnRepositoryImpl.connectivityManager.unregisterNetworkCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
