package com.oplus.keyguard;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusEmergencyButtonExImpl$satellitePolicyCallback$1 implements SatellitePolicy.IConnectionCallback {
    public /* synthetic */ OplusEmergencyButtonExImpl this$0;

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public final void onCarrierNameChanged(String str) {
    }

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public final void onSatelliteConnected() {
    }

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public final void onSatelliteDisConnected() {
    }

    @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
    public final void onServiceStateChanged(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onServiceStateChanged ", "OplusEmergencyButtonExImpl", z);
        this.this$0.inservice = z;
    }
}
