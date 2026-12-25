package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultLazyListPrefetchStrategy implements LazyListPrefetchStrategy {
    private LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;
    public int indexToPrefetch;
    public int initialNestedPrefetchItemCount;
    public float previousPassDelta;
    public int previousPassItemCount;
    public boolean wasScrollingForward;

    public static int calculateIndexToPrefetch(LazyListMeasureResult lazyListMeasureResult, boolean z) {
        return z ? ((LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.last((List) lazyListMeasureResult.getVisibleItemsInfo()))).getIndex() + 1 : ((LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.first((List) lazyListMeasureResult.getVisibleItemsInfo()))).getIndex() - 1;
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public /* bridge */ /* synthetic */ PrefetchScheduler getPrefetchScheduler() {
        return super.getPrefetchScheduler();
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onNestedPrefetch(NestedPrefetchScope nestedPrefetchScope, int i) {
        LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl = (LazyLayoutPrefetchState.NestedPrefetchScopeImpl) nestedPrefetchScope;
        int nestedPrefetchItemCount = nestedPrefetchScopeImpl.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : nestedPrefetchScopeImpl.getNestedPrefetchItemCount();
        for (int i2 = 0; i2 < nestedPrefetchItemCount; i2++) {
            nestedPrefetchScopeImpl.schedulePrecomposition(i + i2);
        }
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onScroll(LazyListPrefetchScope lazyListPrefetchScope, float f, LazyListLayoutInfo lazyListLayoutInfo) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle2;
        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListLayoutInfo;
        if (!lazyListMeasureResult.getVisibleItemsInfo().isEmpty()) {
            boolean z = f < 0.0f;
            int iCalculateIndexToPrefetch = calculateIndexToPrefetch(lazyListMeasureResult, z);
            if (iCalculateIndexToPrefetch >= 0 && iCalculateIndexToPrefetch < lazyListMeasureResult.getTotalItemsCount()) {
                if (iCalculateIndexToPrefetch != this.indexToPrefetch) {
                    if (this.wasScrollingForward != z) {
                        this.indexToPrefetch = -1;
                        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle3 = this.currentPrefetchHandle;
                        if (prefetchHandle3 != null) {
                            prefetchHandle3.cancel();
                        }
                        this.currentPrefetchHandle = null;
                    }
                    this.wasScrollingForward = z;
                    this.indexToPrefetch = iCalculateIndexToPrefetch;
                    this.currentPrefetchHandle = ((LazyListState$prefetchScope$1) lazyListPrefetchScope).schedulePrefetch(iCalculateIndexToPrefetch, null);
                }
                if (z) {
                    LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.last((List) lazyListMeasureResult.getVisibleItemsInfo()));
                    if (((lazyListMeasuredItem.getSize() + lazyListMeasuredItem.getOffset()) + lazyListMeasureResult.getMainAxisItemSpacing()) - lazyListMeasureResult.getViewportEndOffset() < (-f) && (prefetchHandle2 = this.currentPrefetchHandle) != null) {
                        prefetchHandle2.markAsUrgent();
                    }
                } else if (lazyListMeasureResult.getViewportStartOffset() - ((LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.first((List) lazyListMeasureResult.getVisibleItemsInfo()))).getOffset() < f && (prefetchHandle = this.currentPrefetchHandle) != null) {
                    prefetchHandle.markAsUrgent();
                }
            }
        }
        this.previousPassDelta = f;
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    public void onVisibleItemsUpdated(LazyListPrefetchScope lazyListPrefetchScope, LazyListLayoutInfo lazyListLayoutInfo) {
        int i = this.indexToPrefetch;
        boolean z = this.wasScrollingForward;
        if (i != -1) {
            LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListLayoutInfo;
            if (!lazyListMeasureResult.getVisibleItemsInfo().isEmpty() && i != calculateIndexToPrefetch(lazyListMeasureResult, z)) {
                this.indexToPrefetch = -1;
                LazyLayoutPrefetchState.PrefetchHandle prefetchHandle = this.currentPrefetchHandle;
                if (prefetchHandle != null) {
                    prefetchHandle.cancel();
                }
                this.currentPrefetchHandle = null;
            }
        }
        LazyListMeasureResult lazyListMeasureResult2 = (LazyListMeasureResult) lazyListLayoutInfo;
        int totalItemsCount = lazyListMeasureResult2.getTotalItemsCount();
        int i2 = this.previousPassItemCount;
        if (i2 != -1 && this.previousPassDelta != 0.0f && i2 != totalItemsCount && !lazyListMeasureResult2.getVisibleItemsInfo().isEmpty()) {
            int iCalculateIndexToPrefetch = calculateIndexToPrefetch(lazyListMeasureResult2, this.previousPassDelta < 0.0f);
            if (iCalculateIndexToPrefetch >= 0 && iCalculateIndexToPrefetch < totalItemsCount) {
                this.indexToPrefetch = iCalculateIndexToPrefetch;
                this.currentPrefetchHandle = ((LazyListState$prefetchScope$1) lazyListPrefetchScope).schedulePrefetch(iCalculateIndexToPrefetch, null);
            }
        }
        this.previousPassItemCount = totalItemsCount;
    }
}
