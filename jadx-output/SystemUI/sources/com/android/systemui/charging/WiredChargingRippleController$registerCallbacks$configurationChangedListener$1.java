package com.android.systemui.charging;

import android.content.res.Configuration;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WiredChargingRippleController$registerCallbacks$configurationChangedListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ WiredChargingRippleController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        WiredChargingRippleController wiredChargingRippleController = this.this$0;
        wiredChargingRippleController.normalizedPortPosX = wiredChargingRippleController.context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_x);
        wiredChargingRippleController.normalizedPortPosY = wiredChargingRippleController.context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_y);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        this.this$0.updateRippleColor();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        this.this$0.updateRippleColor();
    }
}
