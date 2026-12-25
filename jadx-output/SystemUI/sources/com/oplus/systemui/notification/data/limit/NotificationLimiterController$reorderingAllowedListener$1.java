package com.oplus.systemui.notification.data.limit;

import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationLimiterController$reorderingAllowedListener$1 implements OnReorderingAllowedListener {
    public /* synthetic */ NotificationLimiterController this$0;

    @Override // com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener
    public final void onReorderingAllowed() {
        NotificationLimiterController notificationLimiterController = this.this$0;
        notificationLimiterController.cancelNotificationsByLimit(notificationLimiterController.notifCollection);
    }
}
