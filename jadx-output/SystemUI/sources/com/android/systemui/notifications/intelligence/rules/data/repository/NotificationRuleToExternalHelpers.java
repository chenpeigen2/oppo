package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.app.NotificationRule;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.FilterModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.IncludedAppsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRuleToExternalHelpers {
    public static final NotificationRuleToExternalHelpers INSTANCE = new NotificationRuleToExternalHelpers();

    public final NotificationRule toExternalRuleFormat(RuleModel ruleModel) {
        NotificationRule.Filter filterBuild;
        FilterModel filter = ruleModel.getFilter();
        if (filter == null || !filter.getHasContent()) {
            filterBuild = null;
        } else {
            NotificationRule.Filter.Builder builder = new NotificationRule.Filter.Builder();
            PeopleModel people = filter.getPeople();
            if (people != null) {
                List<PersonModel> people2 = people.getPeople();
                ArrayList arrayList = new ArrayList();
                for (Object obj : people2) {
                    if (obj instanceof PersonModel.Contact) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    builder.addContact(((PersonModel.Contact) obj2).getLookupUri());
                }
                List<PersonModel> people3 = people.getPeople();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : people3) {
                    if (obj3 instanceof PersonModel.ConversationPartner) {
                        arrayList2.add(obj3);
                    }
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj4 = arrayList2.get(i);
                    i++;
                    builder.addShortcutId(((PersonModel.ConversationPartner) obj4).getId());
                }
            }
            IncludedAppsModel includedApps = filter.getIncludedApps();
            if (includedApps != null) {
                Iterator<T> it = includedApps.getApps().iterator();
                while (it.hasNext()) {
                    builder.addIncludedPackageUid(((AppModel) it.next()).getUid());
                }
            }
            KeywordsModel keywords = filter.getKeywords();
            if (keywords != null) {
                Iterator<T> it2 = keywords.getKeywords().iterator();
                while (it2.hasNext()) {
                    builder.addKeyword((String) it2.next());
                }
            }
            filterBuild = builder.build();
        }
        NotificationRule.Builder builder2 = new NotificationRule.Builder(ruleModel.getId(), NotificationRuleConversionHelper.INSTANCE.toExternalModel(ruleModel.getAction()));
        if (filterBuild != null) {
            builder2.addFilter(filterBuild);
        }
        return builder2.build();
    }
}
