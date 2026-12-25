package com.android.systemui.statusbar.policy.vpn.domain.interactor;

import com.android.systemui.statusbar.policy.vpn.data.repository.VpnRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VpnInteractor {
    private final StateFlow vpnState;

    public VpnInteractor(VpnRepository vpnRepository) {
        this.vpnState = vpnRepository.getVpnState();
    }

    public final StateFlow getVpnState() {
        return this.vpnState;
    }
}
