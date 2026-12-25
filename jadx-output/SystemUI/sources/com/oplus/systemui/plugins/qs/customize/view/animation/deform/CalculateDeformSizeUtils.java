package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CalculateDeformSizeUtils {
    public static final CalculateDeformSizeUtils INSTANCE = new CalculateDeformSizeUtils();
    private static final String TAG = "CalculateDeformSizeUtils";

    public static final SpanSize calculateSpanSize(CellCalculatorManager.LayoutConstraint layoutConstraint, CellCalculatorManager.CellSize cellSize, int i, int i2) {
        int capsuleWidth = layoutConstraint.getCapsuleWidth();
        int cellWidth = cellSize.getCellWidth();
        int cellHeight = cellSize.getCellHeight();
        if (cellWidth == 0 || cellHeight == 0) {
            return SpanCache.INSTANCE.spanSize(1, 1);
        }
        int i3 = ((cellWidth - capsuleWidth) / 2) + i + ((int) (cellWidth * 0.5f));
        return SpanCache.INSTANCE.spanSize(i3 / cellWidth, ((layoutConstraint.getLayoutMarginTop() + i2) + ((int) (cellHeight * 0.5f))) / cellHeight);
    }
}
