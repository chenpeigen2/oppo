package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.ui.compose.ColorKt;
import com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.ConnectedDeviceViewModel;
import com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.MediaOutputViewModel;
import com.android.systemui.volume.panel.component.mediastream.ui.composable.MediaStreamStyle;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputComponent implements ComposeVolumePanelUiComponent {
    private final MediaOutputViewModel viewModel;

    public static Unit $r8$lambda$ZsoDiju1RCtE3PF3pCkym_Sy5CQ(MediaOutputComponent mediaOutputComponent, Expandable expandable) {
        mediaOutputComponent.viewModel.onBarClick(expandable);
        return Unit.INSTANCE;
    }

    public MediaOutputComponent(MediaOutputViewModel mediaOutputViewModel) {
        this.viewModel = mediaOutputViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ConnectedDeviceIcon(com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel r12, androidx.compose.ui.Modifier r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediaoutput.ui.composable.MediaOutputComponent.ConnectedDeviceIcon(com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public final void ConnectedDeviceText(ConnectedDeviceViewModel connectedDeviceViewModel, Modifier modifier, MediaStreamStyle mediaStreamStyle, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(830019979);
        int i2 = i | (composerStartRestartGroup.changedInstance(connectedDeviceViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(mediaStreamStyle) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(830019979, i2, -1, "com.android.systemui.volume.panel.component.mediaoutput.ui.composable.MediaOutputComponent.ConnectedDeviceText (MediaOutputComponent.kt:148)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(4.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Modifier.Companion companion2 = Modifier.Companion;
            TextKt.m1734TextNvy7gAk(connectedDeviceViewModel.getLabel().toString(), BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(companion2, 0, 0, 63), ColorKt.toColor(connectedDeviceViewModel.getLabelColor(), composerStartRestartGroup, 0), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, mediaStreamStyle.getLabelTextStyle(), composerStartRestartGroup, 48, 24576, 114680);
            CharSequence deviceName = connectedDeviceViewModel.getDeviceName();
            if (deviceName == null) {
                composerStartRestartGroup.startReplaceGroup(344336218);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(344336219);
                composer2 = composerStartRestartGroup;
                TextKt.m1734TextNvy7gAk(deviceName.toString(), BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(companion2, 0, 0, 63), ColorKt.toColor(connectedDeviceViewModel.getDeviceNameColor(), composerStartRestartGroup, 0), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, mediaStreamStyle.getDeviceNameTextStyle(), composer2, 48, 24576, 114680);
                composer2.endReplaceGroup();
            }
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaOutputComponent$$ExternalSyntheticLambda12 mediaOutputComponent$$ExternalSyntheticLambda12 = new MediaOutputComponent$$ExternalSyntheticLambda12();
            mediaOutputComponent$$ExternalSyntheticLambda12.f$0 = this;
            mediaOutputComponent$$ExternalSyntheticLambda12.f$1 = connectedDeviceViewModel;
            mediaOutputComponent$$ExternalSyntheticLambda12.f$2 = modifier;
            mediaOutputComponent$$ExternalSyntheticLambda12.f$3 = mediaStreamStyle;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaOutputComponent$$ExternalSyntheticLambda12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a  */
    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope r31, androidx.compose.ui.Modifier r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediaoutput.ui.composable.MediaOutputComponent.Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
