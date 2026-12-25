package androidx.slice.widget;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceActionImpl;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GridContent extends SliceContent {
    public boolean mAllImages;
    public IconCompat mFirstImage;
    public Point mFirstImageSize;
    public ArrayList mGridContent;
    public boolean mIsLastIndex;
    public int mLargestImageMode;
    public int mMaxCellLineCount;
    public SliceItem mPrimaryAction;
    public SliceItem mSeeMoreItem;
    public SliceItem mTitleItem;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CellContent {
        public final ArrayList mCellItems;
        public SliceItem mContentDescr;
        public final SliceItem mContentIntent;
        public IconCompat mImage;
        public int mImageCount;
        public int mImageMode;
        public SliceItem mOverlayItem;
        public SliceItem mPicker;
        public int mTextCount;
        public SliceItem mTitleItem;
        public final SliceItem mToggleItem;

        public CellContent(SliceItem sliceItem) {
            List<SliceItem> items;
            ArrayList arrayList = new ArrayList();
            this.mCellItems = arrayList;
            this.mImageMode = -1;
            String format = sliceItem.getFormat();
            if (ArrayUtils.contains(sliceItem.mHints, "shortcut") || !("slice".equals(format) || "action".equals(format))) {
                String format2 = sliceItem.getFormat();
                if (!"content_description".equals(sliceItem.getSubType()) && !sliceItem.hasAnyHints("keywords", "ttl", "last_updated") && ("text".equals(format2) || "long".equals(format2) || "image".equals(format2))) {
                    arrayList.add(sliceItem);
                }
            } else {
                List<SliceItem> items2 = sliceItem.getSlice().getItems();
                Iterator<SliceItem> it = items2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        items = null;
                        break;
                    }
                    SliceItem next = it.next();
                    if ("action".equals(next.getFormat()) || "slice".equals(next.getFormat())) {
                        if (!"date_picker".equals(next.getSubType()) && !"time_picker".equals(next.getSubType())) {
                            items = next.getSlice().getItems();
                            if (new SliceActionImpl(next).isToggle()) {
                                this.mToggleItem = next;
                            } else {
                                this.mContentIntent = items2.get(0);
                            }
                        }
                    }
                }
                if ("action".equals(format)) {
                    this.mContentIntent = sliceItem;
                }
                this.mTextCount = 0;
                this.mImageCount = 0;
                fillCellItems(items2);
                if (this.mTextCount == 0 && this.mImageCount == 0 && items != null) {
                    fillCellItems(items);
                }
            }
            if (this.mPicker != null || this.mCellItems.size() <= 0) {
                return;
            }
            this.mCellItems.size();
        }

        public final void fillCellItems(List list) {
            for (int i = 0; i < list.size(); i++) {
                SliceItem sliceItem = (SliceItem) list.get(i);
                String format = sliceItem.getFormat();
                if (this.mPicker == null && ("date_picker".equals(sliceItem.getSubType()) || "time_picker".equals(sliceItem.getSubType()))) {
                    this.mPicker = sliceItem;
                } else if ("content_description".equals(sliceItem.getSubType())) {
                    this.mContentDescr = sliceItem;
                } else if (this.mTextCount < 2 && ("text".equals(format) || "long".equals(format))) {
                    SliceItem sliceItem2 = this.mTitleItem;
                    if (sliceItem2 == null || (!ArrayUtils.contains(sliceItem2.mHints, ItemInfo.KEY_TITLE) && ArrayUtils.contains(sliceItem.mHints, ItemInfo.KEY_TITLE))) {
                        this.mTitleItem = sliceItem;
                    }
                    if (!ArrayUtils.contains(sliceItem.mHints, "overlay")) {
                        this.mTextCount++;
                        this.mCellItems.add(sliceItem);
                    } else if (this.mOverlayItem == null) {
                        this.mOverlayItem = sliceItem;
                    }
                } else if (this.mImageCount < 1 && "image".equals(sliceItem.getFormat())) {
                    this.mImageMode = SliceActionImpl.parseImageMode(sliceItem);
                    this.mImageCount++;
                    this.mImage = sliceItem.getIcon();
                    this.mCellItems.add(sliceItem);
                }
            }
        }

        public ArrayList<SliceItem> getCellItems() {
            return this.mCellItems;
        }

        public CharSequence getContentDescription() {
            SliceItem sliceItem = this.mContentDescr;
            if (sliceItem != null) {
                return sliceItem.getText();
            }
            return null;
        }

        public SliceItem getContentIntent() {
            return this.mContentIntent;
        }

        public IconCompat getImageIcon() {
            return this.mImage;
        }

        public int getImageMode() {
            return this.mImageMode;
        }

        public SliceItem getOverlayItem() {
            return this.mOverlayItem;
        }

        public SliceItem getPicker() {
            return this.mPicker;
        }

        public int getTextCount() {
            return this.mTextCount;
        }

        public SliceItem getTitleItem() {
            return this.mTitleItem;
        }

        public SliceItem getToggleItem() {
            return this.mToggleItem;
        }
    }

    public SliceItem getContentIntent() {
        return this.mPrimaryAction;
    }

    public final Point getFirstImageSize(Context context) {
        IconCompat iconCompat = this.mFirstImage;
        if (iconCompat == null) {
            return new Point(-1, -1);
        }
        if (this.mFirstImageSize == null) {
            Drawable drawableLoadDrawable = iconCompat.loadDrawable(context);
            this.mFirstImageSize = new Point(drawableLoadDrawable.getIntrinsicWidth(), drawableLoadDrawable.getIntrinsicHeight());
        }
        return this.mFirstImageSize;
    }

    public ArrayList<CellContent> getGridContent() {
        return this.mGridContent;
    }

    @Override // androidx.slice.widget.SliceContent
    public final int getHeight(SliceStyle sliceStyle, SliceViewPolicy sliceViewPolicy) {
        int i = sliceStyle.mGridMinHeight;
        int i2 = 0;
        boolean z = sliceViewPolicy.getMode() == 1;
        if (!isValid()) {
            return 0;
        }
        int largestImageMode = getLargestImageMode();
        if (!this.mAllImages) {
            boolean z2 = getMaxCellLineCount() > 1;
            boolean z3 = this.mFirstImage != null;
            boolean z4 = largestImageMode == 0 || largestImageMode == 5;
            if (largestImageMode == 4) {
                i = ((z2 ? 2 : 1) * sliceStyle.mGridRawImageTextHeight) + getFirstImageSize(sliceStyle.mContext).y;
            } else if (!z2 || z) {
                if (!z4) {
                    i = sliceStyle.mGridImageTextHeight;
                }
            } else if (z3) {
                i = sliceStyle.mGridMaxHeight;
            }
        } else if (getGridContent().size() == 1) {
            i = z ? sliceStyle.mGridBigPicMinHeight : sliceStyle.mGridBigPicMaxHeight;
        } else if (largestImageMode != 0) {
            i = largestImageMode == 4 ? getFirstImageSize(sliceStyle.mContext).y : sliceStyle.mGridAllImagesHeight;
        }
        int i3 = (this.mAllImages && getRowIndex() == 0) ? sliceStyle.mGridTopPadding : 0;
        if (this.mAllImages && getIsLastIndex()) {
            i2 = sliceStyle.mGridBottomPadding;
        }
        return i + i3 + i2;
    }

    public boolean getIsLastIndex() {
        return this.mIsLastIndex;
    }

    public int getLargestImageMode() {
        return this.mLargestImageMode;
    }

    public int getMaxCellLineCount() {
        return this.mMaxCellLineCount;
    }

    public SliceItem getSeeMoreItem() {
        return this.mSeeMoreItem;
    }

    public CharSequence getTitle() {
        SliceItem sliceItem = this.mTitleItem;
        if (sliceItem != null) {
            return sliceItem.getSanitizedText();
        }
        SliceItem sliceItem2 = this.mPrimaryAction;
        if (sliceItem2 != null) {
            return new SliceActionImpl(sliceItem2).getTitle();
        }
        return null;
    }

    public final boolean isValid() {
        return this.mSliceItem != null && this.mGridContent.size() > 0;
    }

    public final void processContent(CellContent cellContent) {
        if (cellContent.mPicker != null || (cellContent.mCellItems.size() > 0 && cellContent.mCellItems.size() <= 3)) {
            if (this.mTitleItem == null && cellContent.getTitleItem() != null) {
                this.mTitleItem = cellContent.getTitleItem();
            }
            this.mGridContent.add(cellContent);
            if (cellContent.mCellItems.size() != 1 || !"image".equals(((SliceItem) cellContent.mCellItems.get(0)).getFormat())) {
                this.mAllImages = false;
            }
            this.mMaxCellLineCount = Math.max(this.mMaxCellLineCount, cellContent.getTextCount());
            if (this.mFirstImage == null && cellContent.mImage != null) {
                this.mFirstImage = cellContent.getImageIcon();
            }
            int i = this.mLargestImageMode;
            this.mLargestImageMode = i == 5 ? cellContent.getImageMode() : Math.max(i, cellContent.getImageMode());
        }
    }

    public void setIsLastIndex(boolean z) {
        this.mIsLastIndex = z;
    }
}
