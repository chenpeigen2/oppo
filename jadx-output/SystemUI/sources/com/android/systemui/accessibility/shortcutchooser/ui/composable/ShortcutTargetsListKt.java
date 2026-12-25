package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutTargetsListKt {
    public static final void ScrollBorder(boolean z, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-494849075);
        int i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i | (composerStartRestartGroup.changed(modifier) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-494849075, i2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ScrollBorder (ShortcutTargetsList.kt:94)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1720937506);
                DividerKt.m1248HorizontalDivider9IZ8Weo(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4514constructorimpl(1.0f), 0L, composerStartRestartGroup, 48, 4);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1724725675);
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
            ShortcutTargetsListKt$$ExternalSyntheticLambda5 shortcutTargetsListKt$$ExternalSyntheticLambda5 = new ShortcutTargetsListKt$$ExternalSyntheticLambda5();
            shortcutTargetsListKt$$ExternalSyntheticLambda5.f$0 = z;
            shortcutTargetsListKt$$ExternalSyntheticLambda5.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutTargetsListKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShortcutTargetsList(java.util.List<com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel> r23, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function4 r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutTargetsListKt.ShortcutTargetsList(java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function4, androidx.compose.runtime.Composer, int, int):void");
    }
}
