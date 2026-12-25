package com.oplus.systemui.notification.extbutton.mcs;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonMcsBridge$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ NotificationExtButtonMcsBridge this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        NotificationExtButtonMcsBridge notificationExtButtonMcsBridge = this.this$0;
        if (notificationExtButtonMcsBridge.pendingGroupFlushes.isEmpty()) {
            return;
        }
        NotificationExtButtonMcsBridge.access$flushPendingGroupsForTrigger(notificationExtButtonMcsBridge, notificationEntry.getKey(), "entryRemoved");
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        NotificationExtButtonMcsBridge notificationExtButtonMcsBridge = this.this$0;
        if (notificationExtButtonMcsBridge.pendingGroupFlushes.isEmpty()) {
            return;
        }
        NotificationExtButtonMcsBridge.access$flushPendingGroupsForTrigger(notificationExtButtonMcsBridge, notificationEntry.getKey(), "entryUpdated");
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onRankingApplied() {
        NotificationExtButtonMcsBridge.access$onRankingImportanceApplied(this.this$0);
    }
}
