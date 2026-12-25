package com.android.systemui.notifications.intelligence.rules.domain.interactor;

import com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepository;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRulesInteractorImpl implements NotificationRulesInteractor {
    private final NotificationRulesRepository repository;

    public NotificationRulesInteractorImpl(NotificationRulesRepository notificationRulesRepository) {
        this.repository = notificationRulesRepository;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor
    public Object createDraftRuleFromFreeformText(ActionModel actionModel, String str, Continuation continuation) {
        return this.repository.createDraftRuleFromFreeformText(actionModel, str, continuation);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor
    public List<RuleModel> getRules() {
        return this.repository.getRules();
    }

    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor
    public Object saveRule(DraftRuleModel draftRuleModel, Continuation continuation) {
        return this.repository.saveRule(draftRuleModel, continuation);
    }
}
