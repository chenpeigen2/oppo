package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OriginalUnseenKeyguardCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (((KeyguardRepositoryImpl) originalUnseenKeyguardCoordinator.keyguardRepository).m5959isKeyguardShowing() || !originalUnseenKeyguardCoordinator.statusBarStateController.isExpanded()) {
            originalUnseenKeyguardCoordinator.logger.logUnseenAdded(notificationEntry.getKey(), notificationEntry.getSbn().getPostTime());
            originalUnseenKeyguardCoordinator.unseenNotifications.add(notificationEntry);
            originalUnseenKeyguardCoordinator.unseenEntryAdded.tryEmit(notificationEntry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (originalUnseenKeyguardCoordinator.unseenNotifications.remove(notificationEntry)) {
            originalUnseenKeyguardCoordinator.logger.logUnseenRemoved(notificationEntry.getKey());
            originalUnseenKeyguardCoordinator.unseenEntryRemoved.tryEmit(notificationEntry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (((KeyguardRepositoryImpl) originalUnseenKeyguardCoordinator.keyguardRepository).m5959isKeyguardShowing() || !originalUnseenKeyguardCoordinator.statusBarStateController.isExpanded()) {
            originalUnseenKeyguardCoordinator.logger.logUnseenUpdated(notificationEntry.getKey(), updateSource, notificationEntry.getSbn().getPostTime());
            if (updateSource != UpdateSource.App) {
                return;
            }
            originalUnseenKeyguardCoordinator.unseenNotifications.add(notificationEntry);
            originalUnseenKeyguardCoordinator.unseenEntryAdded.tryEmit(notificationEntry);
        }
    }
}
