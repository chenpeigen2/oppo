package androidx.slice;

import android.app.PendingIntent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.util.Pair;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.ListContent;
import androidx.slice.widget.RowContent;
import com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceMetadata {
    public long mExpiry;
    public RowContent mHeaderContent;
    public Bundle mHostExtras;
    public long mLastUpdated;
    public ListContent mListContent;
    public SliceActionImpl mPrimaryAction;
    public Slice mSlice;
    public List mSliceActions;
    public int mTemplateType;

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.slice.SliceMetadata from(android.content.Context r5, androidx.slice.Slice r6) {
        /*
            androidx.slice.SliceMetadata r0 = new androidx.slice.SliceMetadata
            r0.<init>()
            r0.mSlice = r6
            java.lang.String r1 = "long"
            java.lang.String r2 = "ttl"
            androidx.slice.SliceItem r2 = androidx.slice.core.SliceQuery.find(r6, r1, r2)
            if (r2 == 0) goto L18
            long r2 = r2.getLong()
            r0.mExpiry = r2
        L18:
            java.lang.String r2 = "last_updated"
            androidx.slice.SliceItem r1 = androidx.slice.core.SliceQuery.find(r6, r1, r2)
            if (r1 == 0) goto L26
            long r1 = r1.getLong()
            r0.mLastUpdated = r1
        L26:
            java.lang.String r1 = "bundle"
            java.lang.String r2 = "host_extras"
            androidx.slice.SliceItem r1 = androidx.slice.core.SliceQuery.findSubtype(r6, r1, r2)
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r1.mObj
            boolean r2 = r1 instanceof android.os.Bundle
            if (r2 == 0) goto L3b
            android.os.Bundle r1 = (android.os.Bundle) r1
            r0.mHostExtras = r1
            goto L3f
        L3b:
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            r0.mHostExtras = r1
        L3f:
            androidx.slice.widget.ListContent r1 = new androidx.slice.widget.ListContent
            r1.<init>(r6)
            r0.mListContent = r1
            androidx.slice.widget.RowContent r6 = r1.getHeader()
            r0.mHeaderContent = r6
            int r2 = r1.getHeaderTemplateType()
            r0.mTemplateType = r2
            androidx.slice.core.SliceActionImpl r5 = r1.getShortcut(r5)
            r0.mPrimaryAction = r5
            java.util.List r5 = r1.getSliceActions()
            r0.mSliceActions = r5
            if (r5 != 0) goto Lae
            if (r6 == 0) goto Lae
            androidx.slice.SliceItem r5 = r6.getSliceItem()
            java.lang.String r1 = "list_item"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            boolean r5 = androidx.slice.core.SliceQuery.hasHints(r5, r1)
            if (r5 == 0) goto Lae
            java.util.List r5 = r6.getEndItems()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r1 = 0
        L7c:
            int r2 = r5.size()
            if (r1 >= r2) goto La2
            java.lang.Object r2 = r5.get(r1)
            androidx.slice.SliceItem r2 = (androidx.slice.SliceItem) r2
            java.lang.String r3 = "action"
            r4 = 0
            androidx.slice.SliceItem r2 = androidx.slice.core.SliceQuery.find(r2, r3, r4, r4)
            if (r2 == 0) goto L9f
            androidx.slice.core.SliceActionImpl r2 = new androidx.slice.core.SliceActionImpl
            java.lang.Object r3 = r5.get(r1)
            androidx.slice.SliceItem r3 = (androidx.slice.SliceItem) r3
            r2.<init>(r3)
            r6.add(r2)
        L9f:
            int r1 = r1 + 1
            goto L7c
        La2:
            int r5 = r6.size()
            if (r5 <= 0) goto Lae
            r0.mSliceActions = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        Lae:
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.SliceMetadata.from(android.content.Context, androidx.slice.Slice):androidx.slice.SliceMetadata");
    }

    public long getExpiry() {
        return this.mExpiry;
    }

    public int getHeaderType() {
        return this.mTemplateType;
    }

    public Bundle getHostExtras() {
        return this.mHostExtras;
    }

    public PendingIntent getInputRangeAction() {
        SliceItem range;
        if (this.mTemplateType != 4 || (range = this.mHeaderContent.getRange()) == null) {
            return null;
        }
        return range.getAction();
    }

    public long getLastUpdatedTime() {
        return this.mLastUpdated;
    }

    public ListContent getListContent() {
        return this.mListContent;
    }

    public int getLoadingState() {
        boolean z = SliceQuery.find(this.mSlice, (String) null, "partial") != null;
        if (this.mListContent.isValid()) {
            return z ? 1 : 2;
        }
        return 0;
    }

    public SliceAction getPrimaryAction() {
        return this.mPrimaryAction;
    }

    public Pair getRange() {
        int i = this.mTemplateType;
        if (i != 4 && i != 5) {
            return null;
        }
        SliceItem range = this.mHeaderContent.getRange();
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(range, "int", ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MAX);
        SliceItem sliceItemFindSubtype2 = SliceQuery.findSubtype(range, "int", ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MIN);
        return new Pair(Integer.valueOf(sliceItemFindSubtype2 != null ? sliceItemFindSubtype2.getInt() : 0), Integer.valueOf(sliceItemFindSubtype != null ? sliceItemFindSubtype.getInt() : 100));
    }

    public int getRangeValue() {
        SliceItem sliceItemFindSubtype;
        int i = this.mTemplateType;
        if ((i == 4 || i == 5) && (sliceItemFindSubtype = SliceQuery.findSubtype(this.mHeaderContent.getRange(), "int", "value")) != null) {
            return sliceItemFindSubtype.getInt();
        }
        return -1;
    }

    public List<SliceAction> getSliceActions() {
        return this.mSliceActions;
    }

    public List<String> getSliceKeywords() {
        SliceItem sliceItemFind = SliceQuery.find(this.mSlice, "slice", "keywords");
        ArrayList arrayList = null;
        if (sliceItemFind != null) {
            List listFindAll = SliceQuery.findAll(sliceItemFind, "text", null, null);
            arrayList = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList2 = (ArrayList) listFindAll;
                if (i >= arrayList2.size()) {
                    break;
                }
                String str = (String) ((SliceItem) arrayList2.get(i)).getText();
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
                i++;
            }
        }
        return arrayList;
    }

    public CharSequence getSubtitle() {
        RowContent rowContent = this.mHeaderContent;
        if (rowContent == null || rowContent.getSubtitleItem() == null) {
            return null;
        }
        return rowContent.getSubtitleItem().getText();
    }

    public CharSequence getSummary() {
        RowContent rowContent = this.mHeaderContent;
        if (rowContent == null || rowContent.getSummaryItem() == null) {
            return null;
        }
        return rowContent.getSummaryItem().getText();
    }

    public long getTimeToExpiry() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mExpiry;
        if (j == 0 || j == -1 || jCurrentTimeMillis > j) {
            return 0L;
        }
        return j - jCurrentTimeMillis;
    }

    public CharSequence getTitle() {
        SliceActionImpl sliceActionImpl;
        RowContent rowContent = this.mHeaderContent;
        CharSequence text = (rowContent == null || rowContent.getTitleItem() == null) ? null : rowContent.getTitleItem().getText();
        return (!TextUtils.isEmpty(text) || (sliceActionImpl = this.mPrimaryAction) == null) ? text : sliceActionImpl.getTitle();
    }

    public List<SliceAction> getToggles() {
        ArrayList arrayList = new ArrayList();
        SliceActionImpl sliceActionImpl = this.mPrimaryAction;
        if (sliceActionImpl != null && sliceActionImpl.isToggle()) {
            arrayList.add(sliceActionImpl);
            return arrayList;
        }
        List list = this.mSliceActions;
        if (list == null || list.size() <= 0) {
            RowContent rowContent = this.mHeaderContent;
            if (rowContent != null) {
                arrayList.addAll(rowContent.getToggleItems());
            }
        } else {
            for (int i = 0; i < this.mSliceActions.size(); i++) {
                SliceAction sliceAction = (SliceAction) this.mSliceActions.get(i);
                if (sliceAction.isToggle()) {
                    arrayList.add(sliceAction);
                }
            }
        }
        return arrayList;
    }

    public final boolean isExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mExpiry;
        return (j == 0 || j == -1 || jCurrentTimeMillis <= j) ? false : true;
    }
}
