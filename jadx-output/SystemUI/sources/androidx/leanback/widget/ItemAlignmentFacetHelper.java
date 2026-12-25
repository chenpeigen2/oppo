package androidx.leanback.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.widget.GridLayoutManager;
import androidx.leanback.widget.ItemAlignmentFacet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ItemAlignmentFacetHelper {
    public static final Rect sRect = new Rect();

    public static int getAlignmentPosition(View view, ItemAlignmentFacet.ItemAlignmentDef itemAlignmentDef, int i) {
        View viewFindViewById;
        int height;
        int width;
        int width2;
        int width3;
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        int i2 = itemAlignmentDef.mViewId;
        if (i2 == 0 || (viewFindViewById = view.findViewById(i2)) == null) {
            viewFindViewById = view;
        }
        int opticalTopInset = itemAlignmentDef.mOffset;
        if (i != 0) {
            if (itemAlignmentDef.mOffsetWithPadding) {
                float f = itemAlignmentDef.mOffsetPercent;
                if (f == 0.0f) {
                    opticalTopInset += viewFindViewById.getPaddingTop();
                } else if (f == 100.0f) {
                    opticalTopInset -= viewFindViewById.getPaddingBottom();
                }
            }
            if (itemAlignmentDef.mOffsetPercent != -1.0f) {
                if (viewFindViewById == view) {
                    layoutParams.getClass();
                    height = viewFindViewById.getHeight() + 0 + 0;
                } else {
                    height = viewFindViewById.getHeight();
                }
                opticalTopInset += (int) ((height * itemAlignmentDef.mOffsetPercent) / 100.0f);
            }
            if (view != viewFindViewById) {
                Rect rect = sRect;
                rect.top = opticalTopInset;
                ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
                opticalTopInset = rect.top - layoutParams.getOpticalTopInset();
            }
            return itemAlignmentDef.mAlignToBaseline ? viewFindViewById.getBaseline() + opticalTopInset : opticalTopInset;
        }
        if (view.getLayoutDirection() != 1) {
            if (itemAlignmentDef.mOffsetWithPadding) {
                float f2 = itemAlignmentDef.mOffsetPercent;
                if (f2 == 0.0f) {
                    opticalTopInset += viewFindViewById.getPaddingLeft();
                } else if (f2 == 100.0f) {
                    opticalTopInset -= viewFindViewById.getPaddingRight();
                }
            }
            if (itemAlignmentDef.mOffsetPercent != -1.0f) {
                if (viewFindViewById == view) {
                    layoutParams.getClass();
                    width = viewFindViewById.getWidth() + 0 + 0;
                } else {
                    width = viewFindViewById.getWidth();
                }
                opticalTopInset += (int) ((width * itemAlignmentDef.mOffsetPercent) / 100.0f);
            }
            if (view == viewFindViewById) {
                return opticalTopInset;
            }
            Rect rect2 = sRect;
            rect2.left = opticalTopInset;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect2);
            return rect2.left - layoutParams.getOpticalLeftInset();
        }
        if (viewFindViewById == view) {
            layoutParams.getClass();
            width2 = viewFindViewById.getWidth() + 0 + 0;
        } else {
            width2 = viewFindViewById.getWidth();
        }
        int paddingLeft = width2 - opticalTopInset;
        if (itemAlignmentDef.mOffsetWithPadding) {
            float f3 = itemAlignmentDef.mOffsetPercent;
            if (f3 == 0.0f) {
                paddingLeft -= viewFindViewById.getPaddingRight();
            } else if (f3 == 100.0f) {
                paddingLeft += viewFindViewById.getPaddingLeft();
            }
        }
        if (itemAlignmentDef.mOffsetPercent != -1.0f) {
            if (viewFindViewById == view) {
                layoutParams.getClass();
                width3 = viewFindViewById.getWidth() + 0 + 0;
            } else {
                width3 = viewFindViewById.getWidth();
            }
            paddingLeft -= (int) ((width3 * itemAlignmentDef.mOffsetPercent) / 100.0f);
        }
        if (view == viewFindViewById) {
            return paddingLeft;
        }
        Rect rect3 = sRect;
        rect3.right = paddingLeft;
        ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect3);
        return layoutParams.getOpticalRightInset() + rect3.right;
    }
}
