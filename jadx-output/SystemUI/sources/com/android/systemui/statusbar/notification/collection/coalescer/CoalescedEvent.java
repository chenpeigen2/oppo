package com.android.systemui.statusbar.notification.collection.coalescer;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CoalescedEvent {
    private EventBatch batch;
    private final String key;
    public int position;
    private NotificationListenerService.Ranking ranking;
    private StatusBarNotification sbn;

    public CoalescedEvent(String str, int i, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, EventBatch eventBatch) {
        this.key = str;
        this.position = i;
        this.sbn = statusBarNotification;
        this.ranking = ranking;
        this.batch = eventBatch;
    }

    public final String component1() {
        return this.key;
    }

    public final StatusBarNotification component3() {
        return this.sbn;
    }

    public final NotificationListenerService.Ranking component4() {
        return this.ranking;
    }

    public final EventBatch component5() {
        return this.batch;
    }

    public final CoalescedEvent copy(String str, int i, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, EventBatch eventBatch) {
        return new CoalescedEvent(str, i, statusBarNotification, ranking, eventBatch);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoalescedEvent)) {
            return false;
        }
        CoalescedEvent coalescedEvent = (CoalescedEvent) obj;
        return Intrinsics.areEqual(this.key, coalescedEvent.key) && this.position == coalescedEvent.position && Intrinsics.areEqual(this.sbn, coalescedEvent.sbn) && Intrinsics.areEqual(this.ranking, coalescedEvent.ranking) && Intrinsics.areEqual(this.batch, coalescedEvent.batch);
    }

    public final EventBatch getBatch() {
        return this.batch;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getPosition() {
        return this.position;
    }

    public final NotificationListenerService.Ranking getRanking() {
        return this.ranking;
    }

    public final StatusBarNotification getSbn() {
        return this.sbn;
    }

    public final int hashCode() {
        int iHashCode = (this.ranking.hashCode() + ((this.sbn.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.position, this.key.hashCode() * 31, 31)) * 31)) * 31;
        EventBatch eventBatch = this.batch;
        return iHashCode + (eventBatch == null ? 0 : eventBatch.hashCode());
    }

    public final void setBatch(EventBatch eventBatch) {
        this.batch = eventBatch;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRanking(NotificationListenerService.Ranking ranking) {
        this.ranking = ranking;
    }

    public final void setSbn(StatusBarNotification statusBarNotification) {
        this.sbn = statusBarNotification;
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("CoalescedEvent(key=", this.key, ")");
    }
}
