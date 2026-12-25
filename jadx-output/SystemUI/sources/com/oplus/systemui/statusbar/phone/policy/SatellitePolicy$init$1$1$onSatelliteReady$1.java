package com.oplus.systemui.statusbar.phone.policy;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SatellitePolicy$init$1$1$onSatelliteReady$1 implements Runnable {
    public /* synthetic */ int $type;
    public /* synthetic */ SatellitePolicy this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SatellitePolicy", KeyguardLogger$$ExternalSyntheticOutline0.m("onSatelliteReady type: ", this.$type, ", ", this.this$0.satelliteReady), null, 8);
        boolean z = this.$type == 0;
        SatellitePolicy satellitePolicy = this.this$0;
        if (satellitePolicy.satelliteReady != z) {
            satellitePolicy.satelliteReady = z;
            CopyOnWriteArrayList<SatellitePolicy.IConnectionCallback> copyOnWriteArrayList = satellitePolicy.callbacks;
            SatellitePolicy satellitePolicy2 = this.this$0;
            for (SatellitePolicy.IConnectionCallback iConnectionCallback : copyOnWriteArrayList) {
                if (satellitePolicy2.satelliteReady) {
                    if (iConnectionCallback != null) {
                        iConnectionCallback.onSatelliteConnected();
                    }
                } else if (iConnectionCallback != null) {
                    iConnectionCallback.onSatelliteDisConnected();
                }
            }
        }
    }
}
