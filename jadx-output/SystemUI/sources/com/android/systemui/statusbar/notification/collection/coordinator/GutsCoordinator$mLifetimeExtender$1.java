package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GutsCoordinator$mLifetimeExtender$1 implements NotifLifetimeExtender {
    public /* synthetic */ GutsCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void cancelLifetimeExtension(NotificationEntry notificationEntry) {
        this.this$0.notifsExtendingLifetime.remove(notificationEntry.getKey());
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public String getName() {
        return "GutsCoordinator";
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final boolean maybeExtendLifetime(NotificationEntry notificationEntry, int i) {
        GutsCoordinator gutsCoordinator = this.this$0;
        boolean zAccess$isCurrentlyShowingGuts = GutsCoordinator.access$isCurrentlyShowingGuts(gutsCoordinator, notificationEntry);
        if (zAccess$isCurrentlyShowingGuts) {
            gutsCoordinator.notifsExtendingLifetime.add(notificationEntry.getKey());
        }
        return zAccess$isCurrentlyShowingGuts;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public void setCallback(NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback) {
        this.this$0.onEndLifetimeExtensionCallback = onEndLifetimeExtensionCallback;
    }
}
