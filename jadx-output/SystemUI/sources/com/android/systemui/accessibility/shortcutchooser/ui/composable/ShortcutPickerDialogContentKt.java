package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutPickerDialogContentKt {
    public static final void ShortcutPickerDialogContent(List<AccessibilityTargetModel> list, boolean z, Function0 function0, Function0 function02, Function1 function1, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-772387098);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-772387098, i2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutPickerDialogContent (ShortcutPickerDialogContent.kt:49)");
            }
            ShortcutPickerDialogContentKt$$ExternalSyntheticLambda0 shortcutPickerDialogContentKt$$ExternalSyntheticLambda0 = new ShortcutPickerDialogContentKt$$ExternalSyntheticLambda0();
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda0.f$0 = z;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda0.f$1 = function0;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda0.f$2 = list;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda0.f$3 = function1;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda0.f$4 = function02;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(797333724, true, shortcutPickerDialogContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutPickerDialogContentKt$$ExternalSyntheticLambda1 shortcutPickerDialogContentKt$$ExternalSyntheticLambda1 = new ShortcutPickerDialogContentKt$$ExternalSyntheticLambda1();
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda1.f$0 = list;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda1.f$1 = z;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda1.f$2 = function0;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda1.f$3 = function02;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda1.f$4 = function1;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda1.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutPickerDialogContentKt$$ExternalSyntheticLambda1);
        }
    }
}
