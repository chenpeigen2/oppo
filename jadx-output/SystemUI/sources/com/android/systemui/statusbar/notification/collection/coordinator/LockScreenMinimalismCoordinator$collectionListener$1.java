package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenMinimalismCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ LockScreenMinimalismCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (!lockScreenMinimalismCoordinator.minimalismEnabled || lockScreenMinimalismCoordinator.isShadeVisible) {
            return;
        }
        lockScreenMinimalismCoordinator.logger.logUnseenAdded(notificationEntry.getKey());
        lockScreenMinimalismCoordinator.unseenNotifications.add(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (lockScreenMinimalismCoordinator.minimalismEnabled && lockScreenMinimalismCoordinator.unseenNotifications.remove(notificationEntry)) {
            lockScreenMinimalismCoordinator.logger.logUnseenRemoved(notificationEntry.getKey());
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (!lockScreenMinimalismCoordinator.minimalismEnabled || lockScreenMinimalismCoordinator.isShadeVisible) {
            return;
        }
        lockScreenMinimalismCoordinator.logger.logUnseenUpdated(notificationEntry.getKey());
        lockScreenMinimalismCoordinator.unseenNotifications.add(notificationEntry);
    }
}
