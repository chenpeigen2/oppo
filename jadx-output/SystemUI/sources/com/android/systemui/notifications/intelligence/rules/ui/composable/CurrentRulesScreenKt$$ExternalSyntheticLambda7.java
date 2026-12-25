package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextStyles;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CurrentRulesScreenKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ RuleModel f$0;
    public /* synthetic */ NotificationRulesScreenViewModel f$1;
    public /* synthetic */ TextStyles f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        CurrentRulesScreenKt.CurrentRule(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
