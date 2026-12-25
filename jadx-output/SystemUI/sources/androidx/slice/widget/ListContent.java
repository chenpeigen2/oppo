package androidx.slice.widget;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.GridContent;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListContent extends SliceContent {
    public final RowContent mHeaderContent;
    public final SliceActionImpl mPrimaryAction;
    public final ArrayList mRowItems;
    public final RowContent mSeeMoreContent;
    public final List mSliceActions;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.graphics.Point, androidx.core.graphics.drawable.IconCompat, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.slice.core.SliceActionImpl] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public ListContent(Slice slice) {
        ArrayList arrayList;
        ?? r2;
        SliceActionImpl sliceActionImpl;
        List<SliceItem> list;
        List<SliceItem> items;
        ?? r3 = 0;
        if (slice != null) {
            init(new SliceItem(slice, "slice", (String) null, slice.getHints()));
            this.mRowIndex = -1;
        }
        this.mRowItems = new ArrayList();
        if (this.mSliceItem == null || slice == null) {
            return;
        }
        SliceItem sliceItemFind = SliceQuery.find(slice, "slice", "actions");
        List listFindAll = sliceItemFind != null ? SliceQuery.findAll(sliceItemFind, "slice", new String[]{"actions", "shortcut"}, null) : null;
        int i = 0;
        if (listFindAll != null) {
            arrayList = new ArrayList(listFindAll.size());
            for (int i2 = 0; i2 < listFindAll.size(); i2++) {
                arrayList.add(new SliceActionImpl((SliceItem) listFindAll.get(i2)));
            }
        } else {
            arrayList = null;
        }
        this.mSliceActions = arrayList;
        SliceItem sliceItemFind2 = SliceQuery.find(slice, "slice", (String[]) null, new String[]{"list_item", "shortcut", "actions", "keywords", "ttl", "last_updated", "horizontal", "selection_option"});
        sliceItemFind2 = (sliceItemFind2 == null || !"slice".equals(sliceItemFind2.getFormat()) || sliceItemFind2.hasAnyHints("actions", "keywords", "see_more") || SliceQuery.find(sliceItemFind2, "text", (String) null) == null) ? null : sliceItemFind2;
        if (sliceItemFind2 != null) {
            RowContent rowContent = new RowContent(sliceItemFind2, 0);
            this.mHeaderContent = rowContent;
            this.mRowItems.add(rowContent);
        }
        SliceItem sliceItemFindTopLevelItem = SliceQuery.findTopLevelItem(slice, null, null, new String[]{"see_more"});
        if (sliceItemFindTopLevelItem == null || !"slice".equals(sliceItemFindTopLevelItem.getFormat())) {
            sliceItemFindTopLevelItem = null;
        } else {
            List<SliceItem> items2 = sliceItemFindTopLevelItem.getSlice().getItems();
            if (items2.size() == 1 && "action".equals(items2.get(0).getFormat())) {
                sliceItemFindTopLevelItem = items2.get(0);
            }
        }
        if (sliceItemFindTopLevelItem != null) {
            this.mSeeMoreContent = new RowContent(sliceItemFindTopLevelItem, -1);
        }
        List<SliceItem> items3 = slice.getItems();
        int i3 = 0;
        while (i3 < items3.size()) {
            SliceItem sliceItem = items3.get(i3);
            String format = sliceItem.getFormat();
            if (sliceItem.hasAnyHints("actions", "see_more", "keywords", "ttl", "last_updated") || !("action".equals(format) || "slice".equals(format))) {
                list = items3;
            } else {
                if (this.mHeaderContent == null && !ArrayUtils.contains(sliceItem.mHints, "list_item")) {
                    RowContent rowContent2 = new RowContent(sliceItem, i);
                    this.mHeaderContent = rowContent2;
                    this.mRowItems.add(i, rowContent2);
                } else if (ArrayUtils.contains(sliceItem.mHints, "list_item")) {
                    boolean zContains = ArrayUtils.contains(sliceItem.mHints, "horizontal");
                    ArrayList arrayList2 = this.mRowItems;
                    if (zContains) {
                        GridContent gridContent = new GridContent(sliceItem, i3);
                        gridContent.mGridContent = new ArrayList();
                        gridContent.mLargestImageMode = 5;
                        gridContent.mFirstImage = r3;
                        gridContent.mFirstImageSize = r3;
                        SliceItem sliceItemFind3 = SliceQuery.find(sliceItem, (String) r3, "see_more");
                        gridContent.mSeeMoreItem = sliceItemFind3;
                        if (sliceItemFind3 != null && "slice".equals(sliceItemFind3.getFormat()) && (items = gridContent.mSeeMoreItem.getSlice().getItems()) != null && items.size() > 0) {
                            gridContent.mSeeMoreItem = items.get(i);
                        }
                        gridContent.mPrimaryAction = SliceQuery.find(sliceItem, "slice", new String[]{"shortcut", ItemInfo.KEY_TITLE}, new String[]{"actions"});
                        gridContent.mAllImages = true;
                        if ("slice".equals(sliceItem.getFormat())) {
                            List<SliceItem> items4 = sliceItem.getSlice().getItems();
                            ArrayList arrayList3 = new ArrayList();
                            int i4 = i;
                            while (i4 < items4.size()) {
                                SliceItem sliceItem2 = items4.get(i4);
                                List<SliceItem> list2 = items3;
                                boolean z = SliceQuery.find(sliceItem2, (String) null, "see_more") != null || sliceItem2.hasAnyHints("shortcut", "see_more", "keywords", "ttl", "last_updated", "overlay");
                                if ("content_description".equals(sliceItem2.getSubType())) {
                                    gridContent.mContentDescr = sliceItem2;
                                } else if (!z) {
                                    arrayList3.add(sliceItem2);
                                }
                                i4++;
                                items3 = list2;
                            }
                            list = items3;
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                SliceItem sliceItem3 = (SliceItem) arrayList3.get(i5);
                                if (!"content_description".equals(sliceItem3.getSubType())) {
                                    gridContent.processContent(new GridContent.CellContent(sliceItem3));
                                }
                            }
                        } else {
                            list = items3;
                            gridContent.processContent(new GridContent.CellContent(sliceItem));
                        }
                        gridContent.isValid();
                        VarHandle.storeStoreFence();
                        arrayList2.add(gridContent);
                    } else {
                        list = items3;
                        arrayList2.add(new RowContent(sliceItem, i3));
                    }
                }
                list = items3;
            }
            i3++;
            items3 = list;
            r3 = 0;
            i = 0;
        }
        if (this.mHeaderContent == null) {
            r2 = 1;
            r2 = 1;
            if (this.mRowItems.size() >= 1) {
                RowContent rowContent3 = (RowContent) this.mRowItems.get(0);
                this.mHeaderContent = rowContent3;
                rowContent3.setIsHeader(true);
            }
        } else {
            r2 = 1;
        }
        if (this.mRowItems.size() > 0 && (OpaqueKey$$ExternalSyntheticOutline0.m(this.mRowItems, (int) r2) instanceof GridContent)) {
            ((GridContent) OpaqueKey$$ExternalSyntheticOutline0.m(this.mRowItems, (int) r2)).setIsLastIndex(r2);
        }
        RowContent rowContent4 = this.mHeaderContent;
        SliceItem primaryAction = rowContent4 != null ? rowContent4.getPrimaryAction() : null;
        if (primaryAction == null) {
            sliceActionImpl = 0;
            primaryAction = SliceQuery.find(this.mSliceItem, "action", new String[]{"shortcut", ItemInfo.KEY_TITLE}, (String[]) null);
        } else {
            sliceActionImpl = 0;
        }
        primaryAction = primaryAction == null ? SliceQuery.find(this.mSliceItem, "action", (String) sliceActionImpl) : primaryAction;
        this.mPrimaryAction = primaryAction != null ? new SliceActionImpl(primaryAction) : sliceActionImpl;
    }

    public static int getRowType(SliceContent sliceContent, boolean z, List list) {
        if (sliceContent != null) {
            if (sliceContent instanceof GridContent) {
                return 1;
            }
            RowContent rowContent = (RowContent) sliceContent;
            SliceItem primaryAction = rowContent.getPrimaryAction();
            SliceActionImpl sliceActionImpl = primaryAction != null ? new SliceActionImpl(primaryAction) : null;
            if (rowContent.getRange() != null) {
                return "action".equals(rowContent.getRange().getFormat()) ? 4 : 5;
            }
            if (rowContent.getSelection() != null) {
                return 6;
            }
            if (sliceActionImpl != null && sliceActionImpl.isToggle()) {
                return 3;
            }
            if (z && list != null) {
                for (int i = 0; i < list.size(); i++) {
                    if (((SliceAction) list.get(i)).isToggle()) {
                        return 3;
                    }
                }
                return 0;
            }
            if (rowContent.getToggleItems().size() > 0) {
                return 3;
            }
        }
        return 0;
    }

    public RowContent getHeader() {
        return this.mHeaderContent;
    }

    public int getHeaderTemplateType() {
        return getRowType(this.mHeaderContent, true, this.mSliceActions);
    }

    @Override // androidx.slice.widget.SliceContent
    public final int getHeight(SliceStyle sliceStyle, SliceViewPolicy sliceViewPolicy) {
        sliceStyle.getClass();
        if (sliceViewPolicy.getMode() == 1) {
            return getHeader().getHeight(sliceStyle, sliceViewPolicy);
        }
        int maxHeight = sliceViewPolicy.getMaxHeight();
        boolean z = sliceViewPolicy.mScrollable;
        int listItemsHeight = sliceStyle.getListItemsHeight(getRowItems(), sliceViewPolicy);
        if (maxHeight > 0) {
            maxHeight = Math.max(getHeader().getHeight(sliceStyle, sliceViewPolicy), maxHeight);
        }
        int i = maxHeight > 0 ? maxHeight : sliceStyle.mListLargeHeight;
        if (listItemsHeight - i >= sliceStyle.mListMinScrollHeight && !sliceStyle.getExpandToAvailableHeight()) {
            listItemsHeight = i;
        } else if (maxHeight > 0) {
            listItemsHeight = Math.min(i, listItemsHeight);
        }
        return !z ? sliceStyle.getListItemsHeight(sliceStyle.getListItemsForNonScrollingList(this, listItemsHeight, sliceViewPolicy).getDisplayedItems(), sliceViewPolicy) : listItemsHeight;
    }

    public ArrayList<SliceContent> getRowItems() {
        return this.mRowItems;
    }

    public SliceContent getSeeMoreItem() {
        return this.mSeeMoreContent;
    }

    public final SliceActionImpl getShortcut(Context context) {
        SliceItem sliceItemFind;
        SliceItem sliceItemFind2;
        Intent launchIntentForPackage;
        IconCompat iconCompatCreateWithBitmap;
        SliceActionImpl sliceActionImpl = this.mPrimaryAction;
        if (sliceActionImpl != null) {
            return sliceActionImpl;
        }
        SliceItem sliceItem = this.mSliceItem;
        if (sliceItem != null) {
            SliceItem sliceItemFind3 = SliceQuery.find(sliceItem, "action", new String[]{ItemInfo.KEY_TITLE, "shortcut"}, (String[]) null);
            if (sliceItemFind3 != null) {
                sliceItemFind = SliceQuery.find(sliceItemFind3, "image", ItemInfo.KEY_TITLE);
                sliceItemFind2 = SliceQuery.find(sliceItemFind3, "text", (String) null);
            } else {
                sliceItemFind = null;
                sliceItemFind2 = null;
            }
            if (sliceItemFind3 == null) {
                sliceItemFind3 = SliceQuery.find(this.mSliceItem, "action", (String) null);
            }
            if (sliceItemFind == null) {
                sliceItemFind = SliceQuery.find(this.mSliceItem, "image", ItemInfo.KEY_TITLE);
            }
            if (sliceItemFind2 == null) {
                sliceItemFind2 = SliceQuery.find(this.mSliceItem, "text", ItemInfo.KEY_TITLE);
            }
            if (sliceItemFind == null) {
                sliceItemFind = SliceQuery.find(this.mSliceItem, "image", (String) null);
            }
            if (sliceItemFind2 == null) {
                sliceItemFind2 = SliceQuery.find(this.mSliceItem, "text", (String) null);
            }
            int imageMode = sliceItemFind != null ? SliceActionImpl.parseImageMode(sliceItemFind) : 5;
            if (context != null) {
                SliceItem sliceItemFind4 = SliceQuery.find(this.mSliceItem, "slice", (String) null);
                if (sliceItemFind4 != null) {
                    Uri uri = sliceItemFind4.getSlice().getUri();
                    IconCompat icon = sliceItemFind != null ? sliceItemFind.getIcon() : null;
                    CharSequence text = sliceItemFind2 != null ? sliceItemFind2.getText() : null;
                    PackageManager packageManager = context.getPackageManager();
                    ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(uri.getAuthority(), 0);
                    ApplicationInfo applicationInfo = providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.applicationInfo : null;
                    if (applicationInfo != null) {
                        if (icon == null) {
                            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                            if (applicationIcon instanceof BitmapDrawable) {
                                iconCompatCreateWithBitmap = IconCompat.createWithBitmap(((BitmapDrawable) applicationIcon).getBitmap());
                            } else {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                                applicationIcon.draw(canvas);
                                iconCompatCreateWithBitmap = IconCompat.createWithBitmap(bitmapCreateBitmap);
                            }
                            icon = iconCompatCreateWithBitmap;
                            imageMode = 2;
                        }
                        if (text == null) {
                            text = packageManager.getApplicationLabel(applicationInfo);
                        }
                        if (sliceItemFind3 == null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage(applicationInfo.packageName)) != null) {
                            PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 67108864);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                            Slice slice = new Slice();
                            slice.mSpec = null;
                            slice.mItems = Slice.NO_ITEMS;
                            slice.mUri = null;
                            slice.mHints = strArr;
                            slice.mItems = (SliceItem[]) arrayList.toArray(new SliceItem[arrayList.size()]);
                            slice.mUri = uri.toString();
                            slice.mSpec = null;
                            sliceItemFind3 = new SliceItem(activity, slice, (String) null, new String[0]);
                        }
                    }
                    if (sliceItemFind3 == null) {
                        sliceItemFind3 = new SliceItem(PendingIntent.getActivity(context, 0, new Intent(), 67108864), (Slice) null, (String) null, (String[]) null);
                    }
                    if (text != null && icon != null) {
                        return new SliceActionImpl(sliceItemFind3.getAction(), icon, imageMode, text);
                    }
                }
            } else if (sliceItemFind != null && sliceItemFind3 != null && sliceItemFind2 != null) {
                return new SliceActionImpl(sliceItemFind3.getAction(), sliceItemFind.getIcon(), imageMode, sliceItemFind2.getText());
            }
        }
        return null;
    }

    public List<SliceAction> getSliceActions() {
        return this.mSliceActions;
    }

    public final boolean isValid() {
        return this.mSliceItem != null && this.mRowItems.size() > 0;
    }
}
