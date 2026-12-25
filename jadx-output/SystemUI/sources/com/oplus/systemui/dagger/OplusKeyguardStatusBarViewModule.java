package com.oplus.systemui.dagger;

import com.android.systemui.R;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.tuner.TunerService;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import com.oplus.systemui.statusbar.seeding.KeyguardStatusBarCapsuleContainer;
import com.oplus.systemui.statusbar.widget.SystemPromptView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusKeyguardStatusBarViewModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final KeyguardStatusBarCapsuleContainer provideKeyguardStatusBarCapsuleContainer(KeyguardStatusBarView keyguardStatusBarView) {
            return (KeyguardStatusBarCapsuleContainer) keyguardStatusBarView.requireViewById(R.id.keyguard_seeding_card_container);
        }

        public final StatBatteryMeterView provideStatBatteryMeterView(KeyguardStatusBarView keyguardStatusBarView) {
            return (StatBatteryMeterView) keyguardStatusBarView.requireViewById(R.id.battery);
        }

        public final StatBatteryMeterViewController provideStatBatteryMeterViewController(StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, TunerService tunerService) {
            return new StatBatteryMeterViewController(statBatteryMeterView, locationBasedBatteryViewModel, tunerService);
        }

        public final SystemPromptView provideSystemPromptView(KeyguardStatusBarView keyguardStatusBarView) {
            SystemPromptView systemPromptView = (SystemPromptView) keyguardStatusBarView.requireViewById(R.id.system_prompt_view);
            systemPromptView.setTag(SystemPromptView.TAG_SIGNAL_VIEW_KEYGUARD);
            return systemPromptView;
        }
    }
}
