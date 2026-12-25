package com.android.systemui.media;

import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationMediaManager$3$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ NotificationMediaManager.AnonymousClass3 f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        NotificationMediaManager notificationMediaManager = this.f$0.this$0;
        notificationMediaManager.mNotifCollection.dismissNotification(notificationEntry, new DismissedByUserStats(3, notificationMediaManager.mVisibilityProvider.obtain(notificationEntry, true)));
    }
}
