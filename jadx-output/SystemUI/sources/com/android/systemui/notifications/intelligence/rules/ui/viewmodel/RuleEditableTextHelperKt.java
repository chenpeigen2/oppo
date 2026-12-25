package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.IncludedAppsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleValue;
import com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreenKt$$ExternalSyntheticLambda0;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RuleEditableTextHelperKt {
    public static final RuleDisplayModel buildEditableRuleText(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Resources resources, Logger logger) {
        TextModel.SingleFieldTextModel singleFieldTextModelCreateFieldText;
        TextModel.SingleFieldTextModel singleFieldTextModelCreateFieldText2;
        RuleValue includedApps = notificationRuleEditViewModel.getRule().getFilter().getIncludedApps();
        final int i = 1;
        TextModel.SingleFieldTextModel singleFieldTextModelCreateMultiItemText = null;
        if (includedApps != null) {
            final int i2 = 0;
            RuleEditableTextHelperKt$$ExternalSyntheticLambda0 ruleEditableTextHelperKt$$ExternalSyntheticLambda0 = new RuleEditableTextHelperKt$$ExternalSyntheticLambda0(0);
            ruleEditableTextHelperKt$$ExternalSyntheticLambda0.f$0 = function1;
            ruleEditableTextHelperKt$$ExternalSyntheticLambda0.f$1 = notificationRuleEditViewModel;
            ruleEditableTextHelperKt$$ExternalSyntheticLambda0.f$2 = function12;
            VarHandle.storeStoreFence();
            singleFieldTextModelCreateFieldText = createFieldText(new FieldDataModel(includedApps, includedApps instanceof RuleValue.Specified ? ((IncludedAppsModel) ((RuleValue.Specified) includedApps).getValue()).getApps() : CollectionsKt__CollectionsKt.emptyList(), new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleEditableTextHelperKt$$ExternalSyntheticLambda1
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
            }, new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleEditableTextHelperKt$$ExternalSyntheticLambda1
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
            }, ruleEditableTextHelperKt$$ExternalSyntheticLambda0, ItemTextStringConstants.INSTANCE.getIncludedAppString()), resources, logger);
        } else {
            singleFieldTextModelCreateFieldText = null;
        }
        RuleValue people = notificationRuleEditViewModel.getRule().getFilter().getPeople();
        final int i3 = 2;
        if (people != null) {
            RuleEditableTextHelperKt$$ExternalSyntheticLambda0 ruleEditableTextHelperKt$$ExternalSyntheticLambda02 = new RuleEditableTextHelperKt$$ExternalSyntheticLambda0(1);
            ruleEditableTextHelperKt$$ExternalSyntheticLambda02.f$0 = function1;
            ruleEditableTextHelperKt$$ExternalSyntheticLambda02.f$1 = notificationRuleEditViewModel;
            ruleEditableTextHelperKt$$ExternalSyntheticLambda02.f$2 = function13;
            VarHandle.storeStoreFence();
            final int i4 = 3;
            singleFieldTextModelCreateFieldText2 = createFieldText(new FieldDataModel(people, people instanceof RuleValue.Specified ? ((PeopleModel) ((RuleValue.Specified) people).getValue()).getPeople() : CollectionsKt__CollectionsKt.emptyList(), new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleEditableTextHelperKt$$ExternalSyntheticLambda1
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
            }, new Function1() { // from class: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RuleEditableTextHelperKt$$ExternalSyntheticLambda1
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
            }, ruleEditableTextHelperKt$$ExternalSyntheticLambda02, ItemTextStringConstants.INSTANCE.getPersonString()), resources, logger);
        } else {
            singleFieldTextModelCreateFieldText2 = null;
        }
        KeywordsModel keywords = notificationRuleEditViewModel.getRule().getFilter().getKeywords();
        if (keywords != null) {
            RuleEditableTextHelperKt$$ExternalSyntheticLambda0 ruleEditableTextHelperKt$$ExternalSyntheticLambda03 = new RuleEditableTextHelperKt$$ExternalSyntheticLambda0(2);
            ruleEditableTextHelperKt$$ExternalSyntheticLambda03.f$0 = function1;
            ruleEditableTextHelperKt$$ExternalSyntheticLambda03.f$1 = notificationRuleEditViewModel;
            ruleEditableTextHelperKt$$ExternalSyntheticLambda03.f$2 = function14;
            VarHandle.storeStoreFence();
            singleFieldTextModelCreateMultiItemText = TextModelKt.createMultiItemText(keywords.getKeywords(), null, new KeywordChoiceScreenKt$$ExternalSyntheticLambda0(), ruleEditableTextHelperKt$$ExternalSyntheticLambda03, ItemTextStringConstants.INSTANCE.getKeywordString(), resources, logger);
        }
        return RuleCommonTextHelperKt.buildRuleText(singleFieldTextModelCreateFieldText, singleFieldTextModelCreateFieldText2, singleFieldTextModelCreateMultiItemText, TextModelKt.createBundleText(notificationRuleEditViewModel.getRule().getAction(), resources, logger), resources);
    }

    public static final TextModel.SingleFieldTextModel createFieldText(FieldDataModel fieldDataModel, Resources resources, Logger logger) {
        RuleValue currentValue = fieldDataModel.getCurrentValue();
        if (currentValue instanceof RuleValue.Specified) {
            return TextModelKt.createMultiItemText(fieldDataModel.getItems(), fieldDataModel.getIconId(), fieldDataModel.getLabel(), fieldDataModel.getOnClick(), fieldDataModel.getItemTextString(), resources, logger);
        }
        if (currentValue instanceof RuleValue.Ambiguous) {
            return TextModelKt.createAmbiguousText(((RuleValue.Ambiguous) fieldDataModel.getCurrentValue()).getPlaceholderText(), fieldDataModel.getOnClick(), fieldDataModel.getItemTextString(), resources, logger);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
