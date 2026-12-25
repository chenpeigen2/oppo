package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.ui.semantics.CollectionInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazySemanticsKt$rememberLazyGridSemanticState$1$1 implements LazyLayoutSemanticState {
    public /* synthetic */ LazyGridState $state;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final CollectionInfo collectionInfo() {
        return new CollectionInfo(-1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public int getContentPadding() {
        LazyGridState lazyGridState = this.$state;
        return lazyGridState.getLayoutInfo().getAfterContentPadding() + lazyGridState.getLayoutInfo().getBeforeContentPadding();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public float getMaxScrollOffset() {
        LazyGridState lazyGridState = this.$state;
        int firstVisibleItemIndex = lazyGridState.getFirstVisibleItemIndex();
        int firstVisibleItemScrollOffset = lazyGridState.getFirstVisibleItemScrollOffset();
        return lazyGridState.getCanScrollForward() ? (firstVisibleItemIndex * 500) + firstVisibleItemScrollOffset + 100.0f : (firstVisibleItemIndex * 500) + firstVisibleItemScrollOffset;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public float getScrollOffset() {
        LazyGridState lazyGridState = this.$state;
        return (lazyGridState.getFirstVisibleItemIndex() * 500) + lazyGridState.getFirstVisibleItemScrollOffset();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public int getViewport() {
        LazyGridState lazyGridState = this.$state;
        return (int) (lazyGridState.getLayoutInfo().getOrientation() == Orientation.Vertical ? lazyGridState.getLayoutInfo().mo563getViewportSizeYbymL2g() & 4294967295L : lazyGridState.getLayoutInfo().mo563getViewportSizeYbymL2g() >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final Object scrollToItem(int i, Continuation continuation) {
        LazyGridState lazyGridState = this.$state;
        LazyGridState.Companion companion = LazyGridState.Companion;
        Object objScrollToItem = lazyGridState.scrollToItem(i, 0, continuation);
        return objScrollToItem == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScrollToItem : Unit.INSTANCE;
    }
}
