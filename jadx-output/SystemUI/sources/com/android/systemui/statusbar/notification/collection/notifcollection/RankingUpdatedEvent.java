package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.service.notification.NotificationListenerService;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RankingUpdatedEvent extends NotifEvent {
    private final NotificationListenerService.RankingMap rankingMap;

    public RankingUpdatedEvent(NotificationListenerService.RankingMap rankingMap) {
        super("onRankingUpdate");
        this.rankingMap = rankingMap;
    }

    public final NotificationListenerService.RankingMap component1() {
        return this.rankingMap;
    }

    public final RankingUpdatedEvent copy(NotificationListenerService.RankingMap rankingMap) {
        return new RankingUpdatedEvent(rankingMap);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent
    public void dispatchToListener(NotifCollectionListener notifCollectionListener) {
        notifCollectionListener.onRankingUpdate(this.rankingMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RankingUpdatedEvent) && Intrinsics.areEqual(this.rankingMap, ((RankingUpdatedEvent) obj).rankingMap);
    }

    public final NotificationListenerService.RankingMap getRankingMap() {
        return this.rankingMap;
    }

    public final int hashCode() {
        return this.rankingMap.hashCode();
    }

    public String toString() {
        return "RankingUpdatedEvent(rankingMap=" + this.rankingMap + ")";
    }
}
