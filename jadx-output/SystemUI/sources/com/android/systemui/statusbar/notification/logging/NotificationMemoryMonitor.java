package com.android.systemui.statusbar.notification.logging;

import android.util.Log;
import com.android.systemui.CoreStartable;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationMemoryMonitor implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationMemory";
    private final NotificationMemoryDumper notificationMemoryDumper;
    private final Lazy notificationMemoryLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NotificationMemoryMonitor(NotificationMemoryDumper notificationMemoryDumper, Lazy lazy) {
        this.notificationMemoryDumper = notificationMemoryDumper;
        this.notificationMemoryLogger = lazy;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Log.d(TAG, "NotificationMemoryMonitor initialized.");
        this.notificationMemoryDumper.init();
        ((NotificationMemoryLogger) this.notificationMemoryLogger.get()).init();
    }
}
