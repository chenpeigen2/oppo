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
public abstract class QuickAccessDialogContentKt {
    public static final void QuickAccessDialogContent(Function0 function0, Function1 function1, List<AccessibilityTargetModel> list, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-851836860);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-851836860, i2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.QuickAccessDialogContent (QuickAccessDialogContent.kt:48)");
            }
            QuickAccessDialogContentKt$$ExternalSyntheticLambda0 quickAccessDialogContentKt$$ExternalSyntheticLambda0 = new QuickAccessDialogContentKt$$ExternalSyntheticLambda0();
            quickAccessDialogContentKt$$ExternalSyntheticLambda0.f$0 = list;
            quickAccessDialogContentKt$$ExternalSyntheticLambda0.f$1 = function1;
            quickAccessDialogContentKt$$ExternalSyntheticLambda0.f$2 = function0;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1712393274, true, quickAccessDialogContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QuickAccessDialogContentKt$$ExternalSyntheticLambda1 quickAccessDialogContentKt$$ExternalSyntheticLambda1 = new QuickAccessDialogContentKt$$ExternalSyntheticLambda1();
            quickAccessDialogContentKt$$ExternalSyntheticLambda1.f$0 = function0;
            quickAccessDialogContentKt$$ExternalSyntheticLambda1.f$1 = function1;
            quickAccessDialogContentKt$$ExternalSyntheticLambda1.f$2 = list;
            quickAccessDialogContentKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(quickAccessDialogContentKt$$ExternalSyntheticLambda1);
        }
    }
}
