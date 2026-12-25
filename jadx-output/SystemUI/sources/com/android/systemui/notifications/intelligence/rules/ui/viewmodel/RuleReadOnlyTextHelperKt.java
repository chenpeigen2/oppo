package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.FilterModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.IncludedAppsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreenKt$$ExternalSyntheticLambda0;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextModel;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RuleReadOnlyTextHelperKt {
    public static final RuleDisplayModel buildReadOnlyRuleText(RuleModel ruleModel, Resources resources, Logger logger) {
        Resources resources2;
        Logger logger2;
        TextModel.SingleFieldTextModel singleFieldTextModelCreateMultiItemText;
        TextModel.SingleFieldTextModel singleFieldTextModelCreateMultiItemText2;
        KeywordsModel keywords;
        PeopleModel people;
        IncludedAppsModel includedApps;
        FilterModel filter = ruleModel.getFilter();
        TextModel.SingleFieldTextModel singleFieldTextModelCreateMultiItemText3 = null;
        if (filter == null || (includedApps = filter.getIncludedApps()) == null) {
            resources2 = resources;
            logger2 = logger;
            singleFieldTextModelCreateMultiItemText = null;
        } else {
            List<AppModel> apps = includedApps.getApps();
            final int i = 0;
            Function1 function1 = new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleReadOnlyTextHelperKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i) {
                        case 0:
                            return ((AppModel) obj).getUniqueId();
                        case 1:
                            return ((AppModel) obj).getLabel();
                        case 2:
                            return ((PersonModel) obj).getId();
                        default:
                            return ((PersonModel) obj).getDisplayLabel();
                    }
                }
            };
            final int i2 = 1;
            resources2 = resources;
            logger2 = logger;
            singleFieldTextModelCreateMultiItemText = TextModelKt.createMultiItemText(apps, function1, new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleReadOnlyTextHelperKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i2) {
                        case 0:
                            return ((AppModel) obj).getUniqueId();
                        case 1:
                            return ((AppModel) obj).getLabel();
                        case 2:
                            return ((PersonModel) obj).getId();
                        default:
                            return ((PersonModel) obj).getDisplayLabel();
                    }
                }
            }, null, ItemTextStringConstants.INSTANCE.getIncludedAppString(), resources2, logger2);
        }
        FilterModel filter2 = ruleModel.getFilter();
        if (filter2 == null || (people = filter2.getPeople()) == null) {
            singleFieldTextModelCreateMultiItemText2 = null;
        } else {
            List<PersonModel> people2 = people.getPeople();
            final int i3 = 2;
            Function1 function12 = new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleReadOnlyTextHelperKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i3) {
                        case 0:
                            return ((AppModel) obj).getUniqueId();
                        case 1:
                            return ((AppModel) obj).getLabel();
                        case 2:
                            return ((PersonModel) obj).getId();
                        default:
                            return ((PersonModel) obj).getDisplayLabel();
                    }
                }
            };
            final int i4 = 3;
            singleFieldTextModelCreateMultiItemText2 = TextModelKt.createMultiItemText(people2, function12, new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleReadOnlyTextHelperKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i4) {
                        case 0:
                            return ((AppModel) obj).getUniqueId();
                        case 1:
                            return ((AppModel) obj).getLabel();
                        case 2:
                            return ((PersonModel) obj).getId();
                        default:
                            return ((PersonModel) obj).getDisplayLabel();
                    }
                }
            }, null, ItemTextStringConstants.INSTANCE.getPersonString(), resources2, logger2);
        }
        FilterModel filter3 = ruleModel.getFilter();
        if (filter3 != null && (keywords = filter3.getKeywords()) != null) {
            singleFieldTextModelCreateMultiItemText3 = TextModelKt.createMultiItemText(keywords.getKeywords(), null, new KeywordChoiceScreenKt$$ExternalSyntheticLambda0(), null, ItemTextStringConstants.INSTANCE.getKeywordString(), resources2, logger2);
        }
        return RuleCommonTextHelperKt.buildRuleText(singleFieldTextModelCreateMultiItemText, singleFieldTextModelCreateMultiItemText2, singleFieldTextModelCreateMultiItemText3, TextModelKt.createBundleText(ruleModel.getAction(), resources2, logger2), resources2);
    }
}
