package com.oplus.systemui.statusbar.pipeline.battery.dagger;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.statusbar.pipeline.battery.domain.interactor.BatteryForceStyleRepository;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShadeBatteryViewModelModule {
    public static final ShadeBatteryViewModelModule INSTANCE = new ShadeBatteryViewModelModule();

    public final LocationBasedBatteryViewModel provideKeyguardBatteryViewModel(LocationBasedBatteryViewModel.Factory factory, Context context, ConfigurationController configurationController, CoroutineScope coroutineScope, BatteryForceStyleRepository batteryForceStyleRepository) {
        return factory.create(context, configurationController, SeparateQSStatisicUtil.VALUE_KEYGUARD, batteryForceStyleRepository.getKeyguardInteractor(), coroutineScope, FlowKt.flowOf(Boolean.FALSE));
    }

    public final LocationBasedBatteryViewModel provideQsBatteryViewModel(LocationBasedBatteryViewModel.Factory factory, Context context, ConfigurationController configurationController, CoroutineScope coroutineScope, BatteryForceStyleRepository batteryForceStyleRepository) {
        return factory.create(context, configurationController, SeparateQSStatisicUtil.VALUE_PANEL_QS, batteryForceStyleRepository.getQsInteractor(), coroutineScope, FlowKt.flowOf(Boolean.FALSE));
    }

    public final LocationBasedBatteryViewModel provideQsSplitBatteryViewModel(LocationBasedBatteryViewModel.Factory factory, Context context, ConfigurationController configurationController, CoroutineScope coroutineScope, BatteryForceStyleRepository batteryForceStyleRepository) {
        return factory.create(context, configurationController, "qsSplit", batteryForceStyleRepository.getQsInteractor(), coroutineScope, FlowKt.flowOf(Boolean.FALSE));
    }
}
