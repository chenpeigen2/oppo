package androidx.slice.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.slice.view.R$styleable;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SliceStyle {
    public final Context mContext;
    public final int mDefaultRowStyleRes;
    public final boolean mExpandToAvailableHeight;
    public final int mGridAllImagesHeight;
    public final int mGridBigPicMaxHeight;
    public final int mGridBigPicMinHeight;
    public final int mGridBottomPadding;
    public final int mGridImageTextHeight;
    public final int mGridMaxHeight;
    public final int mGridMinHeight;
    public final int mGridRawImageTextHeight;
    public final int mGridSubtitleSize;
    public final int mGridTitleSize;
    public final int mGridTopPadding;
    public final int mHeaderSubtitleSize;
    public final int mHeaderTitleSize;
    public final boolean mHideHeaderRow;
    public final float mImageCornerRadius;
    public final int mListLargeHeight;
    public final int mListMinScrollHeight;
    public final SparseArray mResourceToRowStyle = new SparseArray();
    public final int mRowInlineRangeHeight;
    public final int mRowMaxHeight;
    public final int mRowMinHeight;
    public final int mRowRangeHeight;
    public final int mRowSelectionHeight;
    public final int mRowSingleTextWithRangeHeight;
    public final int mRowSingleTextWithSelectionHeight;
    public final int mRowTextWithRangeHeight;
    public final int mRowTextWithSelectionHeight;
    public final int mSubtitleColor;
    public final int mSubtitleSize;
    public int mTintColor;
    public final int mTitleColor;
    public final int mTitleSize;
    public final int mVerticalGridTextPadding;
    public final int mVerticalHeaderTextPadding;
    public final int mVerticalTextPadding;

    public SliceStyle(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mTintColor = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.SliceView, i, i2);
        try {
            int color = typedArrayObtainStyledAttributes.getColor(20, -1);
            if (color == -1) {
                color = this.mTintColor;
            }
            this.mTintColor = color;
            this.mTitleColor = typedArrayObtainStyledAttributes.getColor(21, 0);
            this.mSubtitleColor = typedArrayObtainStyledAttributes.getColor(17, 0);
            this.mHeaderTitleSize = (int) typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
            this.mHeaderSubtitleSize = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.mVerticalHeaderTextPadding = (int) typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            this.mTitleSize = (int) typedArrayObtainStyledAttributes.getDimension(22, 0.0f);
            this.mSubtitleSize = (int) typedArrayObtainStyledAttributes.getDimension(18, 0.0f);
            this.mVerticalTextPadding = (int) typedArrayObtainStyledAttributes.getDimension(19, 0.0f);
            this.mGridTitleSize = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
            this.mGridSubtitleSize = (int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            this.mVerticalGridTextPadding = (int) typedArrayObtainStyledAttributes.getDimension(3, context.getResources().getDimensionPixelSize(R.dimen.abc_slice_grid_text_inner_padding));
            this.mGridTopPadding = (int) typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            this.mGridBottomPadding = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.mDefaultRowStyleRes = typedArrayObtainStyledAttributes.getResourceId(16, 0);
            this.mRowMinHeight = (int) typedArrayObtainStyledAttributes.getDimension(13, context.getResources().getDimensionPixelSize(R.dimen.abc_slice_row_min_height));
            this.mRowMaxHeight = (int) typedArrayObtainStyledAttributes.getDimension(12, context.getResources().getDimensionPixelSize(R.dimen.abc_slice_row_max_height));
            this.mRowRangeHeight = (int) typedArrayObtainStyledAttributes.getDimension(14, context.getResources().getDimensionPixelSize(R.dimen.abc_slice_row_range_height));
            this.mRowSingleTextWithRangeHeight = (int) typedArrayObtainStyledAttributes.getDimension(15, context.getResources().getDimensionPixelSize(R.dimen.abc_slice_row_range_single_text_height));
            this.mRowInlineRangeHeight = (int) typedArrayObtainStyledAttributes.getDimension(11, context.getResources().getDimensionPixelSize(R.dimen.abc_slice_row_range_inline_height));
            this.mExpandToAvailableHeight = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.mHideHeaderRow = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.mContext = context;
            this.mImageCornerRadius = typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = context.getResources();
            this.mRowTextWithRangeHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_row_range_multi_text_height);
            this.mRowSelectionHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_row_selection_height);
            this.mRowTextWithSelectionHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_row_selection_multi_text_height);
            this.mRowSingleTextWithSelectionHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_row_selection_single_text_height);
            this.mGridBigPicMinHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_big_pic_min_height);
            this.mGridBigPicMaxHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_big_pic_max_height);
            this.mGridAllImagesHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_image_only_height);
            this.mGridImageTextHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_image_text_height);
            this.mGridRawImageTextHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_raw_image_text_offset);
            this.mGridMinHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_min_height);
            this.mGridMaxHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_max_height);
            this.mListMinScrollHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_row_min_height);
            this.mListLargeHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_large_height);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public boolean getApplyCornerRadiusToLargeImages() {
        return this.mImageCornerRadius > 0.0f;
    }

    public boolean getExpandToAvailableHeight() {
        return this.mExpandToAvailableHeight;
    }

    public int getGridBottomPadding() {
        return this.mGridBottomPadding;
    }

    public int getGridSubtitleSize() {
        return this.mGridSubtitleSize;
    }

    public int getGridTitleSize() {
        return this.mGridTitleSize;
    }

    public int getGridTopPadding() {
        return this.mGridTopPadding;
    }

    public int getHeaderSubtitleSize() {
        return this.mHeaderSubtitleSize;
    }

    public int getHeaderTitleSize() {
        return this.mHeaderTitleSize;
    }

    public boolean getHideHeaderRow() {
        return this.mHideHeaderRow;
    }

    public float getImageCornerRadius() {
        return this.mImageCornerRadius;
    }

    public final DisplayedListItems getListItemsForNonScrollingList(ListContent listContent, int i, SliceViewPolicy sliceViewPolicy) {
        int i2;
        ArrayList arrayList = new ArrayList();
        if (listContent.getRowItems() == null || listContent.getRowItems().size() == 0) {
            return new DisplayedListItems(arrayList, 0);
        }
        boolean zShouldSkipFirstListItem = shouldSkipFirstListItem(listContent.getRowItems());
        int size = listContent.getRowItems().size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = 0;
                break;
            }
            SliceContent sliceContent = listContent.getRowItems().get(i3);
            if (i3 != 0 || !zShouldSkipFirstListItem) {
                int height = sliceContent.getHeight(this, sliceViewPolicy);
                if (i > 0 && i4 + height > i) {
                    i2 = size - i3;
                    break;
                }
                i4 += height;
                arrayList.add(sliceContent);
            }
            i3++;
        }
        int i5 = zShouldSkipFirstListItem ? 1 : 2;
        if (listContent.getSeeMoreItem() != null && arrayList.size() >= i5 && i2 > 0) {
            int height2 = listContent.getSeeMoreItem().getHeight(this, sliceViewPolicy) + i4;
            while (height2 > i && arrayList.size() >= i5) {
                int size2 = arrayList.size() - 1;
                height2 -= ((SliceContent) arrayList.get(size2)).getHeight(this, sliceViewPolicy);
                arrayList.remove(size2);
                i2++;
            }
            if (arrayList.size() >= i5) {
                arrayList.add(listContent.getSeeMoreItem());
            }
        }
        if (arrayList.size() == 0) {
            arrayList.add(listContent.getRowItems().get(0));
        }
        return new DisplayedListItems(arrayList, i2);
    }

    public final int getListItemsHeight(List list, SliceViewPolicy sliceViewPolicy) {
        if (list == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < list.size(); i++) {
            SliceContent sliceContent = (SliceContent) list.get(i);
            if (i != 0 || !shouldSkipFirstListItem(list)) {
                height = sliceContent.getHeight(this, sliceViewPolicy) + height;
            }
        }
        return height;
    }

    public int getRowInlineRangeHeight() {
        return this.mRowInlineRangeHeight;
    }

    public int getRowMaxHeight() {
        return this.mRowMaxHeight;
    }

    public int getRowMinHeight() {
        return this.mRowMinHeight;
    }

    public int getRowRangeHeight() {
        return this.mRowRangeHeight;
    }

    public int getRowSelectionHeight() {
        return this.mRowSelectionHeight;
    }

    public final RowStyle getRowStyle() throws Resources.NotFoundException {
        int i = this.mDefaultRowStyleRes;
        if (i == 0) {
            Context context = this.mContext;
            RowStyle rowStyle = new RowStyle();
            rowStyle.mTitleItemStartPadding = -1;
            rowStyle.mTitleItemEndPadding = -1;
            rowStyle.mContentStartPadding = -1;
            rowStyle.mContentEndPadding = -1;
            rowStyle.mTitleStartPadding = -1;
            rowStyle.mTitleEndPadding = -1;
            rowStyle.mSubContentStartPadding = -1;
            rowStyle.mSubContentEndPadding = -1;
            rowStyle.mEndItemStartPadding = -1;
            rowStyle.mEndItemEndPadding = -1;
            rowStyle.mBottomDividerStartPadding = -1;
            rowStyle.mBottomDividerEndPadding = -1;
            rowStyle.mActionDividerHeight = -1;
            rowStyle.mSeekBarInlineWidth = -1;
            rowStyle.mProgressBarInlineWidth = -1;
            rowStyle.mProgressBarStartPadding = -1;
            rowStyle.mProgressBarEndPadding = -1;
            rowStyle.mTextActionPadding = -1;
            rowStyle.mIconSize = -1;
            rowStyle.mDisableRecyclerViewItemAnimator = false;
            rowStyle.mSliceStyle = this;
            rowStyle.mImageSize = context.getResources().getDimensionPixelSize(R.dimen.abc_slice_small_image_size);
            VarHandle.storeStoreFence();
            return rowStyle;
        }
        RowStyle rowStyle2 = (RowStyle) this.mResourceToRowStyle.get(i);
        if (rowStyle2 != null) {
            return rowStyle2;
        }
        Context context2 = this.mContext;
        RowStyle rowStyle3 = new RowStyle();
        rowStyle3.mTitleItemStartPadding = -1;
        rowStyle3.mTitleItemEndPadding = -1;
        rowStyle3.mContentStartPadding = -1;
        rowStyle3.mContentEndPadding = -1;
        rowStyle3.mTitleStartPadding = -1;
        rowStyle3.mTitleEndPadding = -1;
        rowStyle3.mSubContentStartPadding = -1;
        rowStyle3.mSubContentEndPadding = -1;
        rowStyle3.mEndItemStartPadding = -1;
        rowStyle3.mEndItemEndPadding = -1;
        rowStyle3.mBottomDividerStartPadding = -1;
        rowStyle3.mBottomDividerEndPadding = -1;
        rowStyle3.mActionDividerHeight = -1;
        rowStyle3.mSeekBarInlineWidth = -1;
        rowStyle3.mProgressBarInlineWidth = -1;
        rowStyle3.mProgressBarStartPadding = -1;
        rowStyle3.mProgressBarEndPadding = -1;
        rowStyle3.mTextActionPadding = -1;
        rowStyle3.mIconSize = -1;
        rowStyle3.mDisableRecyclerViewItemAnimator = false;
        rowStyle3.mSliceStyle = this;
        TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(i, R$styleable.RowStyle);
        try {
            rowStyle3.mTitleItemStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(22, -1.0f);
            rowStyle3.mTitleItemEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(21, -1.0f);
            rowStyle3.mContentStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(4, -1.0f);
            rowStyle3.mContentEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(3, -1.0f);
            rowStyle3.mTitleStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(23, -1.0f);
            rowStyle3.mTitleEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(20, -1.0f);
            rowStyle3.mSubContentStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(15, -1.0f);
            rowStyle3.mSubContentEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(14, -1.0f);
            rowStyle3.mEndItemStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
            rowStyle3.mEndItemEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(6, -1.0f);
            rowStyle3.mBottomDividerStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
            rowStyle3.mBottomDividerEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
            rowStyle3.mActionDividerHeight = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
            rowStyle3.mSeekBarInlineWidth = (int) typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
            rowStyle3.mProgressBarInlineWidth = (int) typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
            rowStyle3.mProgressBarStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
            rowStyle3.mProgressBarEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
            rowStyle3.mTextActionPadding = (int) typedArrayObtainStyledAttributes.getDimension(17, 10.0f);
            rowStyle3.mIconSize = (int) typedArrayObtainStyledAttributes.getDimension(8, -1.0f);
            rowStyle3.mDisableRecyclerViewItemAnimator = typedArrayObtainStyledAttributes.getBoolean(5, false);
            rowStyle3.mImageSize = (int) typedArrayObtainStyledAttributes.getDimension(9, context2.getResources().getDimensionPixelSize(R.dimen.abc_slice_small_image_size));
            rowStyle3.mTintColor = typedArrayObtainStyledAttributes.hasValue(18) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(18, 0)) : null;
            rowStyle3.mTitleColor = typedArrayObtainStyledAttributes.hasValue(19) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(19, 0)) : null;
            rowStyle3.mSubtitleColor = typedArrayObtainStyledAttributes.hasValue(16) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(16, 0)) : null;
            typedArrayObtainStyledAttributes.recycle();
            VarHandle.storeStoreFence();
            this.mResourceToRowStyle.put(i, rowStyle3);
            return rowStyle3;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public int getSubtitleColor() {
        return this.mSubtitleColor;
    }

    public int getSubtitleSize() {
        return this.mSubtitleSize;
    }

    public int getTintColor() {
        return this.mTintColor;
    }

    public int getTitleColor() {
        return this.mTitleColor;
    }

    public int getTitleSize() {
        return this.mTitleSize;
    }

    public int getVerticalGridTextPadding() {
        return this.mVerticalGridTextPadding;
    }

    public int getVerticalHeaderTextPadding() {
        return this.mVerticalHeaderTextPadding;
    }

    public int getVerticalTextPadding() {
        return this.mVerticalTextPadding;
    }

    public void setRowStyleFactory(RowStyleFactory rowStyleFactory) {
    }

    public void setTintColor(int i) {
        this.mTintColor = i;
    }

    public final boolean shouldSkipFirstListItem(List list) {
        return getHideHeaderRow() && list.size() > 1 && (list.get(0) instanceof RowContent) && ((RowContent) list.get(0)).getIsHeader();
    }
}
