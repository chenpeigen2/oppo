package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RuleEditableTextHelperKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ NotificationRuleEditViewModel f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.invoke(new RulesScreenViewState.EditField.Apps(this.f$1, this.f$2));
                break;
            case 1:
                this.f$0.invoke(new RulesScreenViewState.EditField.People(this.f$1, this.f$2));
                break;
            default:
                this.f$0.invoke(new RulesScreenViewState.EditField.Keywords(this.f$1, this.f$2));
                break;
        }
        return Unit.INSTANCE;
    }
}
