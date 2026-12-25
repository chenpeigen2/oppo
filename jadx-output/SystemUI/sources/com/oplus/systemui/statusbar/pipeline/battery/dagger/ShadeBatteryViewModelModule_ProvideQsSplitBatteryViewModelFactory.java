package com.oplus.systemui.statusbar.pipeline.battery.dagger;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.statusbar.pipeline.battery.domain.interactor.BatteryForceStyleRepository;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import dagger.internal.Factory;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ShadeBatteryViewModelModule_ProvideQsSplitBatteryViewModelFactory implements Factory {
    public static LocationBasedBatteryViewModel provideQsSplitBatteryViewModel(LocationBasedBatteryViewModel.Factory factory, Context context, ConfigurationController configurationController, CoroutineScope coroutineScope, BatteryForceStyleRepository batteryForceStyleRepository) {
        LocationBasedBatteryViewModel locationBasedBatteryViewModelProvideQsSplitBatteryViewModel = ShadeBatteryViewModelModule.INSTANCE.provideQsSplitBatteryViewModel(factory, context, configurationController, coroutineScope, batteryForceStyleRepository);
        locationBasedBatteryViewModelProvideQsSplitBatteryViewModel.getClass();
        return locationBasedBatteryViewModelProvideQsSplitBatteryViewModel;
    }
}
