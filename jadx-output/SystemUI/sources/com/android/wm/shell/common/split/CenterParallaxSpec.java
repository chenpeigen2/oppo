package com.android.wm.shell.common.split;

import android.graphics.Point;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class CenterParallaxSpec implements ParallaxSpec {
    @Override // com.android.wm.shell.common.split.ParallaxSpec
    public void getParallax(Point point, Point point2, int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z, Rect rect, Rect rect2, Rect rect3, Rect rect4, Rect rect5, int i2, boolean z2, SplitState splitState) {
        if (z) {
            point.x = (rect2.width() - rect3.width()) / 2;
        } else {
            point.y = (rect2.height() - rect3.height()) / 2;
        }
    }
}
