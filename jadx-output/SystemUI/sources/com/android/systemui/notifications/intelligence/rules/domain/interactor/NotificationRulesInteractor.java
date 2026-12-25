package com.android.systemui.notifications.intelligence.rules.domain.interactor;

import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NotificationRulesInteractor {
    Object createDraftRuleFromFreeformText(ActionModel actionModel, String str, Continuation continuation);

    List<RuleModel> getRules();

    Object saveRule(DraftRuleModel draftRuleModel, Continuation continuation);
}
