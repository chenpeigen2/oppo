package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        this.this$0.cachedIcons.remove(notificationEntry.getKey());
    }
}
