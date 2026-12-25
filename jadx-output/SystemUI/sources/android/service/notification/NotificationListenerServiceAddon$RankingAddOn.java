package android.service.notification;

import android.service.notification.NotificationListenerService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationListenerServiceAddon$RankingAddOn {
    public static final NotificationListenerServiceAddon$RankingAddOn INSTANCE = new NotificationListenerServiceAddon$RankingAddOn();

    public static final float getRankingScore(NotificationListenerService.Ranking ranking) {
        return ranking.getRankingScore();
    }
}
