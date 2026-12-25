package androidx.compose.foundation.pager;

import androidx.compose.foundation.ScrollIndicatorState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PagerState$_scrollIndicatorState$1 implements ScrollIndicatorState {
    public /* synthetic */ PagerState this$0;

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getContentSize() {
        PagerState pagerState = this.this$0;
        return PagerLayoutInfoKt.calculateContentSize(pagerState.getLayoutInfo(), pagerState.getPageCount());
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getScrollOffset() {
        PagerState pagerState = this.this$0;
        long pageSizeWithSpacing$foundation = (pagerState.getPageSizeWithSpacing$foundation() * pagerState.firstVisiblePage) + pagerState.firstVisiblePageOffset;
        if (pageSizeWithSpacing$foundation > 2147483647L) {
            pageSizeWithSpacing$foundation = 2147483647L;
        }
        return (int) pageSizeWithSpacing$foundation;
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getViewportSize() {
        return PagerLayoutInfoKt.getMainAxisViewportSize(this.this$0.getLayoutInfo());
    }
}
