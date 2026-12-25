package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.grid.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class COUIGridRecyclerView extends COUIPercentWidthRecyclerView {
    public int mChildGridNumber;
    public float mChildHeight;
    public float mChildMinHeight;
    public float mChildMinWidth;
    public float mChildWidth;
    public int mColumn;
    public int mGridMarginType;
    public int mGridPadding;
    public float mHorizontalGap;
    public boolean mIsIgnoreChildMargin;
    public float mMinHorizontalGap;
    public int mType;
    public float mVerticalGap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class COUIGridLayoutManager extends GridLayoutManager {
        public COUIGridLayoutManager(Context context) {
            super(context, 1);
        }

        private int getWidthWithoutPadding() {
            return (getWidth() - getPaddingStart()) - getPaddingEnd();
        }

        public float getChildWidth() {
            return COUIGridRecyclerView.this.mChildWidth;
        }

        public int getColumnCount() {
            return COUIGridRecyclerView.this.mColumn;
        }

        public float getHorizontalGap() {
            return COUIGridRecyclerView.this.mHorizontalGap;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public final void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
            int decoratedMeasurementInOther;
            int decoratedMeasurementInOther2;
            int i;
            boolean z;
            int i2;
            View next;
            COUIGridLayoutManager cOUIGridLayoutManager = this;
            int paddingStart = cOUIGridLayoutManager.getPaddingStart();
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            int i3 = paddingStart + cOUIGridRecyclerView.mGridPadding;
            View[] viewArr = cOUIGridLayoutManager.mSet;
            if (viewArr == null || viewArr.length != cOUIGridRecyclerView.mColumn) {
                cOUIGridLayoutManager.mSet = new View[cOUIGridRecyclerView.mColumn];
            }
            int i4 = 0;
            int i5 = 0;
            while (i5 < cOUIGridRecyclerView.mColumn && layoutState.hasMore(state) && (next = layoutState.next(recycler)) != null) {
                cOUIGridLayoutManager.mSet[i5] = next;
                i5++;
            }
            if (i5 == 0) {
                layoutChunkResult.mFinished = true;
                return;
            }
            boolean z2 = layoutState.mItemDirection == 1;
            int i6 = 0;
            int i7 = 0;
            float f = 0.0f;
            while (i6 < cOUIGridRecyclerView.mColumn) {
                View view = cOUIGridLayoutManager.mSet[i6];
                if (view != null) {
                    if (layoutState.mScrapList == null) {
                        if (z2) {
                            cOUIGridLayoutManager.addView(view);
                        } else {
                            cOUIGridLayoutManager.addView(view, i4);
                        }
                    } else if (z2) {
                        cOUIGridLayoutManager.addDisappearingView(view);
                    } else {
                        cOUIGridLayoutManager.addDisappearingView(view, i4);
                    }
                    cOUIGridLayoutManager.calculateItemDecorationsForChild(view, cOUIGridLayoutManager.mDecorInsets);
                    GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
                    Rect rect = layoutParams.mDecorInsets;
                    int i8 = rect.top + rect.bottom;
                    boolean z3 = cOUIGridRecyclerView.mIsIgnoreChildMargin;
                    int i9 = i8 + (z3 ? i4 : ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    int i10 = rect.left + rect.right + (z3 ? 0 : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    if (cOUIGridRecyclerView.mChildHeight == 0.0f) {
                        cOUIGridRecyclerView.mChildHeight = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    }
                    float fRound = Math.round(f + cOUIGridRecyclerView.mChildWidth);
                    float f2 = cOUIGridRecyclerView.mChildWidth - fRound;
                    z = z2;
                    i2 = i6;
                    int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec((int) (fRound + rect.left + rect.right), cOUIGridLayoutManager.mOrientationHelper.getModeInOther(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                    view.measure(childMeasureSpec, RecyclerView.LayoutManager.getChildMeasureSpec(cOUIGridLayoutManager.mOrientationHelper.getTotalSpace(), cOUIGridLayoutManager.getHeightMode(), i9, (int) cOUIGridRecyclerView.mChildHeight, true));
                    int decoratedMeasurement = cOUIGridLayoutManager.mOrientationHelper.getDecoratedMeasurement(view);
                    Log.d("COUIGridRecyclerView", "childWidthSpec = " + View.MeasureSpec.getSize(childMeasureSpec) + " horizontalInsets = " + i10 + " lp.leftMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + "  lp.rightMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + " decorInsets = " + rect.left + " - " + rect.right + " mCurrentPosition = " + layoutState.mCurrentPosition + " x = " + i3);
                    if (decoratedMeasurement > i7) {
                        i7 = decoratedMeasurement;
                    }
                    f = f2;
                } else {
                    z = z2;
                    i2 = i6;
                }
                i6 = i2 + 1;
                z2 = z;
                i4 = 0;
            }
            layoutChunkResult.mConsumed = i7;
            float f3 = 0.0f;
            float f4 = 0.0f;
            int i11 = i3;
            int i12 = 0;
            while (true) {
                int i13 = cOUIGridRecyclerView.mColumn;
                View[] viewArr2 = cOUIGridLayoutManager.mSet;
                if (i12 >= i13) {
                    Arrays.fill(viewArr2, (Object) null);
                    return;
                }
                View view2 = viewArr2[i12];
                if (view2 != null) {
                    GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) view2.getLayoutParams();
                    if (cOUIGridLayoutManager.isLayoutRTL()) {
                        int width = cOUIGridLayoutManager.getWidth() - i11;
                        decoratedMeasurementInOther = width;
                        decoratedMeasurementInOther2 = width - cOUIGridLayoutManager.mOrientationHelper.getDecoratedMeasurementInOther(view2);
                    } else {
                        decoratedMeasurementInOther = cOUIGridLayoutManager.mOrientationHelper.getDecoratedMeasurementInOther(view2) + i11;
                        decoratedMeasurementInOther2 = i11;
                    }
                    int i14 = layoutState.mLayoutDirection;
                    int i15 = layoutState.mOffset;
                    int i16 = layoutChunkResult.mConsumed;
                    if (i14 == -1) {
                        i = i15 - i16;
                    } else {
                        i = i15;
                        i15 = i16 + i15;
                    }
                    cOUIGridLayoutManager.layoutDecoratedWithMargins(view2, decoratedMeasurementInOther2, i, decoratedMeasurementInOther, i15);
                    int iRound = Math.round(f3 + cOUIGridRecyclerView.mChildWidth);
                    float f5 = cOUIGridRecyclerView.mChildWidth - iRound;
                    int iRound2 = Math.round(f4 + cOUIGridRecyclerView.mHorizontalGap);
                    float f6 = cOUIGridRecyclerView.mHorizontalGap - iRound2;
                    i11 = i11 + iRound2 + iRound;
                    if (layoutParams2.mViewHolder.isRemoved() || layoutParams2.mViewHolder.isUpdated()) {
                        layoutChunkResult.mIgnoreConsumed = true;
                    }
                    layoutChunkResult.mFocusable = view2.hasFocusable() | layoutChunkResult.mFocusable;
                    f3 = f5;
                    f4 = f6;
                }
                i12++;
                cOUIGridLayoutManager = this;
            }
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            int i = cOUIGridRecyclerView.mType;
            if (i == 0) {
                MarginType marginType = cOUIGridRecyclerView.mGridMarginType == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
                ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(cOUIGridRecyclerView.getContext(), cOUIGridRecyclerView.getMeasuredWidth(), UIUtil.getScreenHeightMetrics(cOUIGridRecyclerView.getContext())).chooseMargin(marginType);
                responsiveUIModelChooseMargin.chooseMargin(marginType);
                cOUIGridRecyclerView.mChildWidth = responsiveUIModelChooseMargin.width(0, cOUIGridRecyclerView.mChildGridNumber - 1);
                cOUIGridRecyclerView.mHorizontalGap = responsiveUIModelChooseMargin.gutter();
                cOUIGridRecyclerView.mGridPadding = responsiveUIModelChooseMargin.margin();
                cOUIGridRecyclerView.mColumn = responsiveUIModelChooseMargin.columnCount() / cOUIGridRecyclerView.mChildGridNumber;
                StringBuilder sb = new StringBuilder("mChildWidth = ");
                sb.append(cOUIGridRecyclerView.mChildWidth);
                sb.append(" mHorizontalGap = ");
                sb.append(cOUIGridRecyclerView.mHorizontalGap);
                sb.append(" mColumn = ");
                sb.append(cOUIGridRecyclerView.mColumn);
                sb.append(" mGridPadding = ");
                sb.append(cOUIGridRecyclerView.mGridPadding);
                sb.append(" getWidthWithoutPadding() = ");
                Fragment$5$$ExternalSyntheticOutline0.m(getWidthWithoutPadding(), "COUIGridRecyclerView", sb);
            } else if (i == 1) {
                float widthWithoutPadding = getWidthWithoutPadding();
                float f = cOUIGridRecyclerView.mHorizontalGap;
                cOUIGridRecyclerView.mColumn = Math.max(1, (int) ((widthWithoutPadding + f) / (f + cOUIGridRecyclerView.mChildMinWidth)));
                float widthWithoutPadding2 = getWidthWithoutPadding();
                float f2 = cOUIGridRecyclerView.mHorizontalGap;
                float f3 = (widthWithoutPadding2 - (f2 * (r3 - 1))) / cOUIGridRecyclerView.mColumn;
                cOUIGridRecyclerView.mChildWidth = f3;
                float f4 = cOUIGridRecyclerView.mChildHeight;
                if (f4 == 0.0f) {
                    float f5 = cOUIGridRecyclerView.mChildMinHeight;
                    f4 = f5 == 0.0f ? 0.0f : (f5 / cOUIGridRecyclerView.mChildMinWidth) * f3;
                }
                cOUIGridRecyclerView.mChildHeight = f4;
            } else if (i == 2) {
                float widthWithoutPadding3 = getWidthWithoutPadding();
                float f6 = cOUIGridRecyclerView.mMinHorizontalGap;
                cOUIGridRecyclerView.mColumn = Math.max(1, (int) ((widthWithoutPadding3 + f6) / (f6 + cOUIGridRecyclerView.mChildWidth)));
                cOUIGridRecyclerView.mHorizontalGap = (getWidthWithoutPadding() - (cOUIGridRecyclerView.mChildWidth * cOUIGridRecyclerView.mColumn)) / (r4 - 1);
            }
            int i2 = cOUIGridRecyclerView.mColumn;
            if (i2 > 0 && this.mSpanCount != i2) {
                setSpanCount(i2);
            }
            super.onLayoutChildren(recycler, state);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GridItemDecoration extends RecyclerView.ItemDecoration {
        public /* synthetic */ COUIGridRecyclerView this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            COUIGridRecyclerView cOUIGridRecyclerView = this.this$0;
            int i = cOUIGridRecyclerView.mColumn;
            if (childAdapterPosition % i != i - 1) {
                float childAdapterPosition2 = ((recyclerView.getChildAdapterPosition(view) % cOUIGridRecyclerView.mColumn) + 1.0f) * cOUIGridRecyclerView.mHorizontalGap;
                int iRound = Math.round(Math.round(cOUIGridRecyclerView.mHorizontalGap + (childAdapterPosition2 - Math.round(childAdapterPosition2))));
                if (cOUIGridRecyclerView.getLayoutDirection() == 1) {
                    rect.left = iRound;
                } else {
                    rect.right = iRound;
                }
                StringBuilder sb = new StringBuilder("   mHorizontalGap = ");
                ChildHelper$$ExternalSyntheticOutline0.m(cOUIGridRecyclerView.mHorizontalGap, iRound, " horizontalGap = ", " getChildAdapterPosition = ", sb);
                sb.append(recyclerView.getChildAdapterPosition(view));
                sb.append(" outRect = ");
                sb.append(rect);
                Log.d("COUIGridRecyclerView", sb.toString());
            }
            if (recyclerView.getChildAdapterPosition(view) < (((int) Math.ceil(recyclerView.mAdapter.getItemCount() / cOUIGridRecyclerView.mColumn)) - 1) * cOUIGridRecyclerView.mColumn) {
                rect.bottom = (int) cOUIGridRecyclerView.mVerticalGap;
            }
        }
    }

    public COUIGridRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsIgnoreChildMargin = true;
        initAttr(attributeSet, 0);
        initGrid();
    }

    public final void initAttr(AttributeSet attributeSet, int i) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridRecyclerView, i, 0);
            this.mHorizontalGap = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            this.mMinHorizontalGap = typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
            this.mVerticalGap = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.mChildMinWidth = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            this.mChildMinHeight = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            this.mChildHeight = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.mChildWidth = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
            this.mChildGridNumber = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.mGridMarginType = typedArrayObtainStyledAttributes.getInteger(7, 1);
            this.mType = typedArrayObtainStyledAttributes.getInteger(10, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void initGrid() {
        setLayoutManager(new COUIGridLayoutManager(getContext()));
        GridItemDecoration gridItemDecoration = new GridItemDecoration();
        gridItemDecoration.this$0 = this;
        VarHandle.storeStoreFence();
        addItemDecoration(gridItemDecoration);
        setPercentIndentEnabled(false);
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthRecyclerView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        invalidateItemDecorations();
    }

    public void setChildGridNumber(int i) {
        this.mChildGridNumber = i;
        requestLayout();
    }

    public void setChildHeight(float f) {
        this.mChildHeight = f;
        requestLayout();
    }

    public void setChildMinHeight(float f) {
        this.mChildMinHeight = f;
        requestLayout();
    }

    public void setChildMinWidth(float f) {
        this.mChildMinWidth = f;
        requestLayout();
    }

    public void setChildWidth(float f) {
        this.mChildWidth = f;
        requestLayout();
    }

    public void setGridMarginType(int i) {
        this.mGridMarginType = i;
        requestLayout();
    }

    public void setHorizontalGap(float f) {
        this.mHorizontalGap = f;
        requestLayout();
    }

    public void setIsIgnoreChildMargin(boolean z) {
        this.mIsIgnoreChildMargin = z;
    }

    public void setMinHorizontalGap(float f) {
        this.mMinHorizontalGap = f;
        requestLayout();
    }

    public void setType(int i) {
        this.mType = i;
        requestLayout();
    }

    public void setVerticalGap(float f) {
        this.mVerticalGap = f;
        requestLayout();
    }

    public COUIGridRecyclerView(Context context) {
        super(context);
        this.mIsIgnoreChildMargin = true;
    }

    public COUIGridRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsIgnoreChildMargin = true;
        initAttr(attributeSet, i);
        initGrid();
    }
}
