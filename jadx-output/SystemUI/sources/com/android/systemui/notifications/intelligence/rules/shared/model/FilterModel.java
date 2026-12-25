package com.android.systemui.notifications.intelligence.rules.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FilterModel {
    private final IncludedAppsModel includedApps;
    private final KeywordsModel keywords;
    private final PeopleModel people;

    public FilterModel(PeopleModel peopleModel, IncludedAppsModel includedAppsModel, KeywordsModel keywordsModel) {
        this.people = peopleModel;
        this.includedApps = includedAppsModel;
        this.keywords = keywordsModel;
    }

    public final PeopleModel component1() {
        return this.people;
    }

    public final IncludedAppsModel component2() {
        return this.includedApps;
    }

    public final KeywordsModel component3() {
        return this.keywords;
    }

    public final FilterModel copy(PeopleModel peopleModel, IncludedAppsModel includedAppsModel, KeywordsModel keywordsModel) {
        return new FilterModel(peopleModel, includedAppsModel, keywordsModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterModel)) {
            return false;
        }
        FilterModel filterModel = (FilterModel) obj;
        return Intrinsics.areEqual(this.people, filterModel.people) && Intrinsics.areEqual(this.includedApps, filterModel.includedApps) && Intrinsics.areEqual(this.keywords, filterModel.keywords);
    }

    public final boolean getHasContent() {
        return (this.people == null && this.includedApps == null && this.keywords == null) ? false : true;
    }

    public final IncludedAppsModel getIncludedApps() {
        return this.includedApps;
    }

    public final KeywordsModel getKeywords() {
        return this.keywords;
    }

    public final PeopleModel getPeople() {
        return this.people;
    }

    public final int hashCode() {
        PeopleModel peopleModel = this.people;
        int iHashCode = (peopleModel == null ? 0 : peopleModel.hashCode()) * 31;
        IncludedAppsModel includedAppsModel = this.includedApps;
        int iHashCode2 = (iHashCode + (includedAppsModel == null ? 0 : includedAppsModel.hashCode())) * 31;
        KeywordsModel keywordsModel = this.keywords;
        return iHashCode2 + (keywordsModel != null ? keywordsModel.hashCode() : 0);
    }

    public String toString() {
        return "FilterModel(people=" + this.people + ", includedApps=" + this.includedApps + ", keywords=" + this.keywords + ")";
    }
}
