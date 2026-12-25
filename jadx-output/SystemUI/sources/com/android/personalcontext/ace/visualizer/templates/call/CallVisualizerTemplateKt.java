package com.android.personalcontext.ace.visualizer.templates.call;

import android.content.Context;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallVisualizerTemplateKt {
    public static final void CallTemplate(CallVisualizerWidget callVisualizerWidget, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-527348137);
        int i2 = i | (composerStartRestartGroup.changedInstance(callVisualizerWidget) ? 4 : 2);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-527348137, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallTemplate (CallVisualizerTemplate.kt:63)");
            }
            CallVisualizerTemplateKt$$ExternalSyntheticLambda0 callVisualizerTemplateKt$$ExternalSyntheticLambda0 = new CallVisualizerTemplateKt$$ExternalSyntheticLambda0(i3);
            callVisualizerTemplateKt$$ExternalSyntheticLambda0.f$0 = callVisualizerWidget;
            VarHandle.storeStoreFence();
            CallTheme(false, false, ComposableLambdaKt.rememberComposableLambda(2143270389, true, callVisualizerTemplateKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallVisualizerTemplateKt$$ExternalSyntheticLambda0 callVisualizerTemplateKt$$ExternalSyntheticLambda02 = new CallVisualizerTemplateKt$$ExternalSyntheticLambda0(i4);
            callVisualizerTemplateKt$$ExternalSyntheticLambda02.f$0 = callVisualizerWidget;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callVisualizerTemplateKt$$ExternalSyntheticLambda02);
        }
    }

    public static final void CallTheme(boolean z, boolean z2, Function2 function2, Composer composer, int i) {
        boolean zIsSystemInDarkTheme;
        boolean z3;
        int i2;
        ColorScheme colorSchemeM1209lightColorScheme_VG5OTI$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(538556685);
        int i3 = i | 50;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                i2 = i3 & (-15);
                zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
                z3 = true;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                i2 = i3 & (-15);
                zIsSystemInDarkTheme = z;
                z3 = z2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538556685, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallTheme (CallVisualizerTemplate.kt:72)");
            }
            if (z3) {
                composerStartRestartGroup.startReplaceGroup(-1855388626);
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                colorSchemeM1209lightColorScheme_VG5OTI$default = zIsSystemInDarkTheme ? DynamicTonalPaletteKt.dynamicDarkColorScheme(context) : DynamicTonalPaletteKt.dynamicLightColorScheme(context);
                composerStartRestartGroup.endReplaceGroup();
            } else if (zIsSystemInDarkTheme) {
                composerStartRestartGroup.startReplaceGroup(-2138055170);
                composerStartRestartGroup.endReplaceGroup();
                colorSchemeM1209lightColorScheme_VG5OTI$default = ColorSchemeKt.m1207darkColorScheme_VG5OTI$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2138053953);
                composerStartRestartGroup.endReplaceGroup();
                colorSchemeM1209lightColorScheme_VG5OTI$default = ColorSchemeKt.m1209lightColorScheme_VG5OTI$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
            }
            ColorScheme colorScheme = colorSchemeM1209lightColorScheme_VG5OTI$default;
            Typography typography = new Typography();
            CallVisualizerTemplateKt$$ExternalSyntheticLambda0 callVisualizerTemplateKt$$ExternalSyntheticLambda0 = new CallVisualizerTemplateKt$$ExternalSyntheticLambda0(2);
            callVisualizerTemplateKt$$ExternalSyntheticLambda0.f$0 = function2;
            VarHandle.storeStoreFence();
            MaterialThemeKt.MaterialTheme(colorScheme, null, typography, ComposableLambdaKt.rememberComposableLambda(773172449, true, callVisualizerTemplateKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 3456, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            zIsSystemInDarkTheme = z;
            z3 = z2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallVisualizerTemplateKt$$ExternalSyntheticLambda3 callVisualizerTemplateKt$$ExternalSyntheticLambda3 = new CallVisualizerTemplateKt$$ExternalSyntheticLambda3();
            callVisualizerTemplateKt$$ExternalSyntheticLambda3.f$0 = zIsSystemInDarkTheme;
            callVisualizerTemplateKt$$ExternalSyntheticLambda3.f$1 = z3;
            callVisualizerTemplateKt$$ExternalSyntheticLambda3.f$2 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callVisualizerTemplateKt$$ExternalSyntheticLambda3);
        }
    }
}
