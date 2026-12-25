package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayoutController.NotificationListContainerImpl f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayoutController.NotificationListContainerImpl notificationListContainerImpl = this.f$0;
        ((NotificationStackScrollLayoutControllerExt) NotificationStackScrollLayoutController.this.mNotificationStackScrollLayoutControllerExt.get()).notifyViewGroupChangeAllowed(this.f$1);
    }
}
