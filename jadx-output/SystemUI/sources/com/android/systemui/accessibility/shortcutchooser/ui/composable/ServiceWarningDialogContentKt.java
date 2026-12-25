package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import android.accessibilityservice.AccessibilityServiceInfo;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ServiceWarningDialogContentKt {
    public static final void ServiceWarningDialogContent(AccessibilityServiceInfo accessibilityServiceInfo, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1539071782);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(accessibilityServiceInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1539071782, i2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ServiceWarningDialogContent (ServiceWarningDialogContent.kt:39)");
            }
            ServiceWarningDialogContentKt$$ExternalSyntheticLambda0 serviceWarningDialogContentKt$$ExternalSyntheticLambda0 = new ServiceWarningDialogContentKt$$ExternalSyntheticLambda0();
            serviceWarningDialogContentKt$$ExternalSyntheticLambda0.f$0 = accessibilityServiceInfo;
            serviceWarningDialogContentKt$$ExternalSyntheticLambda0.f$1 = function0;
            serviceWarningDialogContentKt$$ExternalSyntheticLambda0.f$2 = function02;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-570882736, true, serviceWarningDialogContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ServiceWarningDialogContentKt$$ExternalSyntheticLambda1 serviceWarningDialogContentKt$$ExternalSyntheticLambda1 = new ServiceWarningDialogContentKt$$ExternalSyntheticLambda1();
            serviceWarningDialogContentKt$$ExternalSyntheticLambda1.f$0 = accessibilityServiceInfo;
            serviceWarningDialogContentKt$$ExternalSyntheticLambda1.f$1 = function0;
            serviceWarningDialogContentKt$$ExternalSyntheticLambda1.f$2 = function02;
            serviceWarningDialogContentKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(serviceWarningDialogContentKt$$ExternalSyntheticLambda1);
        }
    }
}
