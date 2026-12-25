package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.runtime.collection.MutableVector;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultLazyGridPrefetchStrategy implements LazyGridPrefetchStrategy {
    public final int initialNestedPrefetchItemCount;
    public float previousPassDelta;
    public boolean wasScrollingForward;
    public int lineToPrefetch = -1;
    private final MutableVector currentLinePrefetchHandles = new MutableVector(new LazyLayoutPrefetchState.PrefetchHandle[16], 0);
    public int previousPassItemCount = -1;

    public DefaultLazyGridPrefetchStrategy(int i) {
        this.initialNestedPrefetchItemCount = i;
    }

    public static int calculateClosestNextItemToPrefetch(LazyGridLayoutInfo lazyGridLayoutInfo, boolean z) {
        return z ? ((LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt___CollectionsKt.last((List) lazyGridLayoutInfo.getVisibleItemsInfo()))).getIndex() + 1 : ((LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt___CollectionsKt.first((List) lazyGridLayoutInfo.getVisibleItemsInfo()))).getIndex() - 1;
    }

    public static int calculateLineIndexToPrefetch(LazyGridLayoutInfo lazyGridLayoutInfo, boolean z) {
        if (z) {
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt___CollectionsKt.last((List) lazyGridLayoutInfo.getVisibleItemsInfo()));
            return (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridMeasuredItem.getRow() : lazyGridMeasuredItem.getColumn()) + 1;
        }
        LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt___CollectionsKt.first((List) lazyGridLayoutInfo.getVisibleItemsInfo()));
        return (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridMeasuredItem2.getRow() : lazyGridMeasuredItem2.getColumn()) - 1;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public /* bridge */ /* synthetic */ PrefetchScheduler getPrefetchScheduler() {
        return super.getPrefetchScheduler();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onNestedPrefetch(NestedPrefetchScope nestedPrefetchScope, int i) {
        LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl = (LazyLayoutPrefetchState.NestedPrefetchScopeImpl) nestedPrefetchScope;
        int nestedPrefetchItemCount = nestedPrefetchScopeImpl.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : nestedPrefetchScopeImpl.getNestedPrefetchItemCount();
        for (int i2 = 0; i2 < nestedPrefetchItemCount; i2++) {
            nestedPrefetchScopeImpl.schedulePrecomposition(i + i2);
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onScroll(LazyGridPrefetchScope lazyGridPrefetchScope, float f, LazyGridLayoutInfo lazyGridLayoutInfo) {
        if (!lazyGridLayoutInfo.getVisibleItemsInfo().isEmpty()) {
            int i = 0;
            boolean z = f < 0.0f;
            int iCalculateLineIndexToPrefetch = calculateLineIndexToPrefetch(lazyGridLayoutInfo, z);
            int iCalculateClosestNextItemToPrefetch = calculateClosestNextItemToPrefetch(lazyGridLayoutInfo, z);
            if (iCalculateClosestNextItemToPrefetch >= 0 && iCalculateClosestNextItemToPrefetch < lazyGridLayoutInfo.getTotalItemsCount()) {
                if (iCalculateLineIndexToPrefetch != this.lineToPrefetch && iCalculateLineIndexToPrefetch >= 0) {
                    if (this.wasScrollingForward != z) {
                        MutableVector mutableVector = this.currentLinePrefetchHandles;
                        Object[] objArr = mutableVector.content;
                        int size = mutableVector.getSize();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i2]).cancel();
                        }
                    }
                    this.wasScrollingForward = z;
                    this.lineToPrefetch = iCalculateLineIndexToPrefetch;
                    this.currentLinePrefetchHandles.clear();
                    MutableVector mutableVector2 = this.currentLinePrefetchHandles;
                    mutableVector2.addAll(mutableVector2.getSize(), (List<Object>) ((LazyGridState$prefetchScope$1) lazyGridPrefetchScope).scheduleLinePrefetch(iCalculateLineIndexToPrefetch, null));
                }
                if (z) {
                    LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt___CollectionsKt.last((List) lazyGridLayoutInfo.getVisibleItemsInfo());
                    if (((LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(lazyGridItemInfo, lazyGridLayoutInfo.getOrientation()) + LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(lazyGridItemInfo, lazyGridLayoutInfo.getOrientation())) + lazyGridLayoutInfo.getMainAxisItemSpacing()) - lazyGridLayoutInfo.getViewportEndOffset() < (-f)) {
                        MutableVector mutableVector3 = this.currentLinePrefetchHandles;
                        Object[] objArr2 = mutableVector3.content;
                        int size2 = mutableVector3.getSize();
                        while (i < size2) {
                            ((LazyLayoutPrefetchState.PrefetchHandle) objArr2[i]).markAsUrgent();
                            i++;
                        }
                    }
                } else if (lazyGridLayoutInfo.getViewportStartOffset() - LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis((LazyGridItemInfo) CollectionsKt___CollectionsKt.first((List) lazyGridLayoutInfo.getVisibleItemsInfo()), lazyGridLayoutInfo.getOrientation()) < f) {
                    MutableVector mutableVector4 = this.currentLinePrefetchHandles;
                    Object[] objArr3 = mutableVector4.content;
                    int size3 = mutableVector4.getSize();
                    while (i < size3) {
                        ((LazyLayoutPrefetchState.PrefetchHandle) objArr3[i]).markAsUrgent();
                        i++;
                    }
                }
            }
        }
        this.previousPassDelta = f;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    public void onVisibleItemsUpdated(LazyGridPrefetchScope lazyGridPrefetchScope, LazyGridLayoutInfo lazyGridLayoutInfo) {
        int i = this.lineToPrefetch;
        boolean z = this.wasScrollingForward;
        if (i != -1 && !lazyGridLayoutInfo.getVisibleItemsInfo().isEmpty() && i != calculateLineIndexToPrefetch(lazyGridLayoutInfo, z)) {
            this.lineToPrefetch = -1;
            MutableVector mutableVector = this.currentLinePrefetchHandles;
            Object[] objArr = mutableVector.content;
            int size = mutableVector.getSize();
            for (int i2 = 0; i2 < size; i2++) {
                ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i2]).cancel();
            }
            this.currentLinePrefetchHandles.clear();
        }
        int totalItemsCount = lazyGridLayoutInfo.getTotalItemsCount();
        int i3 = this.previousPassItemCount;
        if (i3 != -1 && this.previousPassDelta != 0.0f && i3 != totalItemsCount && !lazyGridLayoutInfo.getVisibleItemsInfo().isEmpty()) {
            int iCalculateLineIndexToPrefetch = calculateLineIndexToPrefetch(lazyGridLayoutInfo, this.previousPassDelta < 0.0f);
            int iCalculateClosestNextItemToPrefetch = calculateClosestNextItemToPrefetch(lazyGridLayoutInfo, this.previousPassDelta < 0.0f);
            if (iCalculateClosestNextItemToPrefetch >= 0 && iCalculateClosestNextItemToPrefetch < lazyGridLayoutInfo.getTotalItemsCount() && iCalculateLineIndexToPrefetch != this.lineToPrefetch && iCalculateLineIndexToPrefetch >= 0) {
                this.lineToPrefetch = iCalculateLineIndexToPrefetch;
                this.currentLinePrefetchHandles.clear();
                MutableVector mutableVector2 = this.currentLinePrefetchHandles;
                mutableVector2.addAll(mutableVector2.getSize(), (List<Object>) ((LazyGridState$prefetchScope$1) lazyGridPrefetchScope).scheduleLinePrefetch(iCalculateLineIndexToPrefetch, null));
            }
        }
        this.previousPassItemCount = totalItemsCount;
    }
}
