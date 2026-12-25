package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.ListenerSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BindEventManager {
    private final ListenerSet listeners = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Listener {
        void onViewBound(NotificationEntry notificationEntry);
    }

    public final boolean addListener(Listener listener) {
        return this.listeners.addIfAbsent(listener);
    }

    public final ListenerSet getListeners() {
        return this.listeners;
    }

    public final boolean removeListener(Listener listener) {
        return this.listeners.remove(listener);
    }
}
