package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.notification.row.menupanel.snoozepanel.SettingsPanelHelper;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationPopupMenu {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationPopupMenu newInstance(Context context, NotificationPopupMenuOperation notificationPopupMenuOperation, SettingsPanelHelper settingsPanelHelper) {
            return new NotificationPopupMenuImpl(context, notificationPopupMenuOperation, settingsPanelHelper);
        }
    }

    void dismissDialog(String str);

    void performItemAction(ExpandableNotificationRow expandableNotificationRow, MenuItem menuItem);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MenuItem extends PopupListItem {
        public final boolean checkable;
        public final boolean checked;
        public boolean clickAfterDismissEnd;
        public final boolean enable;
        private final Drawable menuIcon;
        private final NotificationPopupMenuOperation.Operation menuOperation;
        private final String menuTitle;
        public final int redDotCount;

        public MenuItem(NotificationPopupMenuOperation.Operation operation, String str, Drawable drawable, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            super(drawable, str, z2, i, z3);
            this.menuOperation = operation;
            this.menuTitle = str;
            this.menuIcon = drawable;
            this.checkable = z;
            this.checked = z2;
            this.redDotCount = i;
            this.enable = z3;
            this.clickAfterDismissEnd = z4;
        }

        public final NotificationPopupMenuOperation.Operation component1() {
            return this.menuOperation;
        }

        public final String component2() {
            return this.menuTitle;
        }

        public final Drawable component3() {
            return this.menuIcon;
        }

        public final MenuItem copy(NotificationPopupMenuOperation.Operation operation, String str, Drawable drawable, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            return new MenuItem(operation, str, drawable, z, z2, i, z3, z4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MenuItem)) {
                return false;
            }
            MenuItem menuItem = (MenuItem) obj;
            return this.menuOperation == menuItem.menuOperation && Intrinsics.areEqual(this.menuTitle, menuItem.menuTitle) && Intrinsics.areEqual(this.menuIcon, menuItem.menuIcon) && this.checkable == menuItem.checkable && this.checked == menuItem.checked && this.redDotCount == menuItem.redDotCount && this.enable == menuItem.enable && this.clickAfterDismissEnd == menuItem.clickAfterDismissEnd;
        }

        public final boolean getCheckable() {
            return this.checkable;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public final boolean getClickAfterDismissEnd() {
            return this.clickAfterDismissEnd;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final Drawable getMenuIcon() {
            return this.menuIcon;
        }

        public final NotificationPopupMenuOperation.Operation getMenuOperation() {
            return this.menuOperation;
        }

        public final String getMenuTitle() {
            return this.menuTitle;
        }

        public final int getRedDotCount() {
            return this.redDotCount;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.menuOperation.hashCode() * 31, 31, this.menuTitle);
            Drawable drawable = this.menuIcon;
            return Boolean.hashCode(this.clickAfterDismissEnd) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.redDotCount, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (drawable == null ? 0 : drawable.hashCode())) * 31, 31, this.checkable), 31, this.checked), 31), 31, this.enable);
        }

        public final void setClickAfterDismissEnd(boolean z) {
            this.clickAfterDismissEnd = z;
        }

        public String toString() {
            NotificationPopupMenuOperation.Operation operation = this.menuOperation;
            String str = this.menuTitle;
            Drawable drawable = this.menuIcon;
            boolean z = this.clickAfterDismissEnd;
            StringBuilder sb = new StringBuilder("MenuItem(menuOperation=");
            sb.append(operation);
            sb.append(", menuTitle=");
            sb.append(str);
            sb.append(", menuIcon=");
            sb.append(drawable);
            sb.append(", checkable=");
            sb.append(this.checkable);
            sb.append(", checked=");
            PromptIconState$$ExternalSyntheticOutline0.m(this.redDotCount, ", redDotCount=", ", enable=", sb, this.checked);
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", clickAfterDismissEnd=", ")", sb, this.enable, z);
        }

        public /* synthetic */ MenuItem(NotificationPopupMenuOperation.Operation operation, String str, Drawable drawable) {
            this(operation, str, drawable, false, false, -1, true, false);
        }
    }
}
