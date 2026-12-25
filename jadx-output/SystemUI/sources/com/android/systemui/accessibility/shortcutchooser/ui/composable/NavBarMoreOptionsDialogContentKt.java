package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NavBarMoreOptionsDialogContentKt {
    public static final void NavBarMoreOptionsDialogContent(List<AccessibilityTargetModel> list, String str, Function0 function0, Function1 function1, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(297661278);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(297661278, i3, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.NavBarMoreOptionsDialogContent (NavBarMoreOptionsDialogContent.kt:44)");
            }
            NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0 navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0 = new NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0();
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0.f$0 = modifier;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0.f$1 = list;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0.f$2 = str;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0.f$3 = function1;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0.f$4 = function0;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-1280568748, true, navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1 navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1 = new NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1();
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$0 = list;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$1 = str;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$2 = function0;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$3 = function1;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$4 = modifier;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$5 = i;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1.f$6 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1);
        }
    }
}
