package com.oplus.systemui.notification.blur;

import android.view.View;
import com.android.systemui.R;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewBlurManager$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ ViewBlurManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryCleanUp(NotificationEntry notificationEntry) {
        View viewFindViewById;
        NotificationMenuRowPlugin provider;
        ArrayList<NotificationMenuRowPlugin.MenuItem> menuItems;
        NotificationBackgroundView notificationBackgroundView;
        ExpandableNotificationRow row;
        ViewBlurManager viewBlurManager = this.this$0;
        ExpandableNotificationRow row2 = notificationEntry.getRow();
        int i = 0;
        if (row2 != null && (notificationBackgroundView = row2.mBackgroundNormal) != null) {
            ExpandableNotificationRow row3 = notificationEntry.getRow();
            viewBlurManager.releaseBlurProxyForView(notificationBackgroundView, !((row3 != null && row3.mPinnedStatus.isPinned()) || ((row = notificationEntry.getRow()) != null && row.mHeadsupDisappearRunning)), "backgroundNormal EntryCleanUp");
        }
        ExpandableNotificationRow row4 = notificationEntry.getRow();
        if (row4 != null && (provider = row4.getProvider()) != null && (menuItems = provider.getMenuItems(viewBlurManager.context)) != null) {
            int size = menuItems.size();
            while (i < size) {
                NotificationMenuRowPlugin.MenuItem menuItem = menuItems.get(i);
                i++;
                View menuView = menuItem.getMenuView();
                if (menuView != null) {
                    viewBlurManager.releaseBlurProxyForView(menuView, true, "menu EntryCleanUp");
                }
            }
        }
        ExpandableNotificationRow row5 = notificationEntry.getRow();
        if (row5 == null || (viewFindViewById = row5.findViewById(R.id.oplus_notification_expand_group_header_button)) == null) {
            return;
        }
        viewBlurManager.releaseBlurProxyForView(viewFindViewById, true, "expandGroupHeader EntryCleanUp");
    }
}
