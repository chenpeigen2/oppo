package com.oplus.systemui.notification.livealert.data.repository;

import com.oplus.systemui.notification.livealertfilter.NotificationLiveAlertFilterEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationLiveAlertFilterExImpl$rebuildNotificationFilterListener$1 implements NotificationLiveAlertFilterEx.RebuildNotificationFilterListener {
    public /* synthetic */ NotificationLiveAlertFilterExImpl this$0;

    @Override // com.oplus.systemui.notification.livealertfilter.NotificationLiveAlertFilterEx.RebuildNotificationFilterListener
    public final void onRebuildNotificationFilter(String str) {
        NotificationLiveAlertFilterExImpl notificationLiveAlertFilterExImpl = this.this$0;
        if (notificationLiveAlertFilterExImpl.filterName == null) {
            notificationLiveAlertFilterExImpl.filterName = str;
            notificationLiveAlertFilterExImpl.oplusLiveAlertFilterByNotification.notifyConditionChanged(str);
        }
    }
}
