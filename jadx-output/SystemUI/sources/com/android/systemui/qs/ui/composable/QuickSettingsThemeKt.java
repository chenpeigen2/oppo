package com.android.systemui.qs.ui.composable;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class QuickSettingsThemeKt {
    public static final void QuickSettingsTheme(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(500179343);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(500179343, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsTheme (QuickSettingsTheme.kt:26)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ProvidedValue providedValueProvides = AndroidCompositionLocals_androidKt.getLocalContext().provides((ContextThemeWrapper) objRememberedValue);
            QuickSettingsThemeKt$$ExternalSyntheticLambda0 quickSettingsThemeKt$$ExternalSyntheticLambda0 = new QuickSettingsThemeKt$$ExternalSyntheticLambda0();
            quickSettingsThemeKt$$ExternalSyntheticLambda0.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-980863793, true, quickSettingsThemeKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QuickSettingsThemeKt$$ExternalSyntheticLambda1 quickSettingsThemeKt$$ExternalSyntheticLambda1 = new QuickSettingsThemeKt$$ExternalSyntheticLambda1();
            quickSettingsThemeKt$$ExternalSyntheticLambda1.f$0 = function2;
            quickSettingsThemeKt$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(quickSettingsThemeKt$$ExternalSyntheticLambda1);
        }
    }
}
