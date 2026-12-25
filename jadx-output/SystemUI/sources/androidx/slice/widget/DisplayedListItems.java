package androidx.slice.widget;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DisplayedListItems {
    public final List mDisplayedItems;
    public final int mHiddenItemCount;

    public DisplayedListItems(List list, int i) {
        this.mDisplayedItems = list;
        this.mHiddenItemCount = i;
    }

    public List<SliceContent> getDisplayedItems() {
        return this.mDisplayedItems;
    }

    public int getHiddenItemCount() {
        return this.mHiddenItemCount;
    }
}
