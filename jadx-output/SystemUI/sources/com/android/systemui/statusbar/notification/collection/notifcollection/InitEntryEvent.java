package com.android.systemui.statusbar.notification.collection.notifcollection;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InitEntryEvent extends NotifEvent {
    private final NotificationEntry entry;

    public InitEntryEvent(NotificationEntry notificationEntry) {
        super("onEntryInit");
        this.entry = notificationEntry;
    }

    public final NotificationEntry component1() {
        return this.entry;
    }

    public final InitEntryEvent copy(NotificationEntry notificationEntry) {
        return new InitEntryEvent(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent
    public void dispatchToListener(NotifCollectionListener notifCollectionListener) {
        notifCollectionListener.onEntryInit(this.entry);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InitEntryEvent) && Intrinsics.areEqual(this.entry, ((InitEntryEvent) obj).entry);
    }

    public final NotificationEntry getEntry() {
        return this.entry;
    }

    public final int hashCode() {
        return this.entry.hashCode();
    }

    public String toString() {
        return "InitEntryEvent(entry=" + this.entry + ")";
    }
}
