package com.android.systemui.statusbar;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.NotificationListener;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationListener f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ NotificationListenerService.RankingMap f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationListener notificationListener = this.f$0;
                StatusBarNotification[] statusBarNotificationArr = (StatusBarNotification[]) this.f$1;
                NotificationListenerService.RankingMap rankingMap = this.f$2;
                int i = NotificationListener.$r8$clinit;
                ArrayList arrayList = new ArrayList();
                for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
                    String key = statusBarNotification.getKey();
                    NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
                    if (!rankingMap.getRanking(key, ranking)) {
                        ranking.populate(key, 0, false, 0, 0, 0, null, null, null, new ArrayList(), false, 0, false, 0L, new ArrayList(), new ArrayList(), false, false, false, null, false, 0, false, null);
                    }
                    arrayList.add(ranking);
                }
                NotificationListenerService.RankingMap rankingMap2 = new NotificationListenerService.RankingMap((NotificationListenerService.Ranking[]) arrayList.toArray(new NotificationListenerService.Ranking[0]));
                for (StatusBarNotification statusBarNotification2 : statusBarNotificationArr) {
                    Iterator it = notificationListener.mNotificationHandlers.iterator();
                    while (it.hasNext()) {
                        ((NotificationListener.NotificationHandler) it.next()).onNotificationPosted(statusBarNotification2, rankingMap2);
                    }
                }
                Iterator it2 = notificationListener.mNotificationHandlers.iterator();
                while (it2.hasNext()) {
                    ((NotificationListener.NotificationHandler) it2.next()).onNotificationsInitialized();
                }
                break;
            default:
                NotificationListener notificationListener2 = this.f$0;
                StatusBarNotification statusBarNotification3 = (StatusBarNotification) this.f$1;
                NotificationListenerService.RankingMap rankingMap3 = this.f$2;
                Iterator it3 = notificationListener2.mNotificationHandlers.iterator();
                while (it3.hasNext()) {
                    ((NotificationListener.NotificationHandler) it3.next()).onNotificationPosted(statusBarNotification3, rankingMap3);
                }
                break;
        }
    }
}
