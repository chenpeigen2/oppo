package com.android.systemui.volume.panel.component.mediainput.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.volume.panel.component.mediainput.ui.viewmodel.MediaInputViewModel;
import com.android.systemui.volume.panel.component.mediastream.ui.composable.MediaStreamStyle;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaInputComponent implements ComposeVolumePanelUiComponent {
    private final MediaInputViewModel.Factory viewModelFactory;

    public MediaInputComponent(MediaInputViewModel.Factory factory) {
        this.viewModelFactory = factory;
    }

    public final void ConnectedDeviceIcon(Icon icon, Modifier modifier, MediaStreamStyle mediaStreamStyle, Composer composer, int i) {
        Icon icon2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2053663918);
        int i2 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i | 48 | (composerStartRestartGroup.changed(mediaStreamStyle) ? 256 : 128);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2053663918, i2, -1, "com.android.systemui.volume.panel.component.mediainput.ui.composable.MediaInputComponent.ConnectedDeviceIcon (MediaInputComponent.kt:145)");
            }
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(modifier, Dp.m4514constructorimpl(56.0f));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM504size3ABfNKs);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            icon2 = icon;
            IconKt.m5562IconFNF3uiM(icon2, SizeKt.m504size3ABfNKs(modifier, Dp.m4514constructorimpl(24.0f)), mediaStreamStyle.m6932getDeviceIconColor0d7_KjU(), composerStartRestartGroup, (i2 & 14) | 48, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            icon2 = icon;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaInputComponent$$ExternalSyntheticLambda7 mediaInputComponent$$ExternalSyntheticLambda7 = new MediaInputComponent$$ExternalSyntheticLambda7(i3);
            mediaInputComponent$$ExternalSyntheticLambda7.f$0 = this;
            mediaInputComponent$$ExternalSyntheticLambda7.f$1 = icon2;
            mediaInputComponent$$ExternalSyntheticLambda7.f$2 = modifier;
            mediaInputComponent$$ExternalSyntheticLambda7.f$3 = mediaStreamStyle;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaInputComponent$$ExternalSyntheticLambda7);
        }
    }

    public final void ConnectedDeviceText(String str, Modifier modifier, MediaStreamStyle mediaStreamStyle, Composer composer, int i) {
        Composer composer2;
        String str2 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(-823484782);
        int i2 = i | (composerStartRestartGroup.changed(str2) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(mediaStreamStyle) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-823484782, i2, -1, "com.android.systemui.volume.panel.component.mediainput.ui.composable.MediaInputComponent.ConnectedDeviceText (MediaInputComponent.kt:121)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.quick_settings_audio_current_input, composerStartRestartGroup, 0);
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
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(companion2, 0, 0, 63), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, mediaStreamStyle.getLabelTextStyle(), composer2, 48, 24576, 114684);
            str2 = str;
            TextKt.m1734TextNvy7gAk(str2, BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(companion2, 0, 0, 63), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, mediaStreamStyle.getDeviceNameTextStyle(), composer2, (i2 & 14) | 48, 24576, 114684);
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
            MediaInputComponent$$ExternalSyntheticLambda7 mediaInputComponent$$ExternalSyntheticLambda7 = new MediaInputComponent$$ExternalSyntheticLambda7(0);
            mediaInputComponent$$ExternalSyntheticLambda7.f$0 = this;
            mediaInputComponent$$ExternalSyntheticLambda7.f$1 = str2;
            mediaInputComponent$$ExternalSyntheticLambda7.f$2 = modifier;
            mediaInputComponent$$ExternalSyntheticLambda7.f$3 = mediaStreamStyle;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaInputComponent$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0155  */
    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediainput.ui.composable.MediaInputComponent.Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
