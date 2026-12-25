package com.android.wm.shell.common.split;

import android.graphics.Point;
import android.graphics.Rect;
import com.android.wm.shell.shared.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ParallaxSpec {
    default float getDimValue(int i, DividerSnapAlgorithm dividerSnapAlgorithm) {
        return Interpolators.DIM_INTERPOLATOR.getInterpolation(Math.max(0.0f, Math.min(dividerSnapAlgorithm.calculateDismissingFraction(i), 1.0f)));
    }

    default int getDimmingSide(int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z) {
        if (i < dividerSnapAlgorithm.getFirstSplitTarget().getPosition()) {
            return z ? 1 : 2;
        }
        if (i > dividerSnapAlgorithm.getLastSplitTarget().getPosition()) {
            return z ? 3 : 4;
        }
        return -1;
    }

    void getParallax(Point point, Point point2, int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z, Rect rect, Rect rect2, Rect rect3, Rect rect4, Rect rect5, int i2, boolean z2, SplitState splitState);
}
