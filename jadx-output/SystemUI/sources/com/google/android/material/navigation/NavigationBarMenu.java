package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.MenuBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NavigationBarMenu extends MenuBuilder {
    public int maxItemCount;
    public Class viewClass;

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public final MenuItem addInternal(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= this.maxItemCount) {
            stopDispatchingItemsChanged();
            MenuItem menuItemAddInternal = super.addInternal(i, i2, i3, charSequence);
            startDispatchingItemsChanged();
            return menuItemAddInternal;
        }
        String simpleName = this.viewClass.getSimpleName();
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Maximum number of items supported by ", simpleName, " is ");
        sbM.append(this.maxItemCount);
        sbM.append(". Limit can be checked with ");
        sbM.append(simpleName);
        sbM.append("#getMaxItemCount()");
        throw new IllegalArgumentException(sbM.toString());
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.viewClass.getSimpleName().concat(" does not support submenus"));
    }

    public int getMaxItemCount() {
        return this.maxItemCount;
    }
}
