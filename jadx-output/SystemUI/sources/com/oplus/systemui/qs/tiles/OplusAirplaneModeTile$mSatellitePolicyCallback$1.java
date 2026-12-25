package com.oplus.systemui.qs.tiles;

import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAirplaneModeTile$mSatellitePolicyCallback$1 implements SatellitePolicy.IConnectionCallback {
    public /* synthetic */ OplusAirplaneModeTile this$0;

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public /* bridge */ /* synthetic */ void onCarrierNameChanged(String str) {
        super.onCarrierNameChanged(str);
    }

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public final void onSatelliteConnected() {
        this.this$0.refreshState(null);
    }

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public final void onSatelliteDisConnected() {
        this.this$0.refreshState(null);
    }
}
