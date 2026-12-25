package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NotificationRulesScreenViewModel extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NotificationRulesScreenViewModel create(List<? extends RulesScreenViewState> list);
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    RuleDisplayModel buildRuleText(RuleModel ruleModel, Resources resources);

    List<RulesScreenViewState> getBackStack();

    RulesScreenViewState getCurrentScreen();

    List<RuleModel> getRules();

    Object loadContactBitmapFromUri(Uri uri, Context context, int i, Continuation continuation);
}
