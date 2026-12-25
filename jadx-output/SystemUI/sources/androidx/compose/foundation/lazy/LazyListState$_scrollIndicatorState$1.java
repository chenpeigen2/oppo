package androidx.compose.foundation.lazy;

import androidx.compose.foundation.ScrollIndicatorState;
import androidx.compose.foundation.lazy.LazyListState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyListState$_scrollIndicatorState$1 implements ScrollIndicatorState {
    public /* synthetic */ LazyListState this$0;

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getContentSize() {
        return LazyListLayoutInfoKt.calculateContentSize(this.this$0.getLayoutInfo());
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getScrollOffset() {
        LazyListState lazyListState = this.this$0;
        LazyListState.Companion companion = LazyListState.Companion;
        return lazyListState.getFirstVisibleItemScrollOffset() + (lazyListState.getFirstVisibleItemIndex() * LazyListLayoutInfoKt.visibleItemsAverageSize(lazyListState.getLayoutInfo()));
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getViewportSize() {
        return LazyListLayoutInfoKt.getSingleAxisViewportSize(this.this$0.getLayoutInfo());
    }
}
