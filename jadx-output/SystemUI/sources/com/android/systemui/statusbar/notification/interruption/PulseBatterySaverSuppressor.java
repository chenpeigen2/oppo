package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PulseBatterySaverSuppressor extends VisualInterruptionCondition {
    private final BatteryController batteryController;

    public PulseBatterySaverSuppressor(BatteryController batteryController) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PULSE), "pulse disabled by battery saver");
        this.batteryController = batteryController;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return ((BatteryControllerImpl) this.batteryController).mAodPowerSave;
    }
}
