package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutHelperEndSidePanelKt {
    public static final void AppCustomShortcutLimitContainer(Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1165893802);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1165893802, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.AppCustomShortcutLimitContainer (ShortcutHelperEndSidePanel.kt:130)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(modifierFillMaxWidth$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1186getSecondaryContainer0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(40.0f))), Dp.m4514constructorimpl(16.0f));
            Alignment.Companion companion = Alignment.Companion;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.m384spacedBy0680j_4(Dp.m4514constructorimpl(12.0f)), centerVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier.Companion companion3 = Modifier.Companion;
            SurfaceKt.m1638SurfaceT9BRK9s(SizeKt.m504size3ABfNKs(companion3, Dp.m4514constructorimpl(40.0f)), circleShape, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1185getSecondary0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableSingletons$ShortcutHelperEndSidePanelKt.INSTANCE.m5903x40f1c2ad(), composerStartRestartGroup, 12582918, 120);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.m384spacedBy0680j_4(Dp.m4514constructorimpl(2.0f)), companion.getStart(), composerStartRestartGroup, 54);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
            Function0 constructor2 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_app_custom_shortcut_limit_exceeded, composerStartRestartGroup, 0);
            long jM1169getOnSecondaryContainer0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1169getOnSecondaryContainer0d7_KjU();
            TextStyle titleMediumEmphasized = materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMediumEmphasized();
            TextAlign.Companion companion4 = TextAlign.Companion;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, null, jM1169getOnSecondaryContainer0d7_KjU, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(companion4.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, titleMediumEmphasized, composer2, 0, 0, 130042);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.shortcut_helper_app_custom_shortcut_limit_exceeded_instruction, composer2, 0), null, materialTheme.getColorScheme(composer2, 0).m1169getOnSecondaryContainer0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(companion4.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer2, 0).getLabelMedium(), composer2, 0, 0, 130042);
            if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composer2)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4();
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EndSidePanel(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState.Active r21, kotlin.jvm.functions.Function1 r22, com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi r23, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function1 r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt.EndSidePanel(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active, kotlin.jvm.functions.Function1, com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SubCategoryContainerDualPane(String str, ShortcutSubCategory shortcutSubCategory, boolean z, Function1 function1, boolean z2, Composer composer, int i) {
        Composer composer2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1683722576);
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutSubCategory) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024) | (composerStartRestartGroup.changed(z2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1683722576, i3, -1, "com.android.systemui.keyboard.shortcut.ui.composable.SubCategoryContainerDualPane (ShortcutHelperEndSidePanel.kt:186)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(28.0f));
            long jM1190getSurfaceBright0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU();
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(i4);
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$0 = shortcutSubCategory;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$1 = z;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$2 = str;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$3 = z2;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0.f$4 = function1;
            VarHandle.storeStoreFence();
            i2 = 1;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m1638SurfaceT9BRK9s(modifierFillMaxWidth$default, roundedCornerShapeM637RoundedCornerShape0680j_4, jM1190getSurfaceBright0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-26093035, true, shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composer2, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i2 = 1;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(i2);
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$2 = str;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$0 = shortcutSubCategory;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$1 = z;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$4 = function1;
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02.f$3 = z2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda02);
        }
    }
}
