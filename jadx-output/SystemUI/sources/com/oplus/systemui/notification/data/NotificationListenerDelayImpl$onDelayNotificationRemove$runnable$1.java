package com.oplus.systemui.notification.data;

import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.systemui.statusbar.NotificationListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationListenerDelayImpl$onDelayNotificationRemove$runnable$1 implements Runnable {
    public /* synthetic */ List $notificationHandlers;
    public /* synthetic */ NotificationListener $notificationListener;
    public /* synthetic */ StatusBarNotification $sbn;
    public /* synthetic */ NotificationListenerDelayImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.onNotificationRemovedBefore(this.$sbn);
        for (NotificationListener.NotificationHandler notificationHandler : this.$notificationHandlers) {
            try {
                StatusBarNotification statusBarNotification = this.$sbn;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    String str = LogUtil.TAG + LogUtil.TAG_NOTIFICATION;
                    StringBuilder sb = new StringBuilder();
                    sb.append("NotificationListenerDelayImpl");
                    sb.append(LogUtil.SEPARATOR);
                    sb.append("onDelayNotificationRemove removeCallbacks for pkg: " + statusBarNotification.getKey());
                    Log.d(str, sb.toString());
                }
                notificationHandler.onNotificationRemoved(this.$sbn, this.$notificationListener.getCurrentRanking());
            } catch (IllegalArgumentException unused) {
                LogUtil.e$default(LogUtil.TAG_NOTIFICATION, "NotificationListenerDelayImpl", FileProvider$$ExternalSyntheticOutline0.m("ranking map is wrong, key: ", this.$sbn.getKey()), null, 8);
            }
        }
    }
}
