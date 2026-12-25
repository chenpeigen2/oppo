package com.android.systemui.statusbar.notification.collection.notifcollection;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EntryAddedEvent extends NotifEvent {
    private final NotificationEntry entry;

    public EntryAddedEvent(NotificationEntry notificationEntry) {
        super("onEntryAdded");
        this.entry = notificationEntry;
    }

    public final NotificationEntry component1() {
        return this.entry;
    }

    public final EntryAddedEvent copy(NotificationEntry notificationEntry) {
        return new EntryAddedEvent(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent
    public void dispatchToListener(NotifCollectionListener notifCollectionListener) {
        notifCollectionListener.onEntryAdded(this.entry);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EntryAddedEvent) && Intrinsics.areEqual(this.entry, ((EntryAddedEvent) obj).entry);
    }

    public final NotificationEntry getEntry() {
        return this.entry;
    }

    public final int hashCode() {
        return this.entry.hashCode();
    }

    public String toString() {
        return "EntryAddedEvent(entry=" + this.entry + ")";
    }
}
