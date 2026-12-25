package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt;
import androidx.compose.foundation.lazy.layout.CacheWindowScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyListCacheWindowScope implements CacheWindowScope {
    public LazyListLayoutInfo layoutInfo;
    public LazyListPrefetchScope prefetchScope;

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public Density getDensity() {
        LazyListLayoutInfo layoutInfo = getLayoutInfo();
        LazyListMeasureResult lazyListMeasureResult = layoutInfo instanceof LazyListMeasureResult ? (LazyListMeasureResult) layoutInfo : null;
        if (lazyListMeasureResult != null) {
            return lazyListMeasureResult.getDensity();
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getFirstVisibleLineIndex() {
        return ((LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.first((List) ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo()))).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public boolean getHasVisibleItems() {
        return !((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public final int getLastIndexInLine(int i) {
        return i;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getLastLineIndex() {
        if (getTotalItemsCount() == 0) {
            return -1;
        }
        return getTotalItemsCount() - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getLastVisibleLineIndex() {
        return ((LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.last((List) ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo()))).getIndex();
    }

    public final LazyListLayoutInfo getLayoutInfo() {
        LazyListLayoutInfo lazyListLayoutInfo = this.layoutInfo;
        if (lazyListLayoutInfo != null) {
            return lazyListLayoutInfo;
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getMainAxisExtraSpaceEnd() {
        LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.last((List) ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo()));
        return Math.abs((((LazyListMeasureResult) getLayoutInfo()).getMainAxisItemSpacing() + (lazyListMeasuredItem.getSize() + lazyListMeasuredItem.getOffset())) - ((LazyListMeasureResult) getLayoutInfo()).getViewportEndOffset());
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getMainAxisExtraSpaceStart() {
        int beforeContentPadding = ((LazyListMeasureResult) getLayoutInfo()).getBeforeContentPadding() + ((LazyListMeasuredItem) ((LazyListItemInfo) CollectionsKt___CollectionsKt.first((List) ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo()))).getOffset();
        if (beforeContentPadding > 0) {
            beforeContentPadding = 0;
        }
        return Math.abs(beforeContentPadding);
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getMainAxisViewportSize() {
        return LazyListSnapLayoutInfoProviderKt.getSingleAxisViewportSize(getLayoutInfo());
    }

    public final LazyListPrefetchScope getPrefetchScope() {
        LazyListPrefetchScope lazyListPrefetchScope = this.prefetchScope;
        if (lazyListPrefetchScope != null) {
            return lazyListPrefetchScope;
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getTotalItemsCount() {
        return ((LazyListMeasureResult) getLayoutInfo()).getTotalItemsCount();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public final int getVisibleItemLine(int i) {
        return ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo().get(i).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public final int getVisibleItemSize(int i) {
        return ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo().get(i).getSize();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getVisibleLineCount() {
        return ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo().size();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public Object getVisibleLineKey(int i) {
        return ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo().get(i).getKey();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public List<LazyLayoutPrefetchState.PrefetchHandle> schedulePrefetch(int i, Function2 function2) {
        LazyListPrefetchScope prefetchScope = getPrefetchScope();
        LazyListCacheWindowScope$$ExternalSyntheticLambda0 lazyListCacheWindowScope$$ExternalSyntheticLambda0 = new LazyListCacheWindowScope$$ExternalSyntheticLambda0();
        lazyListCacheWindowScope$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        return CollectionsKt__CollectionsJVMKt.listOf(((LazyListState$prefetchScope$1) prefetchScope).schedulePrefetch(i, lazyListCacheWindowScope$$ExternalSyntheticLambda0));
    }

    public final void setLayoutInfo(LazyListLayoutInfo lazyListLayoutInfo) {
        this.layoutInfo = lazyListLayoutInfo;
    }

    public final void setPrefetchScope(LazyListPrefetchScope lazyListPrefetchScope) {
        this.prefetchScope = lazyListPrefetchScope;
    }
}
