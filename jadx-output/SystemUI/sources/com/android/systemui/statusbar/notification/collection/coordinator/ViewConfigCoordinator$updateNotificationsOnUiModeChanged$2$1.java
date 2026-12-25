package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ViewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1 implements Runnable {
    public /* synthetic */ boolean $notifyChange;
    public /* synthetic */ ViewConfigCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Collection<BundleEntry> allBundles;
        Collection<NotificationEntry> allNotifsSorted;
        if (this.$notifyChange) {
            NotifPipeline notifPipeline = this.this$0.mPipeline;
            if (notifPipeline != null && (allNotifsSorted = notifPipeline.getAllNotifsSorted()) != null) {
                Iterator<T> it = allNotifsSorted.iterator();
                while (it.hasNext()) {
                    ExpandableNotificationRow row = ((NotificationEntry) it.next()).getRow();
                    if (row != null) {
                        row.onUiModeChanged();
                    }
                }
            }
            NotifPipeline notifPipeline2 = this.this$0.mPipeline;
            if (notifPipeline2 != null && (allBundles = notifPipeline2.getAllBundles()) != null) {
                Iterator<T> it2 = allBundles.iterator();
                while (it2.hasNext()) {
                    ((BundleEntry) it2.next()).onUiModeChanged();
                }
            }
        }
        NotificationGutsManager notificationGutsManager = this.this$0.mGutsManager;
        NotificationGuts notificationGuts = notificationGutsManager.mNotificationGutsExposed;
        if (notificationGuts != null) {
            notificationGuts.removeCallbacks(notificationGutsManager.mOpenRunnable);
            notificationGutsManager.mNotificationGutsExposed.closeControls(-1, -1, false, false);
        }
    }
}
