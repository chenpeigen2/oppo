package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.CacheWindowScope;
import androidx.compose.foundation.lazy.layout.CachedItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PagerCacheWindowScope implements CacheWindowScope {
    private final Function0 itemCount;
    public PagerMeasureResult layoutInfo;
    public LazyLayoutPrefetchState state;

    public PagerCacheWindowScope(Function0 function0) {
        this.itemCount = function0;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public Density getDensity() {
        return getLayoutInfo().getDensity();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getFirstVisibleLineIndex() {
        if (getLayoutInfo().getVisiblePagesInfo().isEmpty()) {
            return -1;
        }
        long index = ((MeasuredPage) CollectionsKt___CollectionsKt.first((List) getLayoutInfo().getVisiblePagesInfo())).getIndex() - getLayoutInfo().getBeyondViewportPageCount();
        if (index < 0) {
            index = 0;
        }
        return (int) index;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public boolean getHasVisibleItems() {
        return !getLayoutInfo().getVisiblePagesInfo().isEmpty();
    }

    public final Function0 getItemCount() {
        return this.itemCount;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public final int getLastIndexInLine(int i) {
        return i;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getLastLineIndex() {
        if (getLayoutInfo().getVisiblePagesInfo().isEmpty()) {
            return -1;
        }
        return getTotalItemsCount() - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getLastVisibleLineIndex() {
        if (getLayoutInfo().getVisiblePagesInfo().isEmpty()) {
            return -1;
        }
        long index = ((MeasuredPage) CollectionsKt___CollectionsKt.last((List) getLayoutInfo().getVisiblePagesInfo())).getIndex() + getLayoutInfo().getBeyondViewportPageCount();
        long totalItemsCount = getTotalItemsCount() - 1;
        if (index > totalItemsCount) {
            index = totalItemsCount;
        }
        return (int) index;
    }

    public final PagerMeasureResult getLayoutInfo() {
        PagerMeasureResult pagerMeasureResult = this.layoutInfo;
        if (pagerMeasureResult != null) {
            return pagerMeasureResult;
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getMainAxisExtraSpaceEnd() {
        if (getLayoutInfo().getVisiblePagesInfo().isEmpty()) {
            return 0;
        }
        return Math.abs((getLayoutInfo().getPageSpacing() + (getLayoutInfo().getPageSize() + ((MeasuredPage) CollectionsKt___CollectionsKt.last((List) getLayoutInfo().getVisiblePagesInfo())).getOffset())) - getLayoutInfo().getViewportEndOffset());
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getMainAxisExtraSpaceStart() {
        if (getLayoutInfo().getVisiblePagesInfo().isEmpty()) {
            return 0;
        }
        int beforeContentPadding = getLayoutInfo().getBeforeContentPadding() + ((MeasuredPage) CollectionsKt___CollectionsKt.first((List) getLayoutInfo().getVisiblePagesInfo())).getOffset();
        return Math.abs(beforeContentPadding <= 0 ? beforeContentPadding : 0);
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getMainAxisViewportSize() {
        return PagerLayoutInfoKt.getMainAxisViewportSize(getLayoutInfo());
    }

    public final LazyLayoutPrefetchState getState() {
        LazyLayoutPrefetchState lazyLayoutPrefetchState = this.state;
        if (lazyLayoutPrefetchState != null) {
            return lazyLayoutPrefetchState;
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getTotalItemsCount() {
        return ((Number) this.itemCount.invoke()).intValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public final int getVisibleItemLine(int i) {
        int size = getLayoutInfo().getExtraPagesBefore().size();
        int size2 = getLayoutInfo().getVisiblePagesInfo().size();
        if (i < size) {
            return getLayoutInfo().getExtraPagesBefore().get(i).getIndex();
        }
        if (i >= size && i < size + size2) {
            return getLayoutInfo().getVisiblePagesInfo().get(i - size).getIndex();
        }
        if (i >= size + size2) {
            return getLayoutInfo().getExtraPagesAfter().get((i - size) - size2).getIndex();
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public final int getVisibleItemSize(int i) {
        return getLayoutInfo().getPageSize();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public int getVisibleLineCount() {
        return getLayoutInfo().getExtraPagesAfter().size() + getLayoutInfo().getVisiblePagesInfo().size() + getLayoutInfo().getExtraPagesBefore().size();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public Object getVisibleLineKey(int i) {
        int size = getLayoutInfo().getExtraPagesBefore().size();
        int size2 = getLayoutInfo().getVisiblePagesInfo().size();
        return i < size ? getLayoutInfo().getExtraPagesBefore().get(i).getKey() : (i < size || i >= size + size2) ? i >= size + size2 ? getLayoutInfo().getExtraPagesAfter().get((i - size) - size2).getKey() : CachedItem.NoKey : getLayoutInfo().getVisiblePagesInfo().get(i - size).getKey();
    }

    @Override // androidx.compose.foundation.lazy.layout.CacheWindowScope
    public List<LazyLayoutPrefetchState.PrefetchHandle> schedulePrefetch(int i, Function2 function2) {
        long jM613getChildConstraintsmsEJaDk = getLayoutInfo().m613getChildConstraintsmsEJaDk();
        LazyLayoutPrefetchState state = getState();
        PagerCacheWindowScope$$ExternalSyntheticLambda0 pagerCacheWindowScope$$ExternalSyntheticLambda0 = new PagerCacheWindowScope$$ExternalSyntheticLambda0();
        pagerCacheWindowScope$$ExternalSyntheticLambda0.f$0 = function2;
        pagerCacheWindowScope$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return CollectionsKt__CollectionsJVMKt.listOf(state.m593schedulePrecompositionAndPremeasure_EkL_Y$foundation(i, jM613getChildConstraintsmsEJaDk, true, pagerCacheWindowScope$$ExternalSyntheticLambda0));
    }

    public final void setLayoutInfo(PagerMeasureResult pagerMeasureResult) {
        this.layoutInfo = pagerMeasureResult;
    }

    public final void setState(LazyLayoutPrefetchState lazyLayoutPrefetchState) {
        this.state = lazyLayoutPrefetchState;
    }
}
