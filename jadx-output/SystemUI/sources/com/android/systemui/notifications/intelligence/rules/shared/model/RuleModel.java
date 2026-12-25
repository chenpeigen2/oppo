package com.android.systemui.notifications.intelligence.rules.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RuleModel {
    private final ActionModel action;
    private final FilterModel filter;
    public final int id;

    public RuleModel(int i, ActionModel actionModel, FilterModel filterModel) {
        this.id = i;
        this.action = actionModel;
        this.filter = filterModel;
    }

    public final ActionModel component2() {
        return this.action;
    }

    public final FilterModel component3() {
        return this.filter;
    }

    public final RuleModel copy(int i, ActionModel actionModel, FilterModel filterModel) {
        return new RuleModel(i, actionModel, filterModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RuleModel)) {
            return false;
        }
        RuleModel ruleModel = (RuleModel) obj;
        return this.id == ruleModel.id && Intrinsics.areEqual(this.action, ruleModel.action) && Intrinsics.areEqual(this.filter, ruleModel.filter);
    }

    public final ActionModel getAction() {
        return this.action;
    }

    public final FilterModel getFilter() {
        return this.filter;
    }

    public final int getId() {
        return this.id;
    }

    public final int hashCode() {
        int iHashCode = (this.action.hashCode() + (Integer.hashCode(this.id) * 31)) * 31;
        FilterModel filterModel = this.filter;
        return iHashCode + (filterModel == null ? 0 : filterModel.hashCode());
    }

    public String toString() {
        return "RuleModel(id=" + this.id + ", action=" + this.action + ", filter=" + this.filter + ")";
    }
}
