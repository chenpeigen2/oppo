package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LazyGridPrefetchScope {
    List<LazyLayoutPrefetchState.PrefetchHandle> scheduleLinePrefetch(int i);

    default List<LazyLayoutPrefetchState.PrefetchHandle> scheduleLinePrefetch(int i, Function1 function1) {
        return ((LazyGridState$prefetchScope$1) this).scheduleLinePrefetch(i, null);
    }
}
