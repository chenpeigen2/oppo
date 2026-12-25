package com.android.systemui.charging;

import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ WiredChargingRippleController this$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        WiredChargingRippleController wiredChargingRippleController = this.this$0;
        if (!wiredChargingRippleController.rippleEnabled || ((BatteryControllerImpl) wiredChargingRippleController.batteryController).mPluggedChargingSource == 4 || ((BatteryControllerImpl) wiredChargingRippleController.batteryController).mPluggedChargingSource == 8) {
            return;
        }
        if (!wiredChargingRippleController.pluggedIn && z) {
            wiredChargingRippleController.startRippleWithDebounce$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        }
        wiredChargingRippleController.pluggedIn = z;
    }
}
