package com.android.systemui.notifications.intelligence.rules.shared.model;

import com.android.systemui.notifications.intelligence.rules.shared.model.RuleValue;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DraftFilterModel {
    private final RuleValue includedApps;
    private final KeywordsModel keywords;
    private final RuleValue people;

    public DraftFilterModel(RuleValue ruleValue, RuleValue ruleValue2, KeywordsModel keywordsModel) {
        this.people = ruleValue;
        this.includedApps = ruleValue2;
        this.keywords = keywordsModel;
    }

    public static /* synthetic */ DraftFilterModel copy$default(DraftFilterModel draftFilterModel, RuleValue.Specified specified, RuleValue.Specified specified2, KeywordsModel keywordsModel, int i) {
        RuleValue ruleValue = specified;
        if ((i & 1) != 0) {
            ruleValue = draftFilterModel.people;
        }
        RuleValue ruleValue2 = specified2;
        if ((i & 2) != 0) {
            ruleValue2 = draftFilterModel.includedApps;
        }
        if ((i & 4) != 0) {
            keywordsModel = draftFilterModel.keywords;
        }
        return draftFilterModel.copy(ruleValue, ruleValue2, keywordsModel);
    }

    public final RuleValue component1() {
        return this.people;
    }

    public final RuleValue component2() {
        return this.includedApps;
    }

    public final KeywordsModel component3() {
        return this.keywords;
    }

    public final DraftFilterModel copy(RuleValue ruleValue, RuleValue ruleValue2, KeywordsModel keywordsModel) {
        return new DraftFilterModel(ruleValue, ruleValue2, keywordsModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraftFilterModel)) {
            return false;
        }
        DraftFilterModel draftFilterModel = (DraftFilterModel) obj;
        return Intrinsics.areEqual(this.people, draftFilterModel.people) && Intrinsics.areEqual(this.includedApps, draftFilterModel.includedApps) && Intrinsics.areEqual(this.keywords, draftFilterModel.keywords);
    }

    public final boolean getHasAmbiguousValues() {
        return (this.people instanceof RuleValue.Ambiguous) || (this.includedApps instanceof RuleValue.Ambiguous);
    }

    public final RuleValue getIncludedApps() {
        return this.includedApps;
    }

    public final KeywordsModel getKeywords() {
        return this.keywords;
    }

    public final RuleValue getPeople() {
        return this.people;
    }

    public final int hashCode() {
        RuleValue ruleValue = this.people;
        int iHashCode = (ruleValue == null ? 0 : ruleValue.hashCode()) * 31;
        RuleValue ruleValue2 = this.includedApps;
        int iHashCode2 = (iHashCode + (ruleValue2 == null ? 0 : ruleValue2.hashCode())) * 31;
        KeywordsModel keywordsModel = this.keywords;
        return iHashCode2 + (keywordsModel != null ? keywordsModel.hashCode() : 0);
    }

    public String toString() {
        return "DraftFilterModel(people=" + this.people + ", includedApps=" + this.includedApps + ", keywords=" + this.keywords + ")";
    }
}
