package com.android.systemui.statusbar.notification.collection.provider;

import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4;
import com.android.systemui.util.ListenerSet;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LaunchFullScreenIntentProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LaunchFullScreenIntentProvider";
    private final ListenerSet listeners = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onFullScreenIntentRequested(NotificationEntry notificationEntry);
    }

    public final void launchFullScreenIntent(NotificationEntry notificationEntry) {
        if (this.listeners.isEmpty()) {
            Log.wtf(TAG, "no listeners found when launchFullScreenIntent requested");
        }
        Iterator<Object> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4) ((Listener) it.next())).onFullScreenIntentRequested(notificationEntry);
        }
    }

    public final void registerListener(Listener listener) {
        this.listeners.addIfAbsent(listener);
    }

    public final void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }
}
