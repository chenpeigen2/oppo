package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CurrentRulesScreenKt {
    public static final void CreateNewRuleAction(Function0 function0, Composer composer, int i) {
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2084173280);
        int i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2084173280, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.CreateNewRuleAction (CurrentRulesScreen.kt:162)");
            }
            function02 = function0;
            IconButtonKt.IconButton(function02, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CurrentRulesScreenKt.INSTANCE.getLambda$335988286$vendor__oplus__packages__apps__systemui__pods__notifications__intelligence__rules__ui__android_common__com_android_systemui_notifications_intelligence_rules_ui_main(), composerStartRestartGroup, (i2 & 14) | 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CurrentRulesScreenKt$$ExternalSyntheticLambda9 currentRulesScreenKt$$ExternalSyntheticLambda9 = new CurrentRulesScreenKt$$ExternalSyntheticLambda9();
            currentRulesScreenKt$$ExternalSyntheticLambda9.f$0 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(currentRulesScreenKt$$ExternalSyntheticLambda9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CurrentRule(com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r36, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel r37, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextStyles r38, kotlin.jvm.functions.Function1 r39, androidx.compose.runtime.Composer r40, int r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.CurrentRulesScreenKt.CurrentRule(com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel, com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextStyles, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CurrentRulesScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel r37, kotlin.jvm.functions.Function0 r38, kotlin.jvm.functions.Function1 r39, kotlin.jvm.functions.Function0 r40, androidx.compose.ui.Modifier r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.CurrentRulesScreenKt.CurrentRulesScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
