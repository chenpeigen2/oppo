package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.ContactsInteractor;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRulesScreenViewModelImpl extends HydratedActivatable implements NotificationRulesScreenViewModel {
    private final List<RulesScreenViewState> backStack;
    private final ContactsInteractor contactsInteractor;
    private final NotificationRulesInteractor interactor;
    private final Logger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends NotificationRulesScreenViewModel.Factory {
        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel.Factory
        /* synthetic */ NotificationRulesScreenViewModel create(List list);

        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel.Factory
        NotificationRulesScreenViewModelImpl create(List<? extends RulesScreenViewState> list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationRulesScreenViewModelImpl(List<? extends RulesScreenViewState> list, NotificationRulesInteractor notificationRulesInteractor, ContactsInteractor contactsInteractor, LogBuffer logBuffer) {
        super(3, null, false);
        this.backStack = list;
        this.interactor = notificationRulesInteractor;
        this.contactsInteractor = contactsInteractor;
        this.logger = new Logger(logBuffer, "ScreenViewModel");
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel
    public RuleDisplayModel buildRuleText(RuleModel ruleModel, Resources resources) {
        return RuleReadOnlyTextHelperKt.buildReadOnlyRuleText(ruleModel, resources, this.logger);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel
    public List<RulesScreenViewState> getBackStack() {
        return this.backStack;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel
    public RulesScreenViewState getCurrentScreen() {
        return getBackStack().get(getBackStack().size() - 1);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel
    public List<RuleModel> getRules() {
        return this.interactor.getRules();
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel
    public Object loadContactBitmapFromUri(Uri uri, Context context, int i, Continuation continuation) {
        return this.contactsInteractor.loadBitmapFromUri(uri, context, i, continuation);
    }
}
