package com.oplus.systemui.dagger;

import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewEx;
import com.android.systemui.statusbar.phone.StatusBarDemoMode;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.phone.fragment.dagger.OplusHomeStatusBarExInitializer;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.oplus.systemui.statusbar.phone.StartSideContainerController;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.seeding.CapsulePluginContainerController;
import com.oplus.systemui.statusbar.widget.SystemPromptViewController;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusHomeStatusBarComponent extends HomeStatusBarComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends HomeStatusBarComponent.Factory {
        @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent.Factory
        /* synthetic */ HomeStatusBarComponent create(PhoneStatusBarView phoneStatusBarView, StatusBarWindowController statusBarWindowController);

        @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent.Factory
        OplusHomeStatusBarComponent create(PhoneStatusBarView phoneStatusBarView, StatusBarWindowController statusBarWindowController);
    }

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ StatusBarBoundsProvider getBoundsProvider();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ DarkIconDispatcher getDarkIconDispatcher();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ int getDisplayId();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ HeadsUpAppearanceController getHeadsUpAppearanceController();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ OplusHomeStatusBarExInitializer getOplusHomeStatusBarExInitializer();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ PhoneStatusBarTransitions getPhoneStatusBarTransitions();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ PhoneStatusBarView getPhoneStatusBarView();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ PhoneStatusBarViewController getPhoneStatusBarViewController();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ PhoneStatusBarViewEx getPhoneStatusBarViewEx();

    StartSideContainerController getStartSideContainerController();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ Set getStartables();

    StatBatteryMeterViewController getStatBatteryMeterViewController();

    CapsulePluginContainerController getStatusBarCapsuleContainerController();

    @Override // com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent
    /* synthetic */ StatusBarDemoMode getStatusBarDemoMode();

    SystemPromptViewController getSystemPromptViewController();
}
