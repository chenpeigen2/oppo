package com.android.systemui.settings.brightness;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableProvider {
    private final BrightnessSliderViewModel.Factory brightnessSliderViewModelFactory;
    public final boolean isExpandedAudioTileDetailsEnabled;

    public ComposableProvider(BrightnessSliderViewModel.Factory factory, boolean z) {
        this.brightnessSliderViewModelFactory = factory;
        this.isExpandedAudioTileDetailsEnabled = z;
    }

    public final void ProvideComposableContent(Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1073990762);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1073990762, i2, -1, "com.android.systemui.settings.brightness.ComposableProvider.ProvideComposableContent (ComposeDialogComposableProvider.kt:65)");
            }
            ComposeDialogComposableProviderKt.BrightnessSliderForDialog(this.brightnessSliderViewModelFactory, this.isExpandedAudioTileDetailsEnabled ? ComposeDialogComposableProviderKt.expandedAudioDialogDimensions : BrightnessSliderDimensions.Companion.getDefault(), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableProvider$$ExternalSyntheticLambda0 composableProvider$$ExternalSyntheticLambda0 = new ComposableProvider$$ExternalSyntheticLambda0();
            composableProvider$$ExternalSyntheticLambda0.f$0 = this;
            composableProvider$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableProvider$$ExternalSyntheticLambda0);
        }
    }
}
