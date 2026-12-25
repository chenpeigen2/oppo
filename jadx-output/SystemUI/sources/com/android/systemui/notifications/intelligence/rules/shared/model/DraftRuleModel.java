package com.android.systemui.notifications.intelligence.rules.shared.model;

import com.android.systemui.notifications.intelligence.rules.shared.model.RuleValue;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DraftRuleModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class New implements DraftRuleModel {
        private final ActionModel action;
        private final DraftFilterModel filter;

        public New(ActionModel actionModel, DraftFilterModel draftFilterModel) {
            this.action = actionModel;
            this.filter = draftFilterModel;
        }

        public final ActionModel component1() {
            return this.action;
        }

        public final DraftFilterModel component2() {
            return this.filter;
        }

        public final New copy(ActionModel actionModel, DraftFilterModel draftFilterModel) {
            return new New(actionModel, draftFilterModel);
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public DraftRuleModel copyDraft(ActionModel actionModel, DraftFilterModel draftFilterModel) {
            return super.copyDraft(actionModel, draftFilterModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof New)) {
                return false;
            }
            New r5 = (New) obj;
            return Intrinsics.areEqual(this.action, r5.action) && Intrinsics.areEqual(this.filter, r5.filter);
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public ActionModel getAction() {
            return this.action;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public DraftFilterModel getFilter() {
            return this.filter;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public boolean getHasAmbiguousValues() {
            return super.getHasAmbiguousValues();
        }

        public final int hashCode() {
            return this.filter.hashCode() + (this.action.hashCode() * 31);
        }

        public String toString() {
            return "New(action=" + this.action + ", filter=" + this.filter + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PreExisting implements DraftRuleModel {
        private final ActionModel action;
        private final DraftFilterModel filter;
        public final int id;

        public PreExisting(int i, ActionModel actionModel, DraftFilterModel draftFilterModel) {
            this.id = i;
            this.action = actionModel;
            this.filter = draftFilterModel;
        }

        public final ActionModel component2() {
            return this.action;
        }

        public final DraftFilterModel component3() {
            return this.filter;
        }

        public final PreExisting copy(int i, ActionModel actionModel, DraftFilterModel draftFilterModel) {
            return new PreExisting(i, actionModel, draftFilterModel);
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public DraftRuleModel copyDraft(ActionModel actionModel, DraftFilterModel draftFilterModel) {
            return super.copyDraft(actionModel, draftFilterModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreExisting)) {
                return false;
            }
            PreExisting preExisting = (PreExisting) obj;
            return this.id == preExisting.id && Intrinsics.areEqual(this.action, preExisting.action) && Intrinsics.areEqual(this.filter, preExisting.filter);
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public ActionModel getAction() {
            return this.action;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public DraftFilterModel getFilter() {
            return this.filter;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel
        public boolean getHasAmbiguousValues() {
            return super.getHasAmbiguousValues();
        }

        public final int getId() {
            return this.id;
        }

        public final int hashCode() {
            return this.filter.hashCode() + ((this.action.hashCode() + (Integer.hashCode(this.id) * 31)) * 31);
        }

        public String toString() {
            return "PreExisting(id=" + this.id + ", action=" + this.action + ", filter=" + this.filter + ")";
        }
    }

    static /* synthetic */ DraftRuleModel copyDraft$default(DraftRuleModel draftRuleModel, ActionModel actionModel, DraftFilterModel draftFilterModel, int i) {
        if ((i & 1) != 0) {
            actionModel = draftRuleModel.getAction();
        }
        if ((i & 2) != 0) {
            draftFilterModel = draftRuleModel.getFilter();
        }
        return draftRuleModel.copyDraft(actionModel, draftFilterModel);
    }

    default DraftRuleModel copyDraft(ActionModel actionModel, DraftFilterModel draftFilterModel) {
        if (this instanceof New) {
            return ((New) this).copy(actionModel, draftFilterModel);
        }
        if (this instanceof PreExisting) {
            PreExisting preExisting = (PreExisting) this;
            return preExisting.copy(preExisting.id, actionModel, draftFilterModel);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    ActionModel getAction();

    DraftFilterModel getFilter();

    default boolean getHasAmbiguousValues() {
        return getFilter().getHasAmbiguousValues();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static FilterModel toFullFilter(DraftFilterModel draftFilterModel) {
            if (draftFilterModel.getPeople() == null && draftFilterModel.getIncludedApps() == null && draftFilterModel.getKeywords() == null) {
                return null;
            }
            return new FilterModel((PeopleModel) toFullValue(draftFilterModel.getPeople()), (IncludedAppsModel) toFullValue(draftFilterModel.getIncludedApps()), draftFilterModel.getKeywords());
        }

        public static Object toFullValue(RuleValue ruleValue) {
            if (ruleValue instanceof RuleValue.Specified) {
                return ((RuleValue.Specified) ruleValue).getValue();
            }
            if (ruleValue instanceof RuleValue.Ambiguous) {
                Path$$ExternalSyntheticBUOutline0.m("All values must be specified before a rule can be created");
                return null;
            }
            if (ruleValue == null) {
                return null;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }

        public final DraftRuleModel toDraft(RuleModel ruleModel) {
            int id = ruleModel.getId();
            ActionModel action = ruleModel.getAction();
            FilterModel filter = ruleModel.getFilter();
            PeopleModel people = filter != null ? filter.getPeople() : null;
            RuleValue.Specified specified = people == null ? null : new RuleValue.Specified(people);
            IncludedAppsModel includedApps = filter != null ? filter.getIncludedApps() : null;
            return new PreExisting(id, action, new DraftFilterModel(specified, includedApps == null ? null : new RuleValue.Specified(includedApps), filter != null ? filter.getKeywords() : null));
        }

        public final RuleModel toFullRule(PreExisting preExisting) {
            return new RuleModel(preExisting.getId(), preExisting.getAction(), toFullFilter(preExisting.getFilter()));
        }

        public final RuleModel toFullRule(New r2, int i) {
            return new RuleModel(i, r2.getAction(), toFullFilter(r2.getFilter()));
        }
    }
}
