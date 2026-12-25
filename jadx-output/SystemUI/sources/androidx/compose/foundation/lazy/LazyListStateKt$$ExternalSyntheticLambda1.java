package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyListStateKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ LazyListStateKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new LazyListState(this.f$0, this.f$1, (LazyListPrefetchStrategy) this.f$2);
            default:
                return new LazyListState((LazyLayoutCacheWindow) this.f$2, this.f$0, this.f$1);
        }
    }
}
