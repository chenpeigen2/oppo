package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EntryRemovedEvent extends NotifEvent {
    private final NotificationEntry entry;
    public final int reason;

    public EntryRemovedEvent(NotificationEntry notificationEntry, int i) {
        super(FileProvider$$ExternalSyntheticOutline0.m("onEntryRemoved ", NotifCollectionLoggerKt.cancellationReasonDebugString(i)));
        this.entry = notificationEntry;
        this.reason = i;
    }

    public final NotificationEntry component1() {
        return this.entry;
    }

    public final EntryRemovedEvent copy(NotificationEntry notificationEntry, int i) {
        return new EntryRemovedEvent(notificationEntry, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent
    public void dispatchToListener(NotifCollectionListener notifCollectionListener) {
        notifCollectionListener.onEntryRemoved(this.entry, this.reason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryRemovedEvent)) {
            return false;
        }
        EntryRemovedEvent entryRemovedEvent = (EntryRemovedEvent) obj;
        return Intrinsics.areEqual(this.entry, entryRemovedEvent.entry) && this.reason == entryRemovedEvent.reason;
    }

    public final NotificationEntry getEntry() {
        return this.entry;
    }

    public final int getReason() {
        return this.reason;
    }

    public final int hashCode() {
        return Integer.hashCode(this.reason) + (this.entry.hashCode() * 31);
    }

    public String toString() {
        return "EntryRemovedEvent(entry=" + this.entry + ", reason=" + this.reason + ")";
    }
}
