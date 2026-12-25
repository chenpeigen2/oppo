package androidx.compose.foundation.lazy;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyListPrefetchStrategyKt {
    public static final LazyListPrefetchStrategy LazyListPrefetchStrategy(int i) {
        DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy = new DefaultLazyListPrefetchStrategy();
        defaultLazyListPrefetchStrategy.initialNestedPrefetchItemCount = i;
        defaultLazyListPrefetchStrategy.indexToPrefetch = -1;
        defaultLazyListPrefetchStrategy.previousPassItemCount = -1;
        VarHandle.storeStoreFence();
        return defaultLazyListPrefetchStrategy;
    }
}
