package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.ScrollIndicatorState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyGridState$_scrollIndicatorState$1 implements ScrollIndicatorState {
    public /* synthetic */ LazyGridState this$0;

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getContentSize() {
        return LazyGridLayoutInfoKt.calculateContentSize(this.this$0.getLayoutInfo());
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getScrollOffset() {
        LazyGridItemInfo lazyGridItemInfo;
        LazyGridItemInfo lazyGridItemInfo2;
        LazyGridState lazyGridState = this.this$0;
        LazyGridState.Companion companion = LazyGridState.Companion;
        LazyGridLayoutInfo layoutInfo = lazyGridState.getLayoutInfo();
        List<LazyGridItemInfo> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        Orientation orientation = layoutInfo.getOrientation();
        List<LazyGridItemInfo> list = visibleItemsInfo;
        int size = list.size();
        int i = 0;
        while (true) {
            lazyGridItemInfo = null;
            if (i >= size) {
                lazyGridItemInfo2 = null;
                break;
            }
            lazyGridItemInfo2 = visibleItemsInfo.get(i);
            if (((LazyGridMeasuredItem) lazyGridItemInfo2).getIndex() == lazyGridState.getFirstVisibleItemIndex()) {
                break;
            }
            i++;
        }
        LazyGridItemInfo lazyGridItemInfo3 = lazyGridItemInfo2;
        int iLineIndex = lazyGridItemInfo3 != null ? LazyGridItemInfoKt.lineIndex(lazyGridItemInfo3, orientation) : -1;
        if (iLineIndex == -1) {
            int size2 = list.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                LazyGridItemInfo lazyGridItemInfo4 = visibleItemsInfo.get(i2);
                if (LazyGridItemInfoKt.lineIndex(lazyGridItemInfo4, orientation) != -1) {
                    lazyGridItemInfo = lazyGridItemInfo4;
                    break;
                }
                i2++;
            }
            iLineIndex = Math.max(0, (lazyGridItemInfo != null ? LazyGridItemInfoKt.lineIndex(r7, orientation) : 0) - 1);
        }
        return lazyGridState.getFirstVisibleItemScrollOffset() + (LazyGridLayoutInfoKt.visibleLinesAverageMainAxisSize(layoutInfo) * iLineIndex);
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getViewportSize() {
        return LazyGridLayoutInfoKt.getSingleAxisViewportSize(this.this$0.getLayoutInfo());
    }
}
