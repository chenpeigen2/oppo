package androidx.window.embedding;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActivityRule extends EmbeddingRule {
    public final boolean alwaysExpand;
    private final Set<ActivityFilter> filters;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public boolean alwaysExpand;
        private final Set<ActivityFilter> filters;
        private String tag;

        public Builder(Set<ActivityFilter> set) {
            this.filters = set;
        }

        public final ActivityRule build() {
            return new ActivityRule(this.tag, this.filters, this.alwaysExpand);
        }

        public final Builder setAlwaysExpand(boolean z) {
            this.alwaysExpand = z;
            return this;
        }

        public final Builder setTag(String str) {
            this.tag = str;
            return this;
        }
    }

    public ActivityRule(String str, Set<ActivityFilter> set, boolean z) {
        super(str);
        this.filters = set;
        this.alwaysExpand = z;
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityRule) || !super.equals(obj)) {
            return false;
        }
        ActivityRule activityRule = (ActivityRule) obj;
        return Intrinsics.areEqual(this.filters, activityRule.filters) && this.alwaysExpand == activityRule.alwaysExpand;
    }

    public final boolean getAlwaysExpand() {
        return this.alwaysExpand;
    }

    public final Set<ActivityFilter> getFilters() {
        return this.filters;
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public final int hashCode() {
        return Boolean.hashCode(this.alwaysExpand) + ((this.filters.hashCode() + (super.hashCode() * 31)) * 31);
    }

    public final ActivityRule plus$window(ActivityFilter activityFilter) {
        return new ActivityRule(getTag(), SetsKt___SetsKt.plus(this.filters, activityFilter), this.alwaysExpand);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ActivityRule:{tag={");
        sb.append(getTag());
        sb.append("},filters={");
        sb.append(this.filters);
        sb.append("}, alwaysExpand={");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m("}}", sb, this.alwaysExpand);
    }
}
