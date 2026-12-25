package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.PlatformSliderDefaults;
import com.android.systemui.volume.panel.component.volume.ui.viewmodel.AudioVolumeComponentViewModel;
import com.android.systemui.volume.panel.component.volume.ui.viewmodel.SlidersExpandableViewModel;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScopeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeSlidersComponent implements ComposeVolumePanelUiComponent {
    private final AudioVolumeComponentViewModel viewModel;

    public VolumeSlidersComponent(AudioVolumeComponentViewModel audioVolumeComponentViewModel) {
        this.viewModel = audioVolumeComponentViewModel;
    }

    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    public void Content(VolumePanelComposeScope volumePanelComposeScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        VolumeSlidersComponent$$ExternalSyntheticLambda0 volumeSlidersComponent$$ExternalSyntheticLambda0;
        Composer composerStartRestartGroup = composer.startRestartGroup(1711119471);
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
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1711119471, i2, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlidersComponent.Content (VolumeSlidersComponent.kt:39)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.viewModel.getSliderViewModels(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composer2 = composerStartRestartGroup;
            if (((List) stateCollectAsStateWithLifecycle.getValue()).isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    volumeSlidersComponent$$ExternalSyntheticLambda0 = new VolumeSlidersComponent$$ExternalSyntheticLambda0(0);
                }
            } else {
                if (volumePanelComposeScope.isLargeScreen()) {
                    composer2.startReplaceGroup(-1006365661);
                    GridVolumeSlidersKt.GridVolumeSliders((List) stateCollectAsStateWithLifecycle.getValue(), PlatformSliderDefaults.INSTANCE.defaultPlatformSliderColors(composer2, 0), SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), composer2, 0, 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1006100642);
                    State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(this.viewModel.isExpandable(VolumePanelComposeScopeKt.isPortrait(volumePanelComposeScope)), SlidersExpandableViewModel.Unavailable.INSTANCE, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer2, 48, 14);
                    if (((SlidersExpandableViewModel) stateCollectAsStateWithLifecycle2.getValue()) instanceof SlidersExpandableViewModel.Unavailable) {
                        composer2.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        } else {
                            volumeSlidersComponent$$ExternalSyntheticLambda0 = new VolumeSlidersComponent$$ExternalSyntheticLambda0(1);
                        }
                    } else {
                        SlidersExpandableViewModel slidersExpandableViewModel = (SlidersExpandableViewModel) stateCollectAsStateWithLifecycle2.getValue();
                        SlidersExpandableViewModel.Expandable expandable = slidersExpandableViewModel instanceof SlidersExpandableViewModel.Expandable ? (SlidersExpandableViewModel.Expandable) slidersExpandableViewModel : null;
                        boolean z = expandable != null ? expandable.isExpanded : true;
                        List list = (List) stateCollectAsStateWithLifecycle.getValue();
                        AudioVolumeComponentViewModel audioVolumeComponentViewModel = this.viewModel;
                        boolean zChangedInstance = composer2.changedInstance(audioVolumeComponentViewModel);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new VolumeSlidersComponent$Content$3$1(1, audioVolumeComponentViewModel, AudioVolumeComponentViewModel.class, "onExpandedChanged", "onExpandedChanged(Z)V", 0);
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ColumnVolumeSlidersKt.ColumnVolumeSliders(list, z, (Function1) ((KFunction) objRememberedValue), PlatformSliderDefaults.INSTANCE.defaultPlatformSliderColors(composer2, 0), ((SlidersExpandableViewModel) stateCollectAsStateWithLifecycle2.getValue()) instanceof SlidersExpandableViewModel.Expandable, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), composer2, 0, 0);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                    }
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$0 = this;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumeSlidersComponent$$ExternalSyntheticLambda0);
        }
        composer2 = composerStartRestartGroup;
        composer2.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            volumeSlidersComponent$$ExternalSyntheticLambda0 = new VolumeSlidersComponent$$ExternalSyntheticLambda0(2);
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$0 = this;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumeSlidersComponent$$ExternalSyntheticLambda0);
        }
    }
}
