package com.android.keyguard;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.statusbar.policy.BatteryController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$batteryCallback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        ClockController clock;
        ClockEventController clockEventController = this.this$0;
        if (!clockEventController.isPreview && clockEventController.isKeyguardVisible && !clockEventController.isCharging && z2 && (clock = clockEventController.getClock()) != null) {
            clock.getSmallClock().getAnimations().charge();
            clock.getLargeClock().getAnimations().charge();
        }
        clockEventController.isCharging = z2;
    }
}
