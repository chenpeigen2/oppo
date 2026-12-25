package com.android.systemui.statusbar.notification.collection.notifcollection;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EntryUpdatedEvent extends NotifEvent {
    private final NotificationEntry entry;
    private final UpdateSource source;

    public EntryUpdatedEvent(NotificationEntry notificationEntry, UpdateSource updateSource) {
        super(updateSource == UpdateSource.SystemUi ? "onEntryUpdated" : "onEntryUpdated fromSystem=true");
        this.entry = notificationEntry;
        this.source = updateSource;
    }

    public final NotificationEntry component1() {
        return this.entry;
    }

    public final UpdateSource component2() {
        return this.source;
    }

    public final EntryUpdatedEvent copy(NotificationEntry notificationEntry, UpdateSource updateSource) {
        return new EntryUpdatedEvent(notificationEntry, updateSource);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent
    public void dispatchToListener(NotifCollectionListener notifCollectionListener) {
        notifCollectionListener.onEntryUpdated(this.entry, this.source);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryUpdatedEvent)) {
            return false;
        }
        EntryUpdatedEvent entryUpdatedEvent = (EntryUpdatedEvent) obj;
        return Intrinsics.areEqual(this.entry, entryUpdatedEvent.entry) && this.source == entryUpdatedEvent.source;
    }

    public final NotificationEntry getEntry() {
        return this.entry;
    }

    public final UpdateSource getSource() {
        return this.source;
    }

    public final int hashCode() {
        return this.source.hashCode() + (this.entry.hashCode() * 31);
    }

    public String toString() {
        return "EntryUpdatedEvent(entry=" + this.entry + ", source=" + this.source + ")";
    }
}
