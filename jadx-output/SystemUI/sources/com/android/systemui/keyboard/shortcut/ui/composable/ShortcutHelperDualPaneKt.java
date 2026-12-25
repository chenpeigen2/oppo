package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutHelperDualPaneKt {
    public static final void CustomizationButtonsContainer(boolean z, boolean z2, Function0 function0, Function0 function02, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1656374121);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(z2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024) | (composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1656374121, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.CustomizationButtonsContainer (ShortcutHelperDualPane.kt:105)");
            }
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getEnd(), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1817960229);
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(-1817922998);
                    ShortcutHelperSharedComponentsKt.ResetButton(function02, composerStartRestartGroup, (i2 >> 9) & 14);
                    SpacerKt.Spacer(SizeKt.m509width3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(8.0f)), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1822568875);
                }
                composerStartRestartGroup.endReplaceGroup();
                ShortcutHelperSharedComponentsKt.DoneButton(function0, composerStartRestartGroup, (i2 >> 6) & 14);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1822568875);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperDualPaneKt$$ExternalSyntheticLambda7 shortcutHelperDualPaneKt$$ExternalSyntheticLambda7 = new ShortcutHelperDualPaneKt$$ExternalSyntheticLambda7();
            shortcutHelperDualPaneKt$$ExternalSyntheticLambda7.f$0 = z;
            shortcutHelperDualPaneKt$$ExternalSyntheticLambda7.f$1 = z2;
            shortcutHelperDualPaneKt$$ExternalSyntheticLambda7.f$2 = function0;
            shortcutHelperDualPaneKt$$ExternalSyntheticLambda7.f$3 = function02;
            shortcutHelperDualPaneKt$$ExternalSyntheticLambda7.f$4 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperDualPaneKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShortcutHelperDualPane(kotlin.jvm.functions.Function1 r32, com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r33, kotlin.jvm.functions.Function1 r34, kotlin.jvm.functions.Function0 r35, kotlin.jvm.functions.Function1 r36, com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState.Active r37, androidx.compose.ui.Modifier r38, kotlin.jvm.functions.Function1 r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperDualPaneKt.ShortcutHelperDualPane(kotlin.jvm.functions.Function1, com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }
}
