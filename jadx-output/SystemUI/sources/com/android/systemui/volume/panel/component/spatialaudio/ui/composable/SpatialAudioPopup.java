package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioViewModel;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SpatialAudioPopup {
    private final UiEventLogger uiEventLogger;
    private final SpatialAudioViewModel viewModel;
    private final VolumePanelPopup volumePanelPopup;

    public static Unit $r8$lambda$7mt9Z7MMZHYoPZVKqNCcHkvktyI(SpatialAudioPopup spatialAudioPopup, SpatialAudioButtonViewModel spatialAudioButtonViewModel) {
        spatialAudioPopup.viewModel.setEnabled(spatialAudioButtonViewModel.getModel());
        return Unit.INSTANCE;
    }

    public SpatialAudioPopup(SpatialAudioViewModel spatialAudioViewModel, VolumePanelPopup volumePanelPopup, UiEventLogger uiEventLogger) {
        this.viewModel = spatialAudioViewModel;
        this.volumePanelPopup = volumePanelPopup;
        this.uiEventLogger = uiEventLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Content(com.android.systemui.statusbar.phone.SystemUIDialog r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatialaudio.ui.composable.SpatialAudioPopup.Content(com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):void");
    }

    public final void Title(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-351769307);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-351769307, i, -1, "com.android.systemui.volume.panel.component.spatialaudio.ui.composable.SpatialAudioPopup.Title (SpatialAudioPopup.kt:64)");
            }
            Modifier modifierM144basicMarquee1Mj1MLw$default = BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(Modifier.Companion, 0, 0, 63);
            String strStringResource = StringResources_androidKt.stringResource(R.string.volume_panel_spatial_audio_title, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, modifierM144basicMarquee1Mj1MLw$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 1, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMedium(), composer2, 48, 24576, 113656);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SpatialAudioPopup$$ExternalSyntheticLambda10 spatialAudioPopup$$ExternalSyntheticLambda10 = new SpatialAudioPopup$$ExternalSyntheticLambda10();
            spatialAudioPopup$$ExternalSyntheticLambda10.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(spatialAudioPopup$$ExternalSyntheticLambda10);
        }
    }

    public final void show(Expandable expandable, int i) {
        UiEventLogger uiEventLogger = this.uiEventLogger;
        VolumePanelUiEvent volumePanelUiEvent = VolumePanelUiEvent.VOLUME_PANEL_SPATIAL_AUDIO_POP_UP_SHOWN;
        Iterator it = ((List) this.viewModel.getSpatialAudioButtons().getValue()).iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (((SpatialAudioButtonViewModel) it.next()).getButton().isActive) {
                break;
            } else {
                i3++;
            }
        }
        uiEventLogger.logWithPosition(volumePanelUiEvent, 0, (String) null, i3);
        VolumePanelPopup volumePanelPopup = this.volumePanelPopup;
        SpatialAudioPopup$$ExternalSyntheticLambda5 spatialAudioPopup$$ExternalSyntheticLambda5 = new SpatialAudioPopup$$ExternalSyntheticLambda5(i2);
        spatialAudioPopup$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1544071836, true, spatialAudioPopup$$ExternalSyntheticLambda5);
        SpatialAudioPopup$$ExternalSyntheticLambda5 spatialAudioPopup$$ExternalSyntheticLambda52 = new SpatialAudioPopup$$ExternalSyntheticLambda5(1);
        spatialAudioPopup$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        volumePanelPopup.show(expandable, i | 80, composableLambdaComposableLambdaInstance, ComposableLambdaKt.composableLambdaInstance(582446621, true, spatialAudioPopup$$ExternalSyntheticLambda52));
    }
}
