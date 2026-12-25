package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.MenuBuilder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NavigationBarMenuBuilder {
    public int contentItemCount;
    public List items;
    public MenuBuilder menuBuilder;
    public int visibleContentItemCount;
    public int visibleMainItemCount;

    public int getContentItemCount() {
        return this.contentItemCount;
    }

    public final MenuItem getItemAt(int i) {
        return (MenuItem) ((ArrayList) this.items).get(i);
    }

    public int getVisibleContentItemCount() {
        return this.visibleContentItemCount;
    }

    public int getVisibleMainContentItemCount() {
        return this.visibleMainItemCount;
    }

    public final void refreshItems() {
        MenuBuilder menuBuilder = this.menuBuilder;
        this.items.clear();
        this.contentItemCount = 0;
        this.visibleContentItemCount = 0;
        this.visibleMainItemCount = 0;
        for (int i = 0; i < menuBuilder.size(); i++) {
            MenuItem item = menuBuilder.getItem(i);
            boolean zHasSubMenu = item.hasSubMenu();
            List list = this.items;
            if (zHasSubMenu) {
                if (!list.isEmpty() && !(CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.items) instanceof DividerMenuItem) && item.isVisible()) {
                    this.items.add(new DividerMenuItem());
                }
                this.items.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i2 = 0; i2 < subMenu.size(); i2++) {
                    MenuItem item2 = subMenu.getItem(i2);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    this.items.add(item2);
                    this.contentItemCount++;
                    if (item2.isVisible()) {
                        this.visibleContentItemCount++;
                    }
                }
                this.items.add(new DividerMenuItem());
            } else {
                list.add(item);
                this.contentItemCount++;
                if (item.isVisible()) {
                    this.visibleContentItemCount++;
                    this.visibleMainItemCount++;
                }
            }
        }
        if (this.items.isEmpty() || !(CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.items) instanceof DividerMenuItem)) {
            return;
        }
        List list2 = this.items;
        list2.remove(list2.size() - 1);
    }
}
