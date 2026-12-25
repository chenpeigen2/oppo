package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import android.util.Pair;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.reflection.Predicate2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$$ExternalSyntheticLambda5 implements Predicate2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitPairRule f$0;

    @Override // androidx.window.reflection.Predicate2
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        SplitPairRule splitPairRule = this.f$0;
        Pair pair = (Pair) obj;
        switch (i) {
            case 0:
                EmbeddingAdapter.Companion companion = EmbeddingAdapter.Companion;
                Set<SplitPairFilter> filters = splitPairRule.getFilters();
                if (!(filters instanceof Collection) || !filters.isEmpty()) {
                    Iterator<T> it = filters.iterator();
                    while (it.hasNext()) {
                        if (((SplitPairFilter) it.next()).matchesActivityPair((Activity) pair.first, (Activity) pair.second)) {
                            break;
                        }
                    }
                }
                break;
            default:
                EmbeddingAdapter.Companion companion2 = EmbeddingAdapter.Companion;
                Set<SplitPairFilter> filters2 = splitPairRule.getFilters();
                if (!(filters2 instanceof Collection) || !filters2.isEmpty()) {
                    Iterator<T> it2 = filters2.iterator();
                    while (it2.hasNext()) {
                        if (((SplitPairFilter) it2.next()).matchesActivityIntentPair((Activity) pair.first, (Intent) pair.second)) {
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }
}
