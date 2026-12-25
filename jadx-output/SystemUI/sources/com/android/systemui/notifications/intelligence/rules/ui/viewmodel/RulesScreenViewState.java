package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface RulesScreenViewState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CurrentRules implements RulesScreenViewState {
        public static final CurrentRules INSTANCE = new CurrentRules();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CurrentRules);
        }

        public final int hashCode() {
            return 198094176;
        }

        public String toString() {
            return "CurrentRules";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EditField extends RulesScreenViewState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Action implements EditField {
            private final Function1 onActionSaved;
            private final ActionModel selectedAction;

            public Action(ActionModel actionModel, Function1 function1) {
                this.selectedAction = actionModel;
                this.onActionSaved = function1;
            }

            public final ActionModel component1() {
                return this.selectedAction;
            }

            public final Function1 component2() {
                return this.onActionSaved;
            }

            public final Action copy(ActionModel actionModel, Function1 function1) {
                return new Action(actionModel, function1);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Action)) {
                    return false;
                }
                Action action = (Action) obj;
                return Intrinsics.areEqual(this.selectedAction, action.selectedAction) && Intrinsics.areEqual(this.onActionSaved, action.onActionSaved);
            }

            public final Function1 getOnActionSaved() {
                return this.onActionSaved;
            }

            public final ActionModel getSelectedAction() {
                return this.selectedAction;
            }

            public final int hashCode() {
                return this.onActionSaved.hashCode() + (this.selectedAction.hashCode() * 31);
            }

            public String toString() {
                return "Action(selectedAction=" + this.selectedAction + ", onActionSaved=" + this.onActionSaved + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Apps implements EditField {
            private final Function1 onAppsSaved;
            private final NotificationRuleEditViewModel viewModel;

            public Apps(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1) {
                this.viewModel = notificationRuleEditViewModel;
                this.onAppsSaved = function1;
            }

            public final NotificationRuleEditViewModel component1() {
                return this.viewModel;
            }

            public final Function1 component2() {
                return this.onAppsSaved;
            }

            public final Apps copy(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1) {
                return new Apps(notificationRuleEditViewModel, function1);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Apps)) {
                    return false;
                }
                Apps apps = (Apps) obj;
                return Intrinsics.areEqual(this.viewModel, apps.viewModel) && Intrinsics.areEqual(this.onAppsSaved, apps.onAppsSaved);
            }

            public final Function1 getOnAppsSaved() {
                return this.onAppsSaved;
            }

            public final NotificationRuleEditViewModel getViewModel() {
                return this.viewModel;
            }

            public final int hashCode() {
                return this.onAppsSaved.hashCode() + (this.viewModel.hashCode() * 31);
            }

            public String toString() {
                return "Apps(viewModel=" + this.viewModel + ", onAppsSaved=" + this.onAppsSaved + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Keywords implements EditField {
            private final Function1 onKeywordsSaved;
            private final NotificationRuleEditViewModel viewModel;

            public Keywords(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1) {
                this.viewModel = notificationRuleEditViewModel;
                this.onKeywordsSaved = function1;
            }

            public final NotificationRuleEditViewModel component1() {
                return this.viewModel;
            }

            public final Function1 component2() {
                return this.onKeywordsSaved;
            }

            public final Keywords copy(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1) {
                return new Keywords(notificationRuleEditViewModel, function1);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Keywords)) {
                    return false;
                }
                Keywords keywords = (Keywords) obj;
                return Intrinsics.areEqual(this.viewModel, keywords.viewModel) && Intrinsics.areEqual(this.onKeywordsSaved, keywords.onKeywordsSaved);
            }

            public final Function1 getOnKeywordsSaved() {
                return this.onKeywordsSaved;
            }

            public final NotificationRuleEditViewModel getViewModel() {
                return this.viewModel;
            }

            public final int hashCode() {
                return this.onKeywordsSaved.hashCode() + (this.viewModel.hashCode() * 31);
            }

            public String toString() {
                return "Keywords(viewModel=" + this.viewModel + ", onKeywordsSaved=" + this.onKeywordsSaved + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class People implements EditField {
            private final Function1 onPeopleSaved;
            private final NotificationRuleEditViewModel viewModel;

            public People(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1) {
                this.viewModel = notificationRuleEditViewModel;
                this.onPeopleSaved = function1;
            }

            public final NotificationRuleEditViewModel component1() {
                return this.viewModel;
            }

            public final Function1 component2() {
                return this.onPeopleSaved;
            }

            public final People copy(NotificationRuleEditViewModel notificationRuleEditViewModel, Function1 function1) {
                return new People(notificationRuleEditViewModel, function1);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof People)) {
                    return false;
                }
                People people = (People) obj;
                return Intrinsics.areEqual(this.viewModel, people.viewModel) && Intrinsics.areEqual(this.onPeopleSaved, people.onPeopleSaved);
            }

            public final Function1 getOnPeopleSaved() {
                return this.onPeopleSaved;
            }

            public final NotificationRuleEditViewModel getViewModel() {
                return this.viewModel;
            }

            public final int hashCode() {
                return this.onPeopleSaved.hashCode() + (this.viewModel.hashCode() * 31);
            }

            public String toString() {
                return "People(viewModel=" + this.viewModel + ", onPeopleSaved=" + this.onPeopleSaved + ")";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EditRule implements RulesScreenViewState {
        private final NotificationRuleEditViewModel viewModel;

        public EditRule(NotificationRuleEditViewModel notificationRuleEditViewModel) {
            this.viewModel = notificationRuleEditViewModel;
        }

        public final NotificationRuleEditViewModel component1() {
            return this.viewModel;
        }

        public final EditRule copy(NotificationRuleEditViewModel notificationRuleEditViewModel) {
            return new EditRule(notificationRuleEditViewModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EditRule) && Intrinsics.areEqual(this.viewModel, ((EditRule) obj).viewModel);
        }

        public final NotificationRuleEditViewModel getViewModel() {
            return this.viewModel;
        }

        public final int hashCode() {
            return this.viewModel.hashCode();
        }

        public String toString() {
            return "EditRule(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FreeformTextRuleCreation implements RulesScreenViewState {
        private final NotificationRuleFreeformTextCreationViewModel viewModel;

        public FreeformTextRuleCreation(NotificationRuleFreeformTextCreationViewModel notificationRuleFreeformTextCreationViewModel) {
            this.viewModel = notificationRuleFreeformTextCreationViewModel;
        }

        public final NotificationRuleFreeformTextCreationViewModel component1() {
            return this.viewModel;
        }

        public final FreeformTextRuleCreation copy(NotificationRuleFreeformTextCreationViewModel notificationRuleFreeformTextCreationViewModel) {
            return new FreeformTextRuleCreation(notificationRuleFreeformTextCreationViewModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FreeformTextRuleCreation) && Intrinsics.areEqual(this.viewModel, ((FreeformTextRuleCreation) obj).viewModel);
        }

        public final NotificationRuleFreeformTextCreationViewModel getViewModel() {
            return this.viewModel;
        }

        public final int hashCode() {
            return this.viewModel.hashCode();
        }

        public String toString() {
            return "FreeformTextRuleCreation(viewModel=" + this.viewModel + ")";
        }
    }
}
