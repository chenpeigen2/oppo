package com.android.systemui.volume.panel.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class VolumePanelRootKt {
    private static final String VolumePanelTestTag = "VolumePanel";
    public static final float padding = Dp.m4514constructorimpl(24.0f);

    public static final void BottomBar(VolumePanelComposeScope volumePanelComposeScope, ComponentsLayout componentsLayout, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(54378751);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(componentsLayout) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(54378751, i2, -1, "com.android.systemui.volume.panel.ui.composable.BottomBar (VolumePanelRoot.kt:97)");
            }
            if (componentsLayout.getBottomBarComponent().isVisible) {
                composerStartRestartGroup.startReplaceGroup(794879538);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                composerStartRestartGroup.startReplaceGroup(-508940742);
                ((ComposeVolumePanelUiComponent) componentsLayout.getBottomBarComponent().getComponent()).Content(volumePanelComposeScope, Modifier.Companion, composerStartRestartGroup, (i2 & 14) | 48);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
            } else {
                composerStartRestartGroup.startReplaceGroup(791101475);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VolumePanelRootKt$$ExternalSyntheticLambda3 volumePanelRootKt$$ExternalSyntheticLambda3 = new VolumePanelRootKt$$ExternalSyntheticLambda3();
            volumePanelRootKt$$ExternalSyntheticLambda3.f$0 = volumePanelComposeScope;
            volumePanelRootKt$$ExternalSyntheticLambda3.f$1 = componentsLayout;
            volumePanelRootKt$$ExternalSyntheticLambda3.f$2 = modifier;
            volumePanelRootKt$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumePanelRootKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void Components(VolumePanelComposeScope volumePanelComposeScope, ComponentsLayout componentsLayout, Modifier modifier, Composer composer, int i) {
        VolumePanelComposeScope volumePanelComposeScope2;
        ComponentsLayout componentsLayout2;
        Arrangement arrangement;
        float fM4514constructorimpl;
        Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4;
        Composer composerStartRestartGroup = composer.startRestartGroup(359173169);
        int i2 = (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(componentsLayout) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(359173169, i2, -1, "com.android.systemui.volume.panel.ui.composable.Components (VolumePanelRoot.kt:70)");
            }
            if (volumePanelComposeScope.isLargeScreen()) {
                horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(20.0f));
            } else {
                if (VolumePanelComposeScopeKt.isPortrait(volumePanelComposeScope)) {
                    arrangement = Arrangement.INSTANCE;
                    fM4514constructorimpl = padding;
                } else {
                    arrangement = Arrangement.INSTANCE;
                    fM4514constructorimpl = Dp.m4514constructorimpl(4.0f);
                }
                horizontalOrVerticalM384spacedBy0680j_4 = arrangement.m384spacedBy0680j_4(fM4514constructorimpl);
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, Alignment.Companion.getStart(), composerStartRestartGroup, 0);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (VolumePanelComposeScopeKt.isPortrait(volumePanelComposeScope) || volumePanelComposeScope.isLargeScreen()) {
                componentsLayout2 = componentsLayout;
                composerStartRestartGroup.startReplaceGroup(1608223250);
                volumePanelComposeScope2 = volumePanelComposeScope;
                VerticalVolumePanelContentKt.VerticalVolumePanelContent(volumePanelComposeScope2, componentsLayout2, columnScopeInstance.weight(Modifier.Companion, 1.0f, false), composerStartRestartGroup, i2 & 126, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1608397625);
                volumePanelComposeScope2 = volumePanelComposeScope;
                componentsLayout2 = componentsLayout;
                HorizontalVolumePanelContentKt.HorizontalVolumePanelContent(volumePanelComposeScope2, componentsLayout2, SizeKt.m493heightInVpY3zN4$default(columnScopeInstance.weight(Modifier.Companion, 1.0f, false), 0.0f, Dp.m4514constructorimpl(212.0f), 1, null), composerStartRestartGroup, i2 & 126, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            BottomBar(volumePanelComposeScope2, componentsLayout2, Modifier.Companion, composerStartRestartGroup, (i2 & 14) | 384 | (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            volumePanelComposeScope2 = volumePanelComposeScope;
            componentsLayout2 = componentsLayout;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VolumePanelRootKt$$ExternalSyntheticLambda2 volumePanelRootKt$$ExternalSyntheticLambda2 = new VolumePanelRootKt$$ExternalSyntheticLambda2();
            volumePanelRootKt$$ExternalSyntheticLambda2.f$0 = volumePanelComposeScope2;
            volumePanelRootKt$$ExternalSyntheticLambda2.f$1 = componentsLayout2;
            volumePanelRootKt$$ExternalSyntheticLambda2.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumePanelRootKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void VolumePanelRoot(com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel r9, boolean r10, androidx.compose.ui.Modifier r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.ui.composable.VolumePanelRootKt.VolumePanelRoot(com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
