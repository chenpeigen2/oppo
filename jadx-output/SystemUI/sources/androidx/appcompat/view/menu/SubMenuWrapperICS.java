package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.internal.view.SupportSubMenu;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
class SubMenuWrapperICS extends MenuWrapperICS implements SubMenu {
    private final SupportSubMenu mSubMenu;

    public SubMenuWrapperICS(Context context, SupportSubMenu supportSubMenu) {
        super(context, supportSubMenu);
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        throw null;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        throw null;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        throw null;
    }
}
