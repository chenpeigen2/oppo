package com.android.systemui.plugins.custom;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CustomRowMenuData {
    private final PendingIntent itemClickIntent;
    private final Icon itemIcon;
    private final String itemTitle;
    private final String popupMenuName;

    public CustomRowMenuData(String str, Icon icon, String str2, PendingIntent pendingIntent) {
        this.popupMenuName = str;
        this.itemIcon = icon;
        this.itemTitle = str2;
        this.itemClickIntent = pendingIntent;
    }

    public final PendingIntent getItemClickIntent() {
        return this.itemClickIntent;
    }

    public final Icon getItemIcon() {
        return this.itemIcon;
    }

    public final String getItemTitle() {
        return this.itemTitle;
    }

    public final String getPopupMenuName() {
        return this.popupMenuName;
    }
}
