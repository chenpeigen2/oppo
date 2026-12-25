package com.android.wm.shell.common;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.MathUtils;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MultiDisplayDragMoveBoundsCalculator {
    public static final MultiDisplayDragMoveBoundsCalculator INSTANCE = new MultiDisplayDragMoveBoundsCalculator();
    private static final int OVERHANG_DP = 96;

    private MultiDisplayDragMoveBoundsCalculator() {
    }

    public static final RectF calculateGlobalDpBoundsForDrag(DisplayLayout displayLayout, PointF pointF, Rect rect, DisplayLayout displayLayout2, float f, float f2) {
        PointF pointFLocalPxToGlobalDp = displayLayout.localPxToGlobalDp(Float.valueOf(pointF.x), Float.valueOf(pointF.y));
        PointF pointFLocalPxToGlobalDp2 = displayLayout2.localPxToGlobalDp(Float.valueOf(f), Float.valueOf(f2));
        PointF pointFLocalPxToGlobalDp3 = displayLayout.localPxToGlobalDp(Integer.valueOf(rect.left), Integer.valueOf(rect.top));
        float fPxToDp = displayLayout.pxToDp(Integer.valueOf(rect.width()));
        float fPxToDp2 = displayLayout.pxToDp(Integer.valueOf(rect.height()));
        float f3 = (pointFLocalPxToGlobalDp2.x - pointFLocalPxToGlobalDp.x) + pointFLocalPxToGlobalDp3.x;
        float f4 = (pointFLocalPxToGlobalDp2.y - pointFLocalPxToGlobalDp.y) + pointFLocalPxToGlobalDp3.y;
        return new RectF(f3, f4, fPxToDp + f3, fPxToDp2 + f4);
    }

    public static final Rect constrainBoundsForDisplay(Rect rect, DisplayLayout displayLayout, boolean z, float f, int i) {
        if (displayLayout != null) {
            Rect rect2 = new Rect(0, 0, displayLayout.width(), displayLayout.height());
            int i2 = -((int) displayLayout.dpToPx(96));
            rect2.inset(i2, i2);
            if (!rect2.contains(rect)) {
                Rect rect3 = new Rect();
                rect3.setIntersect(rect2, rect);
                if (z) {
                    return new Rect(rect3);
                }
                if (rect.width() <= 0 || rect.height() <= 0 || rect3.width() <= 0 || rect3.height() <= 0) {
                    return rect3;
                }
                float fWidth = rect3.width() / rect.width();
                float fHeight = (rect3.height() - i) / (rect.height() - i);
                float fMin = MathUtils.min(fWidth, fHeight);
                boolean zContains = rect2.contains(rect.left, rect.top);
                boolean zContains2 = rect2.contains(rect.right, rect.top);
                if (zContains && zContains2) {
                    return INSTANCE.scaleWithHorizontalOrigin(rect, fMin, f, i);
                }
                if (zContains) {
                    return INSTANCE.scaleWithHorizontalOrigin(rect, fMin, rect.left, i);
                }
                if (zContains2) {
                    return INSTANCE.scaleWithHorizontalOrigin(rect, fMin, rect.right, i);
                }
                if (fWidth > fHeight) {
                    return INSTANCE.scaleWithHorizontalOrigin(rect, fHeight, f, i);
                }
                int i3 = rect2.left;
                int i4 = rect.top;
                return new Rect(i3, i4, rect2.right, ((int) Math.ceil((rect.height() - i) * fWidth)) + i4 + i);
            }
        }
        return rect;
    }

    public static final Rect convertGlobalDpToLocalPxForRect(RectF rectF, DisplayLayout displayLayout) {
        PointF pointFGlobalDpToLocalPx = displayLayout.globalDpToLocalPx(Float.valueOf(rectF.left), Float.valueOf(rectF.top));
        PointF pointFGlobalDpToLocalPx2 = displayLayout.globalDpToLocalPx(Float.valueOf(rectF.right), Float.valueOf(rectF.bottom));
        return new Rect((int) pointFGlobalDpToLocalPx.x, (int) pointFGlobalDpToLocalPx.y, (int) pointFGlobalDpToLocalPx2.x, (int) pointFGlobalDpToLocalPx2.y);
    }

    private final Rect scaleWithHorizontalOrigin(Rect rect, float f, float f2, int i) {
        int iCeil = (int) Math.ceil(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.left, f2, f, f2));
        int iCeil2 = (int) Math.ceil(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.right, f2, f, f2));
        int iCeil3 = ((int) Math.ceil((rect.height() - i) * f)) + i;
        int i2 = rect.top;
        return new Rect(iCeil, i2, iCeil2, iCeil3 + i2);
    }
}
