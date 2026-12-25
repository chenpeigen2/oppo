package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PagerLayoutInfoKt {
    public static final int calculateContentSize(PagerLayoutInfo pagerLayoutInfo, int i) {
        PagerMeasureResult pagerMeasureResult = (PagerMeasureResult) pagerLayoutInfo;
        int afterContentPadding = pagerMeasureResult.getAfterContentPadding() + pagerMeasureResult.getBeforeContentPadding();
        if (i == 0) {
            return afterContentPadding;
        }
        long j = i;
        long pageSpacing = ((j - 1) * pagerMeasureResult.getPageSpacing()) + (pagerMeasureResult.getPageSize() * j) + afterContentPadding;
        if (pageSpacing > 2147483647L) {
            pageSpacing = 2147483647L;
        }
        return (int) pageSpacing;
    }

    public static final int getMainAxisViewportSize(PagerLayoutInfo pagerLayoutInfo) {
        PagerMeasureResult pagerMeasureResult = (PagerMeasureResult) pagerLayoutInfo;
        return (int) (pagerMeasureResult.getOrientation() == Orientation.Vertical ? pagerMeasureResult.mo609getViewportSizeYbymL2g() & 4294967295L : pagerMeasureResult.mo609getViewportSizeYbymL2g() >> 32);
    }
}
