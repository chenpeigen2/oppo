package com.oplus.systemui.notification.mcs;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationDismissibilityProviderExtImp extends NotificationDismissibilityProviderExt {
    private final Context context;

    public NotificationDismissibilityProviderExtImp(Context context) {
        this.context = context;
    }

    @Override // com.oplus.systemui.notification.mcs.NotificationDismissibilityProviderExt
    public boolean isCommercializeDismissAble(NotificationEntry notificationEntry) {
        return OplusNotificationCommercializeControl.isCommercializeDismissAble(this.context, notificationEntry);
    }
}
