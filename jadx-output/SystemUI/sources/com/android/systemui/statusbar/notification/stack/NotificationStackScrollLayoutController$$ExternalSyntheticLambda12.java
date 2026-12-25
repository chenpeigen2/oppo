package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.VisibilityLocationProvider;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda12 implements VisibilityLocationProvider {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // com.android.systemui.statusbar.notification.VisibilityLocationProvider
    public final boolean isInVisibleLocation(NotificationEntry notificationEntry) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.f$0;
        boolean z = NotificationStackScrollLayoutController.DEBUG;
        return notificationStackScrollLayoutController.isInVisibleLocation$1(notificationEntry);
    }
}
