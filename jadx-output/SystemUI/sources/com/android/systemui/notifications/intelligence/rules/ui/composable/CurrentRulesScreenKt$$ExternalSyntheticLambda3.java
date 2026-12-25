package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextStyles;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CurrentRulesScreenKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ RuleModel f$0;
    public /* synthetic */ NotificationRulesScreenViewModel f$1;
    public /* synthetic */ TextStyles f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        RuleModel ruleModel = this.f$0;
        NotificationRulesScreenViewModel notificationRulesScreenViewModel = this.f$1;
        TextStyles textStyles = this.f$2;
        Function1 function1 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020864671, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.CurrentRulesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CurrentRulesScreen.kt:79)");
            }
            CurrentRulesScreenKt.CurrentRule(ruleModel, notificationRulesScreenViewModel, textStyles, function1, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
