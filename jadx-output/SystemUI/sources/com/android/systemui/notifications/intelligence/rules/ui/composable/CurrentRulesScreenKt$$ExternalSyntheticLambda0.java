package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextStyles;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CurrentRulesScreenKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NotificationRulesScreenViewModel f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ TextStyles f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationRulesScreenViewModel notificationRulesScreenViewModel = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        TextStyles textStyles = this.f$3;
        Function1 function1 = this.f$4;
        LazyListScope lazyListScope = (LazyListScope) obj;
        CurrentRulesScreenKt$$ExternalSyntheticLambda2 currentRulesScreenKt$$ExternalSyntheticLambda2 = new CurrentRulesScreenKt$$ExternalSyntheticLambda2();
        currentRulesScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
        currentRulesScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
        VarHandle.storeStoreFence();
        LazyListScope.item$default(lazyListScope, "Title", ComposableLambdaKt.composableLambdaInstance(-770111851, true, currentRulesScreenKt$$ExternalSyntheticLambda2), 2);
        for (RuleModel ruleModel : notificationRulesScreenViewModel.getRules()) {
            Integer numValueOf = Integer.valueOf(ruleModel.getId());
            CurrentRulesScreenKt$$ExternalSyntheticLambda3 currentRulesScreenKt$$ExternalSyntheticLambda3 = new CurrentRulesScreenKt$$ExternalSyntheticLambda3();
            currentRulesScreenKt$$ExternalSyntheticLambda3.f$0 = ruleModel;
            currentRulesScreenKt$$ExternalSyntheticLambda3.f$1 = notificationRulesScreenViewModel;
            currentRulesScreenKt$$ExternalSyntheticLambda3.f$2 = textStyles;
            currentRulesScreenKt$$ExternalSyntheticLambda3.f$3 = function1;
            VarHandle.storeStoreFence();
            LazyListScope.item$default(lazyListScope, numValueOf, ComposableLambdaKt.composableLambdaInstance(2020864671, true, currentRulesScreenKt$$ExternalSyntheticLambda3), 2);
        }
        return Unit.INSTANCE;
    }
}
