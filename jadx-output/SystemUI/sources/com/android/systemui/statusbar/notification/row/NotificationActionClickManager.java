package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.ListenerSet;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationActionClickManager {
    private final ListenerSet actionClickListeners = new ListenerSet();

    public final void addActionClickListener(Consumer<NotificationEntry> consumer) {
        this.actionClickListeners.addIfAbsent(consumer);
    }

    public final void onNotificationActionClicked(NotificationEntry notificationEntry) {
        Iterator<Object> it = this.actionClickListeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(notificationEntry);
        }
    }

    public final void removeActionClickListener(Consumer<NotificationEntry> consumer) {
        this.actionClickListeners.remove(consumer);
    }
}
