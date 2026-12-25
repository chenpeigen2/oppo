package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.reflection.Predicate2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$$ExternalSyntheticLambda2 implements Predicate2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitPlaceholderRule f$0;

    @Override // androidx.window.reflection.Predicate2
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        SplitPlaceholderRule splitPlaceholderRule = this.f$0;
        switch (i) {
            case 0:
                Activity activity = (Activity) obj;
                EmbeddingAdapter.Companion companion = EmbeddingAdapter.Companion;
                Set<ActivityFilter> filters = splitPlaceholderRule.getFilters();
                if (!(filters instanceof Collection) || !filters.isEmpty()) {
                    Iterator<T> it = filters.iterator();
                    while (it.hasNext()) {
                        if (((ActivityFilter) it.next()).matchesActivity(activity)) {
                            break;
                        }
                    }
                }
                break;
            default:
                Intent intent = (Intent) obj;
                EmbeddingAdapter.Companion companion2 = EmbeddingAdapter.Companion;
                Set<ActivityFilter> filters2 = splitPlaceholderRule.getFilters();
                if (!(filters2 instanceof Collection) || !filters2.isEmpty()) {
                    Iterator<T> it2 = filters2.iterator();
                    while (it2.hasNext()) {
                        if (((ActivityFilter) it2.next()).matchesIntent(intent)) {
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }
}
