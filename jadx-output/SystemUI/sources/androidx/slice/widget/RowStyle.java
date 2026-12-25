package androidx.slice.widget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RowStyle {
    public int mActionDividerHeight;
    public int mBottomDividerEndPadding;
    public int mBottomDividerStartPadding;
    public int mContentEndPadding;
    public int mContentStartPadding;
    public boolean mDisableRecyclerViewItemAnimator;
    public int mEndItemEndPadding;
    public int mEndItemStartPadding;
    public int mIconSize;
    public int mImageSize;
    public int mProgressBarEndPadding;
    public int mProgressBarInlineWidth;
    public int mProgressBarStartPadding;
    public int mSeekBarInlineWidth;
    public SliceStyle mSliceStyle;
    public int mSubContentEndPadding;
    public int mSubContentStartPadding;
    public Integer mSubtitleColor;
    public int mTextActionPadding;
    public Integer mTintColor;
    public Integer mTitleColor;
    public int mTitleEndPadding;
    public int mTitleItemEndPadding;
    public int mTitleItemStartPadding;
    public int mTitleStartPadding;

    public int getActionDividerHeight() {
        return this.mActionDividerHeight;
    }

    public int getBottomDividerEndPadding() {
        return this.mBottomDividerEndPadding;
    }

    public int getBottomDividerStartPadding() {
        return this.mBottomDividerStartPadding;
    }

    public int getContentEndPadding() {
        return this.mContentEndPadding;
    }

    public int getContentStartPadding() {
        return this.mContentStartPadding;
    }

    public boolean getDisableRecyclerViewItemAnimator() {
        return this.mDisableRecyclerViewItemAnimator;
    }

    public int getEndItemEndPadding() {
        return this.mEndItemEndPadding;
    }

    public int getEndItemStartPadding() {
        return this.mEndItemStartPadding;
    }

    public int getIconSize() {
        return this.mIconSize;
    }

    public int getImageSize() {
        return this.mImageSize;
    }

    public int getProgressBarEndPadding() {
        return this.mProgressBarEndPadding;
    }

    public int getProgressBarInlineWidth() {
        return this.mProgressBarInlineWidth;
    }

    public int getProgressBarStartPadding() {
        return this.mProgressBarStartPadding;
    }

    public int getSeekBarInlineWidth() {
        return this.mSeekBarInlineWidth;
    }

    public int getSubContentEndPadding() {
        return this.mSubContentEndPadding;
    }

    public int getSubContentStartPadding() {
        return this.mSubContentStartPadding;
    }

    public int getSubtitleColor() {
        Integer num = this.mSubtitleColor;
        return num != null ? num.intValue() : this.mSliceStyle.getSubtitleColor();
    }

    public int getTextActionPadding() {
        return this.mTextActionPadding;
    }

    public int getTintColor() {
        Integer num = this.mTintColor;
        return num != null ? num.intValue() : this.mSliceStyle.getTintColor();
    }

    public int getTitleColor() {
        Integer num = this.mTitleColor;
        return num != null ? num.intValue() : this.mSliceStyle.getTitleColor();
    }

    public int getTitleEndPadding() {
        return this.mTitleEndPadding;
    }

    public int getTitleItemEndPadding() {
        return this.mTitleItemEndPadding;
    }

    public int getTitleItemStartPadding() {
        return this.mTitleItemStartPadding;
    }

    public int getTitleStartPadding() {
        return this.mTitleStartPadding;
    }
}
