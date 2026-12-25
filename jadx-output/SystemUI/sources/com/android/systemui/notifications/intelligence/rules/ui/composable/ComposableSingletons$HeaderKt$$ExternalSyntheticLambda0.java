package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$HeaderKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$HeaderKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1861997432, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$HeaderKt.lambda$-1861997432.<anonymous> (Header.kt:41)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                AppModel appModel = (AppModel) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-216337863, iIntValue2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$AppChoiceScreenKt.lambda$-216337863.<anonymous> (AppChoiceScreen.kt:61)");
                }
                AppChoiceScreenKt.AppIcon(appModel, null, composer2, iIntValue2 & 14, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 2:
                AppModel appModel2 = (AppModel) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-719186066, iIntValue3, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$CurrentRulesScreenKt.lambda$-719186066.<anonymous> (CurrentRulesScreen.kt:110)");
                }
                AppChoiceScreenKt.AppIcon(appModel2, null, composer3, iIntValue3 & 14, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 3:
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1635256421, iIntValue4, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$CurrentRulesScreenKt.lambda$1635256421.<anonymous> (CurrentRulesScreen.kt:140)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.notification_rules_edit, composer4, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                break;
            case 4:
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if (composer5.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(690891353, iIntValue5, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$EditScreenWithSearchKt.lambda$690891353.<anonymous> (EditScreenWithSearch.kt:158)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.notification_rules_search_results, composer5, 0);
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    TextKt.m1734TextNvy7gAk(strStringResource, PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), Dp.m4514constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null), materialTheme.getColorScheme(composer5, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer5, 0).getTitleLargeEmphasized(), composer5, 48, 0, 131064);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                break;
            case 5:
                SelectionHandler selectionHandler = (SelectionHandler) obj;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? composer6.changed(selectionHandler) : composer6.changedInstance(selectionHandler) ? 4 : 2;
                }
                if (composer6.shouldExecute((iIntValue6 & 19) != 18, iIntValue6 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(93727741, iIntValue6, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$KeywordChoiceScreenKt.lambda$93727741.<anonymous> (KeywordChoiceScreen.kt:49)");
                    }
                    KeywordChoiceScreenKt.KeywordInputField(selectionHandler, composer6, iIntValue6 & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6.skipToGroupEnd();
                }
                break;
            case 6:
                AppModel appModel3 = (AppModel) obj;
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1037819199, iIntValue7, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$NotificationRuleEditKt.lambda$1037819199.<anonymous> (NotificationRuleEdit.kt:99)");
                }
                AppChoiceScreenKt.AppIcon(appModel3, null, composer7, iIntValue7 & 14, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                if (composer8.shouldExecute((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-775993442, iIntValue8, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$NotificationRuleEditKt.lambda$-775993442.<anonymous> (NotificationRuleEdit.kt:169)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.add, composer8, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer8, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer8.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
