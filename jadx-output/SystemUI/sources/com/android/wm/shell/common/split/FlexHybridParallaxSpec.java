package com.android.wm.shell.common.split;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FlexHybridParallaxSpec implements ParallaxSpec {
    private float fastDim(float f) {
        float f2 = com.android.wm.shell.shared.split.SplitScreenConstants.DEFAULT_OFFSCREEN_DIM;
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, com.android.wm.shell.shared.split.SplitScreenConstants.DEFAULT_OFFSCREEN_DIM, Interpolators.FAST_DIM_INTERPOLATOR.getInterpolation(f), f2);
    }

    private float slowDim(float f) {
        return Interpolators.DIM_INTERPOLATOR.getInterpolation(f) * com.android.wm.shell.shared.split.SplitScreenConstants.DEFAULT_OFFSCREEN_DIM;
    }

    @Override // com.android.wm.shell.common.split.ParallaxSpec
    public float getDimValue(int i, DividerSnapAlgorithm dividerSnapAlgorithm) {
        if (!dividerSnapAlgorithm.areOffscreenRatiosSupported()) {
            return super.getDimValue(i, dividerSnapAlgorithm);
        }
        int position = dividerSnapAlgorithm.getDismissStartTarget().getPosition();
        int position2 = dividerSnapAlgorithm.getFirstSplitTarget().getPosition();
        int position3 = dividerSnapAlgorithm.getSecondSplitTarget().getPosition();
        int position4 = dividerSnapAlgorithm.getSecondLastSplitTarget().getPosition();
        int position5 = dividerSnapAlgorithm.getLastSplitTarget().getPosition();
        int position6 = dividerSnapAlgorithm.getDismissEndTarget().getPosition();
        boolean z = false;
        boolean z2 = position <= i && i < position2;
        boolean z3 = position2 <= i && i < position3;
        boolean z4 = position4 <= i && i < position5;
        if (position5 <= i && i <= position6) {
            z = true;
        }
        if (z2) {
            return fastDim((position2 - i) / (position2 - position));
        }
        if (z3) {
            return slowDim((position3 - i) / (position3 - position2));
        }
        if (z4) {
            return slowDim((i - position4) / (position5 - position4));
        }
        if (z) {
            return fastDim((i - position5) / (position6 - position5));
        }
        return 0.0f;
    }

    @Override // com.android.wm.shell.common.split.ParallaxSpec
    public int getDimmingSide(int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z) {
        int position = dividerSnapAlgorithm.areOffscreenRatiosSupported() ? dividerSnapAlgorithm.getSecondSplitTarget().getPosition() : dividerSnapAlgorithm.getFirstSplitTarget().getPosition();
        int position2 = dividerSnapAlgorithm.areOffscreenRatiosSupported() ? dividerSnapAlgorithm.getSecondLastSplitTarget().getPosition() : dividerSnapAlgorithm.getLastSplitTarget().getPosition();
        if (i < position) {
            return z ? 1 : 2;
        }
        if (i > position2) {
            return z ? 3 : 4;
        }
        return -1;
    }

    @Override // com.android.wm.shell.common.split.ParallaxSpec
    public void getParallax(Point point, Point point2, int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z, Rect rect, Rect rect2, Rect rect3, Rect rect4, Rect rect5, int i2, boolean z2, SplitState splitState) {
        if (splitState.get() != 100) {
            if (!z2) {
                if (z) {
                    point.x = -((rect2.left - rect3.left) / 2);
                    return;
                } else {
                    point.y = -((rect2.top - rect3.top) / 2);
                    return;
                }
            }
            if (z) {
                point.x = ListPopupWindow$$ExternalSyntheticOutline0.m(rect2.right, rect3.right, 2, rect.left - rect2.left);
                return;
            } else {
                point.y = ListPopupWindow$$ExternalSyntheticOutline0.m(rect2.bottom, rect3.bottom, 2, rect.top - rect2.top);
                return;
            }
        }
        if (z2) {
            if (z) {
                point.x = (rect2.right - rect3.right) + (rect.left - rect2.left);
                return;
            } else {
                point.y = (rect2.bottom - rect3.bottom) + (rect.top - rect2.top);
                return;
            }
        }
        if (z) {
            int i3 = rect.left - rect4.left;
            point2.x = rect5.left + i3 + (rect4.right - rect5.right);
        } else {
            int i4 = rect.top - rect4.top;
            point2.y = rect5.top + i4 + (rect4.bottom - rect5.bottom);
        }
    }
}
