package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TopRowKeyTutorialDialogContentKt {
    public static final void TopRowKeyTutorialDialogContent(Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1048005479);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048005479, i2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.TopRowKeyTutorialDialogContent (TopRowKeyTutorialDialogContent.kt:40)");
            }
            TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0 topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0 = new TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0();
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0.f$0 = function0;
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0.f$1 = function02;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-720437583, true, topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1 topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1 = new TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1();
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1.f$0 = function0;
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1.f$1 = function02;
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1);
        }
    }
}
