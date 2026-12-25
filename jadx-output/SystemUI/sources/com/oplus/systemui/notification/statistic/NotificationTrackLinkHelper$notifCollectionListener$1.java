package com.oplus.systemui.notification.statistic;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationTrackLinkHelper$notifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ NotificationTrackLinkHelper this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        NotificationTrackLinkHelper.access$onNotificationPost(this.this$0, notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        NotificationTrackLinkHelper.access$onNotificationPost(this.this$0, notificationEntry);
    }
}
