package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyListLayoutInfoKt {
    public static final int calculateContentSize(LazyListLayoutInfo lazyListLayoutInfo) {
        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListLayoutInfo;
        int afterContentPadding = lazyListMeasureResult.getAfterContentPadding() + lazyListMeasureResult.getBeforeContentPadding();
        if (lazyListMeasureResult.getTotalItemsCount() == 0) {
            return afterContentPadding;
        }
        return (lazyListMeasureResult.getMainAxisItemSpacing() * (lazyListMeasureResult.getTotalItemsCount() - 1)) + (lazyListMeasureResult.getTotalItemsCount() * (visibleItemsAverageSize(lazyListMeasureResult) - lazyListMeasureResult.getMainAxisItemSpacing())) + afterContentPadding;
    }

    public static final int getSingleAxisViewportSize(LazyListLayoutInfo lazyListLayoutInfo) {
        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListLayoutInfo;
        return (int) (lazyListMeasureResult.getOrientation() == Orientation.Vertical ? lazyListMeasureResult.mo545getViewportSizeYbymL2g() & 4294967295L : lazyListMeasureResult.mo545getViewportSizeYbymL2g() >> 32);
    }

    public static final int visibleItemsAverageSize(LazyListLayoutInfo lazyListLayoutInfo) {
        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListLayoutInfo;
        List<LazyListMeasuredItem> visibleItemsInfo = lazyListMeasureResult.getVisibleItemsInfo();
        if (visibleItemsInfo.isEmpty()) {
            return 0;
        }
        int size = visibleItemsInfo.size();
        int size2 = 0;
        for (int i = 0; i < size; i++) {
            size2 += visibleItemsInfo.get(i).getSize();
        }
        return lazyListMeasureResult.getMainAxisItemSpacing() + (size2 / visibleItemsInfo.size());
    }
}
