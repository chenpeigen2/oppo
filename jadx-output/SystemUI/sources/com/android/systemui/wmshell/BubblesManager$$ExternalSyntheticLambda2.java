package com.android.systemui.wmshell;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubblesManager$$ExternalSyntheticLambda2 implements IntConsumer {
    public /* synthetic */ BubblesManager f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ NotificationEntry f$2;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        BubblesManager bubblesManager = this.f$0;
        NotificationVisibilityProvider notificationVisibilityProvider = bubblesManager.mVisibilityProvider;
        List list = this.f$1;
        NotificationEntry notificationEntry = this.f$2;
        List list2 = bubblesManager.mCallbacks;
        if (i >= 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((BubbleCoordinator.AnonymousClass3) it.next()).removeNotification((NotificationEntry) list.get(i), new DismissedByUserStats(4, notificationVisibilityProvider.obtain((NotificationEntry) list.get(i), true)));
            }
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ((BubbleCoordinator.AnonymousClass3) it2.next()).removeNotification(notificationEntry, new DismissedByUserStats(4, notificationVisibilityProvider.obtain(notificationEntry, true)));
            }
        }
    }
}
