package com.android.systemui.statusbar;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.NotificationListener;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ NotificationListener f$0;
    public /* synthetic */ StatusBarNotification f$1;
    public /* synthetic */ NotificationListenerService.RankingMap f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationListener notificationListener = this.f$0;
        StatusBarNotification statusBarNotification = this.f$1;
        NotificationListenerService.RankingMap rankingMap = this.f$2;
        int i = this.f$3;
        Iterator it = notificationListener.mNotificationHandlers.iterator();
        while (it.hasNext()) {
            ((NotificationListener.NotificationHandler) it.next()).onNotificationRemoved(statusBarNotification, rankingMap, i);
        }
    }
}
