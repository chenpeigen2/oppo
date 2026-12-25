package com.android.systemui.notifications.intelligence.rules.ui.composable;

import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRuleEditKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                NotificationRuleEditKt$NotificationRuleEdit$lambda$2$lambda$1$$inlined$onDispose$1 notificationRuleEditKt$NotificationRuleEdit$lambda$2$lambda$1$$inlined$onDispose$1 = new NotificationRuleEditKt$NotificationRuleEdit$lambda$2$lambda$1$$inlined$onDispose$1();
                notificationRuleEditKt$NotificationRuleEdit$lambda$2$lambda$1$$inlined$onDispose$1.$viewModel$inlined = (NotificationRuleEditViewModel) obj2;
                VarHandle.storeStoreFence();
                break;
            case 1:
                NotificationRuleEditViewModel notificationRuleEditViewModel = (NotificationRuleEditViewModel) obj2;
                notificationRuleEditViewModel.setRule(DraftRuleModel.copyDraft$default(notificationRuleEditViewModel.getRule(), (ActionModel) obj, null, 2));
                break;
            default:
                ((Function1) obj2).invoke((RulesScreenViewState.EditField) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
