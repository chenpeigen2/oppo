package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SmartspaceDedupingCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ SmartspaceDedupingCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.this$0;
        TrackedSmartspaceTarget trackedSmartspaceTarget = (TrackedSmartspaceTarget) smartspaceDedupingCoordinator.trackedSmartspaceTargets.get(notificationEntry.getKey());
        if (trackedSmartspaceTarget != null) {
            smartspaceDedupingCoordinator.updateFilterStatus(trackedSmartspaceTarget);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        TrackedSmartspaceTarget trackedSmartspaceTarget = (TrackedSmartspaceTarget) this.this$0.trackedSmartspaceTargets.get(notificationEntry.getKey());
        if (trackedSmartspaceTarget != null) {
            Runnable cancelTimeoutRunnable = trackedSmartspaceTarget.getCancelTimeoutRunnable();
            if (cancelTimeoutRunnable != null) {
                cancelTimeoutRunnable.run();
            }
            trackedSmartspaceTarget.setCancelTimeoutRunnable(null);
            trackedSmartspaceTarget.setAlertExceptionExpires(0L);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.this$0;
        TrackedSmartspaceTarget trackedSmartspaceTarget = (TrackedSmartspaceTarget) smartspaceDedupingCoordinator.trackedSmartspaceTargets.get(notificationEntry.getKey());
        if (trackedSmartspaceTarget != null) {
            smartspaceDedupingCoordinator.updateFilterStatus(trackedSmartspaceTarget);
        }
    }
}
