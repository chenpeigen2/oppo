package androidx.window.embedding;

import android.content.Context;
import android.view.WindowMetrics;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.reflection.Predicate2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$$ExternalSyntheticLambda0 implements Predicate2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitRule f$0;
    public /* synthetic */ Context f$1;

    public /* synthetic */ EmbeddingAdapter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.window.reflection.Predicate2
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                EmbeddingAdapter.Companion companion = EmbeddingAdapter.Companion;
                return ((SplitPinRule) this.f$0).checkParentMetrics$window(this.f$1, (WindowMetrics) obj);
            case 1:
                EmbeddingAdapter.Companion companion2 = EmbeddingAdapter.Companion;
                return ((SplitPlaceholderRule) this.f$0).checkParentMetrics$window(this.f$1, (WindowMetrics) obj);
            default:
                EmbeddingAdapter.Companion companion3 = EmbeddingAdapter.Companion;
                return ((SplitPairRule) this.f$0).checkParentMetrics$window(this.f$1, (WindowMetrics) obj);
        }
    }
}
