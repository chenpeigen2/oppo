package com.android.systemui.statusbar;

import android.os.SystemClock;
import android.service.notification.NotificationListenerService;
import android.util.Log;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationListener notificationListener = this.f$0;
        NotificationListenerService.RankingMap rankingMap = (NotificationListenerService.RankingMap) ((ConcurrentLinkedDeque) notificationListener.mRankingMapQueue).pollFirst();
        if (rankingMap == null) {
            Log.wtf("NotificationListener", "mRankingMapQueue was empty!");
        }
        if (!notificationListener.mRankingMapQueue.isEmpty()) {
            ((SystemClockImpl) notificationListener.mSystemClock).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (notificationListener.mSkippingRankingUpdatesSince == -1) {
                notificationListener.mSkippingRankingUpdatesSince = jElapsedRealtime;
            }
            if (jElapsedRealtime - notificationListener.mSkippingRankingUpdatesSince < 500) {
                return;
            }
        }
        notificationListener.mSkippingRankingUpdatesSince = -1L;
        Iterator it = notificationListener.mNotificationHandlers.iterator();
        while (it.hasNext()) {
            ((NotificationListener.NotificationHandler) it.next()).onNotificationRankingUpdate(rankingMap);
        }
    }
}
