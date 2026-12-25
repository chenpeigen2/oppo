package com.android.systemui.battery;

import android.R;
import android.provider.Settings;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BatteryMeterView$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ BatteryMeterView f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        BatteryMeterView batteryMeterView = this.f$0;
        int i = BatteryMeterView.$r8$clinit;
        return Integer.valueOf(Settings.System.getIntForUser(batteryMeterView.getContext().getContentResolver(), "status_bar_show_battery_percent", batteryMeterView.getContext().getResources().getBoolean(R.bool.config_disableTaskSnapshots) ? 1 : 0, -2));
    }
}
