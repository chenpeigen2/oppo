package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.policy.BatteryController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemEventCoordinator$batteryStateListener$1 implements BatteryController.BatteryStateChangeCallback {
    public boolean plugged;
    public /* synthetic */ SystemEventCoordinator this$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        if (this.plugged != z) {
            this.plugged = z;
            if (z) {
                this.this$0.notifyPluggedIn(i);
            }
        }
    }
}
