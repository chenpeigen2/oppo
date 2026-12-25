package com.oplus.systemui.dagger;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarInteractor;
import com.android.systemui.tuner.TunerService;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.pipeline.battery.domain.interactor.BatteryForceStyleRepository;
import com.oplus.systemui.statusbar.pipeline.battery.domain.interactor.ForceShowStyleInteractor;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import com.oplus.systemui.statusbar.seeding.CapsulePluginContainer;
import com.oplus.systemui.statusbar.widget.SystemPromptView;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusHomeStatusBarExImplModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String END_SIDE_CONTAINER = "end_side_container";
    public static final String START_SIDE_CONTAINER = "start_side_container";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String END_SIDE_CONTAINER = "end_side_container";
        public static final String START_SIDE_CONTAINER = "start_side_container";

        public final View endSideContentContainer(PhoneStatusBarView phoneStatusBarView) {
            return phoneStatusBarView.requireViewById(R.id.status_bar_end_side_container);
        }

        public final LocationBasedBatteryViewModel provideHomeBatteryViewModel(StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel.Factory factory, StatusBarConfigurationController statusBarConfigurationController, CoroutineScope coroutineScope, BatteryForceStyleRepository batteryForceStyleRepository, HomeStatusBarInteractor homeStatusBarInteractor) {
            Context context = statBatteryMeterView.getContext();
            ForceShowStyleInteractor homeInteractor = batteryForceStyleRepository.getHomeInteractor();
            Flow visibilityViaDisableFlags = homeStatusBarInteractor.getVisibilityViaDisableFlags();
            OplusHomeStatusBarExImplModule$Companion$provideHomeBatteryViewModel$$inlined$map$1 oplusHomeStatusBarExImplModule$Companion$provideHomeBatteryViewModel$$inlined$map$1 = new OplusHomeStatusBarExImplModule$Companion$provideHomeBatteryViewModel$$inlined$map$1();
            oplusHomeStatusBarExImplModule$Companion$provideHomeBatteryViewModel$$inlined$map$1.$this_unsafeTransform$inlined = visibilityViaDisableFlags;
            VarHandle.storeStoreFence();
            return factory.create(context, statusBarConfigurationController, BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN, homeInteractor, coroutineScope, FlowKt.distinctUntilChanged(oplusHomeStatusBarExImplModule$Companion$provideHomeBatteryViewModel$$inlined$map$1));
        }

        public final StatBatteryMeterView provideStatBatteryMeterView(PhoneStatusBarView phoneStatusBarView) {
            return (StatBatteryMeterView) phoneStatusBarView.requireViewById(R.id.battery);
        }

        public final StatBatteryMeterViewController provideStatBatteryMeterViewController(StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, TunerService tunerService) {
            return new StatBatteryMeterViewController(statBatteryMeterView, locationBasedBatteryViewModel, tunerService);
        }

        public final CapsulePluginContainer provideStatusBarCapsuleContainer(PhoneStatusBarView phoneStatusBarView) {
            return (CapsulePluginContainer) phoneStatusBarView.requireViewById(R.id.seeding_card_container);
        }

        public final SystemPromptView provideSystemPromptView(PhoneStatusBarView phoneStatusBarView) {
            return (SystemPromptView) phoneStatusBarView.requireViewById(R.id.system_prompt_view);
        }

        public final View startSideContentContainer(PhoneStatusBarView phoneStatusBarView) {
            return phoneStatusBarView.requireViewById(R.id.status_bar_start_side_container);
        }
    }
}
