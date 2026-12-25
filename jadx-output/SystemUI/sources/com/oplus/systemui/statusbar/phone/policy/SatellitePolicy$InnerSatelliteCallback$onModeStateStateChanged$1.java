package com.oplus.systemui.statusbar.phone.policy;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SatellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1 implements Runnable {
    public /* synthetic */ boolean $enable;
    public /* synthetic */ int $mode;
    public /* synthetic */ SatellitePolicy this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$mode;
        boolean z = this.$enable;
        boolean z2 = this.this$0.satelliteEnable;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onModeStateStateChanged mode: ", i, ", enable: ", ", old: ", z);
        sbM.append(z2);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SatellitePolicy", sbM.toString(), null, 8);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SatellitePolicy", KeyguardLogger$$ExternalSyntheticOutline0.m("slot = ", this.this$0.slot, "R.drawable.stat_satellite_icon = ", R.drawable.stat_satellite_icon), null, 8);
        boolean z3 = this.$enable;
        SatellitePolicy satellitePolicy = this.this$0;
        if (z3 != satellitePolicy.satelliteEnable) {
            satellitePolicy.satelliteEnable = z3;
            ((StatusBarIconControllerImpl) satellitePolicy.statusBarIconController).setIcon(this.this$0.slot, R.drawable.stat_satellite_icon, this.this$0.context.getResources().getString(R.string.accessibility_type_satellite_network));
            ((StatusBarIconControllerImpl) this.this$0.statusBarIconController).setIconVisibility(this.this$0.slot, this.this$0.satelliteEnable);
            this.this$0.oplusPolicyObserver.notifyChanged();
        }
    }
}
