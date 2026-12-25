package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeEventCoordinator$mNotifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ ShadeEventCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        ShadeEventCoordinator shadeEventCoordinator = this.this$0;
        boolean z = true;
        shadeEventCoordinator.mEntryRemoved = true;
        if (i != 1 && i != 3 && i != 2) {
            z = false;
        }
        shadeEventCoordinator.mEntryRemovedByUser = z;
    }
}
