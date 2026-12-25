package com.android.wm.shell.common.split;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FlexParallaxSpec implements ParallaxSpec {
    final Rect mTempRect = new Rect();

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
        int position3 = dividerSnapAlgorithm.getMiddleTarget().getPosition();
        int position4 = dividerSnapAlgorithm.getLastSplitTarget().getPosition();
        int position5 = dividerSnapAlgorithm.getDismissEndTarget().getPosition();
        boolean z = false;
        boolean z2 = position <= i && i < position2;
        boolean z3 = position2 <= i && i < position3;
        boolean z4 = position3 <= i && i < position4;
        if (position4 <= i && i <= position5) {
            z = true;
        }
        if (z2) {
            return fastDim((position2 - i) / (position2 - position));
        }
        if (z3) {
            return slowDim((position3 - i) / (position3 - position2));
        }
        if (z4) {
            return slowDim((i - position3) / (position4 - position3));
        }
        if (z) {
            return fastDim((i - position4) / (position5 - position4));
        }
        return 0.0f;
    }

    @Override // com.android.wm.shell.common.split.ParallaxSpec
    public int getDimmingSide(int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z) {
        if (i < dividerSnapAlgorithm.getMiddleTarget().getPosition()) {
            return z ? 1 : 2;
        }
        if (i > dividerSnapAlgorithm.getMiddleTarget().getPosition()) {
            return z ? 3 : 4;
        }
        return -1;
    }

    @Override // com.android.wm.shell.common.split.ParallaxSpec
    public void getParallax(Point point, Point point2, int i, DividerSnapAlgorithm dividerSnapAlgorithm, boolean z, Rect rect, Rect rect2, Rect rect3, Rect rect4, Rect rect5, int i2, boolean z2, SplitState splitState) {
        boolean zContains = rect.contains(rect2);
        boolean zContains2 = rect.contains(rect5);
        if (splitState.get() == 100) {
            if (z2) {
                if (z) {
                    point.x = rect2.width() - rect3.width();
                    return;
                } else {
                    point.y = rect2.height() - rect3.height();
                    return;
                }
            }
            if (z) {
                point2.x = rect4.width() - rect5.width();
                return;
            } else {
                point2.y = rect4.height() - rect5.height();
                return;
            }
        }
        if (!zContains && zContains2) {
            if (z2) {
                if (z) {
                    point.x = rect2.width() - rect3.width();
                    return;
                } else {
                    point.y = rect2.height() - rect3.height();
                    return;
                }
            }
            return;
        }
        this.mTempRect.set(rect2);
        Point point3 = new Point();
        if (!zContains2) {
            if (this.mTempRect.intersect(rect)) {
                int i3 = rect2.left;
                int i4 = rect.left;
                if (i3 < i4) {
                    point3.x = i4 - i3;
                }
                int i5 = rect2.top;
                int i6 = rect.top;
                if (i5 < i6) {
                    point3.y = i6 - i5;
                }
            }
            if (!z2) {
                if (z) {
                    point2.x = rect4.width() - rect5.width();
                } else {
                    point2.y = rect4.height() - rect5.height();
                }
            }
        }
        if (z) {
            point.x = ((this.mTempRect.width() - rect3.width()) / 2) + point3.x;
        } else {
            point.y = ((this.mTempRect.height() - rect3.height()) / 2) + point3.y;
        }
    }
}
