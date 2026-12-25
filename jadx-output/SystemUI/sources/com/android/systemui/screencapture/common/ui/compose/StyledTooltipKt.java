package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TooltipAnchorPosition;
import androidx.compose.material3.TooltipDefaults;
import androidx.compose.material3.TooltipKt;
import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.window.PopupPositionProvider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StyledTooltipKt {
    public static final void StyledTooltip(String str, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-143108246);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-143108246, i3, -1, "com.android.systemui.screencapture.common.ui.compose.StyledTooltip (StyledTooltip.kt:33)");
            }
            if (StringsKt__StringsKt.isBlank(str)) {
                composerStartRestartGroup.startReplaceGroup(1566271999);
                function2.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 3) & 14));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1564930443);
                TooltipState tooltipStateRememberTooltipState = TooltipKt.rememberTooltipState(false, false, null, composerStartRestartGroup, 48, 5);
                TooltipDefaults tooltipDefaults = TooltipDefaults.INSTANCE;
                float fM1850getRichTooltipMaxWidthD9Ej5fM = tooltipDefaults.m1850getRichTooltipMaxWidthD9Ej5fM();
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                long jM1201getTertiaryFixed0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1201getTertiaryFixed0d7_KjU();
                long jM1176getOnTertiaryFixed0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1176getOnTertiaryFixed0d7_KjU();
                PopupPositionProvider popupPositionProviderM1853rememberTooltipPositionProviderHu5FAss = tooltipDefaults.m1853rememberTooltipPositionProviderHu5FAss(TooltipAnchorPosition.Companion.m1842getBelowlOKsHw4(), 0.0f, composerStartRestartGroup, 0, 2);
                StyledTooltipKt$$ExternalSyntheticLambda0 styledTooltipKt$$ExternalSyntheticLambda0 = new StyledTooltipKt$$ExternalSyntheticLambda0();
                styledTooltipKt$$ExternalSyntheticLambda0.f$0 = fM1850getRichTooltipMaxWidthD9Ej5fM;
                styledTooltipKt$$ExternalSyntheticLambda0.f$1 = jM1176getOnTertiaryFixed0d7_KjU;
                styledTooltipKt$$ExternalSyntheticLambda0.f$2 = jM1201getTertiaryFixed0d7_KjU;
                styledTooltipKt$$ExternalSyntheticLambda0.f$3 = str;
                VarHandle.storeStoreFence();
                TooltipKt.TooltipBox(popupPositionProviderM1853rememberTooltipPositionProviderHu5FAss, ComposableLambdaKt.rememberComposableLambda(1482388122, true, styledTooltipKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), tooltipStateRememberTooltipState, null, null, false, true, false, function2, composerStartRestartGroup, ((i3 << 21) & 234881024) | 1769520, 152);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            StyledTooltipKt$$ExternalSyntheticLambda1 styledTooltipKt$$ExternalSyntheticLambda1 = new StyledTooltipKt$$ExternalSyntheticLambda1();
            styledTooltipKt$$ExternalSyntheticLambda1.f$0 = str;
            styledTooltipKt$$ExternalSyntheticLambda1.f$1 = function2;
            styledTooltipKt$$ExternalSyntheticLambda1.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(styledTooltipKt$$ExternalSyntheticLambda1);
        }
    }
}
