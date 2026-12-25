package com.android.systemui.statusbar.notification.icon;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IconManager$entryListener$1 implements NotifCollectionListener {
    public /* synthetic */ IconManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryCleanUp(NotificationEntry notificationEntry) {
        notificationEntry.removeOnSensitivityChangedListener(this.this$0.sensitivityListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryInit(NotificationEntry notificationEntry) {
        notificationEntry.addOnSensitivityChangedListener(this.this$0.sensitivityListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onRankingApplied() {
        this.this$0.recalculateForImportantConversationChange();
    }
}
