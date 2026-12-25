package com.oplus.systemui.dagger;

import com.android.keyguard.dagger.KeyguardStatusBarViewComponent;
import com.android.systemui.shade.ShadeViewStateProvider;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.seeding.KeyguardCapsuleContainerController;
import com.oplus.systemui.statusbar.widget.SystemPromptViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusKeyguardStatusBarViewComponent extends KeyguardStatusBarViewComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends KeyguardStatusBarViewComponent.Factory {
        @Override // com.android.keyguard.dagger.KeyguardStatusBarViewComponent.Factory
        /* synthetic */ KeyguardStatusBarViewComponent build(KeyguardStatusBarView keyguardStatusBarView, ShadeViewStateProvider shadeViewStateProvider);

        @Override // com.android.keyguard.dagger.KeyguardStatusBarViewComponent.Factory
        OplusKeyguardStatusBarViewComponent build(KeyguardStatusBarView keyguardStatusBarView, ShadeViewStateProvider shadeViewStateProvider);
    }

    KeyguardCapsuleContainerController getKeyguardCapsuleContainerController();

    @Override // com.android.keyguard.dagger.KeyguardStatusBarViewComponent
    /* synthetic */ KeyguardStatusBarViewController getKeyguardStatusBarViewController();

    StatBatteryMeterViewController getStatBatteryMeterViewController();

    SystemPromptViewController getSystemPromptViewController();
}
