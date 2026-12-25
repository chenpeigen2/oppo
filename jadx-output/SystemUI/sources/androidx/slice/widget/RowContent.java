package androidx.slice.widget;

import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceAction;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RowContent extends SliceContent {
    public final ArrayList mEndItems;
    public boolean mIsHeader;
    public final int mLineCount;
    public final SliceItem mPrimaryAction;
    public final SliceItem mRange;
    public final SliceItem mSelection;
    public boolean mShowActionDivider;
    public boolean mShowBottomDivider;
    public boolean mShowTitleItems;
    public final SliceItem mStartItem;
    public final SliceItem mSubtitleItem;
    public final SliceItem mSummaryItem;
    public final SliceItem mTitleItem;
    public final ArrayList mToggleItems;

    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RowContent(androidx.slice.SliceItem r12, int r13) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowContent.<init>(androidx.slice.SliceItem, int):void");
    }

    public static ArrayList filterInvalidItems(SliceItem sliceItem) {
        ArrayList arrayList = new ArrayList();
        for (SliceItem sliceItem2 : sliceItem.getSlice().getItems()) {
            if (isValidRowContent(sliceItem, sliceItem2)) {
                arrayList.add(sliceItem2);
            }
        }
        return arrayList;
    }

    public static boolean isValidRow(SliceItem sliceItem) {
        if (sliceItem == null) {
            return false;
        }
        if ("slice".equals(sliceItem.getFormat()) || "action".equals(sliceItem.getFormat())) {
            List<SliceItem> items = sliceItem.getSlice().getItems();
            if (ArrayUtils.contains(sliceItem.mHints, "see_more") && items.isEmpty()) {
                return true;
            }
            for (int i = 0; i < items.size(); i++) {
                if (isValidRowContent(sliceItem, items.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isValidRowContent(SliceItem sliceItem, SliceItem sliceItem2) {
        if (sliceItem2.hasAnyHints("keywords", "ttl", "last_updated", "horizontal") || "content_description".equals(sliceItem2.getSubType()) || "selection_option_key".equals(sliceItem2.getSubType()) || "selection_option_value".equals(sliceItem2.getSubType())) {
            return false;
        }
        String format = sliceItem2.getFormat();
        if ("image".equals(format) || "text".equals(format) || "long".equals(format) || "action".equals(format) || "input".equals(format) || "slice".equals(format)) {
            return true;
        }
        return "int".equals(format) && "range".equals(sliceItem.getSubType());
    }

    public List<SliceItem> getEndItems() {
        return this.mEndItems;
    }

    @Override // androidx.slice.widget.SliceContent
    public final int getHeight(SliceStyle sliceStyle, SliceViewPolicy sliceViewPolicy) {
        int i;
        int i2;
        sliceStyle.getClass();
        int maxSmallHeight = sliceViewPolicy.getMaxSmallHeight() > 0 ? sliceViewPolicy.getMaxSmallHeight() : sliceStyle.mRowMaxHeight;
        if (getRange() != null || getSelection() != null || sliceViewPolicy.getMode() == 2) {
            if (getRange() != null) {
                if (getStartItem() != null) {
                    return sliceStyle.mRowInlineRangeHeight;
                }
                i = getLineCount() == 0 ? 0 : getLineCount() > 1 ? sliceStyle.mRowTextWithRangeHeight : sliceStyle.mRowSingleTextWithRangeHeight;
                i2 = sliceStyle.mRowRangeHeight;
            } else if (getSelection() != null) {
                i = getLineCount() > 1 ? sliceStyle.mRowTextWithSelectionHeight : sliceStyle.mRowSingleTextWithSelectionHeight;
                i2 = sliceStyle.mRowSelectionHeight;
            } else if (getLineCount() <= 1 && !getIsHeader()) {
                return sliceStyle.mRowMinHeight;
            }
            return i + i2;
        }
        return maxSmallHeight;
    }

    public SliceItem getInputRangeThumb() {
        SliceItem sliceItem = this.mRange;
        if (sliceItem == null) {
            return null;
        }
        List<SliceItem> items = sliceItem.getSlice().getItems();
        for (int i = 0; i < items.size(); i++) {
            if ("image".equals(items.get(i).getFormat())) {
                return items.get(i);
            }
        }
        return null;
    }

    public boolean getIsHeader() {
        return this.mIsHeader;
    }

    public int getLineCount() {
        return this.mLineCount;
    }

    public SliceItem getPrimaryAction() {
        return this.mPrimaryAction;
    }

    public SliceItem getRange() {
        return this.mRange;
    }

    public SliceItem getSelection() {
        return this.mSelection;
    }

    public SliceItem getStartItem() {
        if (!this.mIsHeader || this.mShowTitleItems) {
            return this.mStartItem;
        }
        return null;
    }

    public SliceItem getSubtitleItem() {
        return this.mSubtitleItem;
    }

    public SliceItem getSummaryItem() {
        SliceItem sliceItem = this.mSummaryItem;
        return sliceItem == null ? this.mSubtitleItem : sliceItem;
    }

    public SliceItem getTitleItem() {
        return this.mTitleItem;
    }

    public List<SliceAction> getToggleItems() {
        return this.mToggleItems;
    }

    public final boolean isDefaultSeeMore() {
        return "action".equals(this.mSliceItem.getFormat()) && ArrayUtils.contains(this.mSliceItem.getSlice().mHints, "see_more") && this.mSliceItem.getSlice().getItems().isEmpty();
    }

    public final boolean isValid() {
        if (this.mSliceItem != null) {
            return (this.mStartItem == null && this.mPrimaryAction == null && this.mTitleItem == null && this.mSubtitleItem == null && this.mEndItems.size() <= 0 && this.mRange == null && this.mSelection == null && !isDefaultSeeMore()) ? false : true;
        }
        return false;
    }

    public void setIsHeader(boolean z) {
        this.mIsHeader = z;
    }
}
