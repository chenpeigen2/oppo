package com.oplus.systemui.statusbar.pipeline.battery;

import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatBatteryMeterViewController$tunable$1 implements TunerService.Tunable {
    public /* synthetic */ StatBatteryMeterViewController this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        StatBatteryMeterViewController statBatteryMeterViewController = this.this$0;
        if (ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY.equals(str)) {
            ((StatBatteryMeterView) statBatteryMeterViewController.mView).disable(StatusBarIconController.getIconHideList(statBatteryMeterViewController.getContext(), str2).contains(statBatteryMeterViewController.slotBattery));
        }
    }
}
