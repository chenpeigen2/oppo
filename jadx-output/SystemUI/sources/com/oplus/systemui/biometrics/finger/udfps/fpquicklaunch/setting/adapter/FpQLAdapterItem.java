package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.github.promeg.pinyinhelper.Pinyin;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.FpQLItemComparator;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ItemSort;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLAdapterItem implements ItemSort {
    public static final Companion Companion = new Companion();
    public int adapterViewType;
    private Character appCategoryTitle = '#';
    public boolean isShortcutCategory;
    private ItemInfo itemInfo;
    private String shortcutAppCategoryTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FpQLAdapterItem asApp(ItemInfo itemInfo) {
            FpQLAdapterItem fpQLAdapterItem = new FpQLAdapterItem();
            fpQLAdapterItem.setAdapterViewType(1);
            fpQLAdapterItem.setItemInfo(itemInfo);
            return fpQLAdapterItem;
        }

        public final FpQLAdapterItem asAppTitle(char c) {
            FpQLAdapterItem fpQLAdapterItem = new FpQLAdapterItem();
            fpQLAdapterItem.setAdapterViewType(2);
            fpQLAdapterItem.setAppCategoryTitle(Character.valueOf(c));
            return fpQLAdapterItem;
        }

        public final FpQLAdapterItem asRecommend() {
            FpQLAdapterItem fpQLAdapterItem = new FpQLAdapterItem();
            fpQLAdapterItem.setAdapterViewType(0);
            return fpQLAdapterItem;
        }

        public final FpQLAdapterItem asShortcutCategoryTitle(String str) {
            FpQLAdapterItem fpQLAdapterItem = new FpQLAdapterItem();
            fpQLAdapterItem.setAdapterViewType(2);
            fpQLAdapterItem.setShortcutAppCategoryTitle(str);
            fpQLAdapterItem.setShortcutCategory(true);
            return fpQLAdapterItem;
        }
    }

    public final int getAdapterViewType() {
        return this.adapterViewType;
    }

    public final Character getAppCategoryTitle() {
        return this.appCategoryTitle;
    }

    public final ItemInfo getItemInfo() {
        return this.itemInfo;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ItemSort
    public String getLabel() {
        ItemInfo itemInfo = this.itemInfo;
        if (itemInfo != null) {
            return itemInfo.getTitle();
        }
        return null;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ItemSort
    public String getPackageName() {
        ItemInfo itemInfo = this.itemInfo;
        if (itemInfo != null) {
            return itemInfo.getPackageName();
        }
        return null;
    }

    public final String getShortcutAppCategoryTitle() {
        return this.shortcutAppCategoryTitle;
    }

    public final void setAdapterViewType(int i) {
        this.adapterViewType = i;
    }

    public final void setAppCategoryTitle(String str) {
        char cCharAt = str.length() > 0 ? str.charAt(0) : '0';
        FpQLItemComparator.Companion.getClass();
        if (19968 <= cCharAt && cCharAt <= 40869) {
            this.appCategoryTitle = Character.valueOf(Character.toUpperCase(Pinyin.toPinyin(str).charAt(0)));
            return;
        }
        if ('0' > cCharAt || cCharAt > '9') {
            if (('A' > cCharAt || cCharAt > 'Z') && ('a' > cCharAt || cCharAt > 'z')) {
                return;
            }
            this.appCategoryTitle = Character.valueOf(Character.toUpperCase(cCharAt));
        }
    }

    public final void setItemInfo(ItemInfo itemInfo) {
        this.itemInfo = itemInfo;
    }

    public final void setShortcutAppCategoryTitle(String str) {
        this.shortcutAppCategoryTitle = str;
    }

    public final void setShortcutCategory(boolean z) {
        this.isShortcutCategory = z;
    }

    public String toString() {
        int i = this.adapterViewType;
        ItemInfo itemInfo = this.itemInfo;
        Character ch = this.appCategoryTitle;
        String str = this.shortcutAppCategoryTitle;
        boolean z = this.isShortcutCategory;
        StringBuilder sb = new StringBuilder("FpQLAdapterItem(adapterViewType=");
        sb.append(i);
        sb.append(", itemInfo=");
        sb.append(itemInfo);
        sb.append(", appCategoryTitle=");
        sb.append(ch);
        sb.append(", shortcutAppCategoryTitle=");
        sb.append(str);
        sb.append(", isShortcutCategory=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
    }

    public final void setAppCategoryTitle(Character ch) {
        this.appCategoryTitle = ch;
    }
}
