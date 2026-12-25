package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NotificationRuleEditViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NotificationRuleEditViewModel create(DraftRuleModel draftRuleModel, Function0 function0);
    }

    RuleDisplayModel buildRuleText(Function1 function1, Function0 function0, Resources resources);

    Object fetchInstalledApps(Context context, Continuation continuation);

    Object fetchPeople(String str, ContentResolver contentResolver, Continuation continuation);

    DraftRuleModel getRule();

    Object loadContactBitmapFromUri(Uri uri, Context context, int i, Continuation continuation);

    void onAppsSaved(List<AppModel> list, Function0 function0);

    void onKeywordsSaved(List<String> list, Function0 function0);

    void onPeopleSaved(List<? extends PersonModel> list, Function0 function0);

    void setRule(DraftRuleModel draftRuleModel);
}
