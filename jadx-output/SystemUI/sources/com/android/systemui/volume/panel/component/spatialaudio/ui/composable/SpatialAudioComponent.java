package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.volume.panel.component.button.ui.composable.ButtonComponent;
import com.android.systemui.volume.panel.component.button.ui.composable.ToggleButtonComponent;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioViewModel;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SpatialAudioComponent implements ComposeVolumePanelUiComponent {
    private final SpatialAudioPopup popup;
    private final SpatialAudioViewModel viewModel;

    public static Unit $r8$lambda$GkqN1XnksnrdtIIR3hb45f1SFzI(SpatialAudioComponent spatialAudioComponent, boolean z) {
        SpatialAudioViewModel spatialAudioViewModel = spatialAudioComponent.viewModel;
        if (z) {
            spatialAudioViewModel.setEnabled(SpatialAudioEnabledModel.SpatialAudioEnabled.Companion);
        } else {
            spatialAudioViewModel.setEnabled(SpatialAudioEnabledModel.Disabled.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public SpatialAudioComponent(SpatialAudioViewModel spatialAudioViewModel, SpatialAudioPopup spatialAudioPopup) {
        this.viewModel = spatialAudioViewModel;
        this.popup = spatialAudioPopup;
    }

    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    public void Content(VolumePanelComposeScope volumePanelComposeScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Object toggleButtonComponent;
        Composer composerStartRestartGroup = composer.startRestartGroup(-986021957);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-986021957, i3, -1, "com.android.systemui.volume.panel.component.spatialaudio.ui.composable.SpatialAudioComponent.Content (SpatialAudioComponent.kt:40)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.viewModel.getShouldUsePopup(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            boolean zChanged = composerStartRestartGroup.changed(((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                boolean zBooleanValue = ((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue();
                SpatialAudioViewModel spatialAudioViewModel = this.viewModel;
                if (zBooleanValue) {
                    toggleButtonComponent = new ButtonComponent(spatialAudioViewModel.getSpatialAudioButton(), new SpatialAudioComponent$Content$buttonComponent$1$1(2, this.popup, SpatialAudioPopup.class, "show", "show(Lcom/android/systemui/animation/Expandable;I)V", 0));
                } else {
                    StateFlow spatialAudioButton = spatialAudioViewModel.getSpatialAudioButton();
                    SpatialAudioComponent$$ExternalSyntheticLambda0 spatialAudioComponent$$ExternalSyntheticLambda0 = new SpatialAudioComponent$$ExternalSyntheticLambda0();
                    spatialAudioComponent$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    toggleButtonComponent = new ToggleButtonComponent(spatialAudioButton, spatialAudioComponent$$ExternalSyntheticLambda0);
                }
                objRememberedValue = toggleButtonComponent;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ((ComposeVolumePanelUiComponent) objRememberedValue).Content(volumePanelComposeScope, modifier, composerStartRestartGroup, i3 & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SpatialAudioComponent$$ExternalSyntheticLambda1 spatialAudioComponent$$ExternalSyntheticLambda1 = new SpatialAudioComponent$$ExternalSyntheticLambda1();
            spatialAudioComponent$$ExternalSyntheticLambda1.f$0 = this;
            spatialAudioComponent$$ExternalSyntheticLambda1.f$1 = volumePanelComposeScope;
            spatialAudioComponent$$ExternalSyntheticLambda1.f$2 = modifier;
            spatialAudioComponent$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(spatialAudioComponent$$ExternalSyntheticLambda1);
        }
    }
}
