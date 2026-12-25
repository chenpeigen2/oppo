package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutEditorDialogContentKt {
    public static final void ShortcutEditorDialogContent(int i, List<AccessibilityTargetModel> list, Function0 function0, Function1 function1, Composer composer, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1094950023);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1094950023, i3, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutEditorDialogContent (ShortcutEditorDialogContent.kt:41)");
            }
            ShortcutEditorDialogContentKt$$ExternalSyntheticLambda0 shortcutEditorDialogContentKt$$ExternalSyntheticLambda0 = new ShortcutEditorDialogContentKt$$ExternalSyntheticLambda0();
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda0.f$0 = i;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda0.f$1 = list;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda0.f$2 = function1;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda0.f$3 = function0;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1581609967, true, shortcutEditorDialogContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutEditorDialogContentKt$$ExternalSyntheticLambda1 shortcutEditorDialogContentKt$$ExternalSyntheticLambda1 = new ShortcutEditorDialogContentKt$$ExternalSyntheticLambda1();
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda1.f$0 = i;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda1.f$1 = list;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda1.f$2 = function0;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda1.f$3 = function1;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda1.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutEditorDialogContentKt$$ExternalSyntheticLambda1);
        }
    }
}
