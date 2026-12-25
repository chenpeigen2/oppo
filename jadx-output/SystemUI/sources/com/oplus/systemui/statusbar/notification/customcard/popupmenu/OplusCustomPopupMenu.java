package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.coui.appcompat.poplist.PopupListItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusCustomPopupMenu {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final OplusCustomPopupMenu newInstance(Context context) {
            return new OplusCustomPopupMenuImpl(context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MenuItem extends PopupListItem {
        public final boolean checkable;
        public final boolean checked;
        public final boolean enable;
        public boolean isJumpActivity;
        private final Drawable menuIcon;
        private final String menuTitle;
        public final int redDotCount;

        public MenuItem(String str, Drawable drawable, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            super(drawable, str, z2, i, z3);
            this.menuTitle = str;
            this.menuIcon = drawable;
            this.checkable = z;
            this.checked = z2;
            this.redDotCount = i;
            this.enable = z3;
            this.isJumpActivity = z4;
        }

        public final String component1() {
            return this.menuTitle;
        }

        public final Drawable component2() {
            return this.menuIcon;
        }

        public final MenuItem copy(String str, Drawable drawable, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            return new MenuItem(str, drawable, z, z2, i, z3, z4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MenuItem)) {
                return false;
            }
            MenuItem menuItem = (MenuItem) obj;
            return Intrinsics.areEqual(this.menuTitle, menuItem.menuTitle) && Intrinsics.areEqual(this.menuIcon, menuItem.menuIcon) && this.checkable == menuItem.checkable && this.checked == menuItem.checked && this.redDotCount == menuItem.redDotCount && this.enable == menuItem.enable && this.isJumpActivity == menuItem.isJumpActivity;
        }

        public final boolean getCheckable() {
            return this.checkable;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final Drawable getMenuIcon() {
            return this.menuIcon;
        }

        public final String getMenuTitle() {
            return this.menuTitle;
        }

        public final int getRedDotCount() {
            return this.redDotCount;
        }

        public final int hashCode() {
            String str = this.menuTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Drawable drawable = this.menuIcon;
            return Boolean.hashCode(this.isJumpActivity) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.redDotCount, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31, 31, this.checkable), 31, this.checked), 31), 31, this.enable);
        }

        public final void setJumpActivity(boolean z) {
            this.isJumpActivity = z;
        }

        public String toString() {
            String str = this.menuTitle;
            Drawable drawable = this.menuIcon;
            boolean z = this.isJumpActivity;
            StringBuilder sb = new StringBuilder("MenuItem(menuTitle=");
            sb.append(str);
            sb.append(", menuIcon=");
            sb.append(drawable);
            sb.append(", checkable=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", checked=", ", redDotCount=", sb, this.checkable, this.checked);
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.redDotCount, ", enable=", ", isJumpActivity=", sb, this.enable);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
        }
    }

    void performItemAction(ViewGroup viewGroup, CustomRowEntry customRowEntry, MenuItem menuItem, StatusBarNotification statusBarNotification, Function0 function0, int i, String str);
}
