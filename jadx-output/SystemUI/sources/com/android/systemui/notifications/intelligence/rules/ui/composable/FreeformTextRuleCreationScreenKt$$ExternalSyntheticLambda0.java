package com.android.systemui.notifications.intelligence.rules.ui.composable;

import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationRuleFreeformTextCreationViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        NotificationRuleFreeformTextCreationViewModel notificationRuleFreeformTextCreationViewModel = this.f$0;
        switch (i) {
            case 0:
                FreeformTextRuleCreationScreenKt$FreeformTextRuleCreationScreen$lambda$2$lambda$1$$inlined$onDispose$1 freeformTextRuleCreationScreenKt$FreeformTextRuleCreationScreen$lambda$2$lambda$1$$inlined$onDispose$1 = new FreeformTextRuleCreationScreenKt$FreeformTextRuleCreationScreen$lambda$2$lambda$1$$inlined$onDispose$1();
                freeformTextRuleCreationScreenKt$FreeformTextRuleCreationScreen$lambda$2$lambda$1$$inlined$onDispose$1.$viewModel$inlined = notificationRuleFreeformTextCreationViewModel;
                VarHandle.storeStoreFence();
                return freeformTextRuleCreationScreenKt$FreeformTextRuleCreationScreen$lambda$2$lambda$1$$inlined$onDispose$1;
            default:
                notificationRuleFreeformTextCreationViewModel.setSelectedAction((ActionModel) obj);
                return Unit.INSTANCE;
        }
    }
}
