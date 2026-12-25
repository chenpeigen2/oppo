package com.android.systemui.notifications.intelligence.rules.ui.composable;

import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CurrentRulesScreenKt$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ RuleModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.invoke(DraftRuleModel.Companion.toDraft(this.f$1));
        return Unit.INSTANCE;
    }
}
