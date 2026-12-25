package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStatsLoggerCoordinator implements Coordinator {
    private final NotificationStatsLoggerCoordinator$collectionListener$1 collectionListener;
    private final NotificationStatsLogger logger;

    public NotificationStatsLoggerCoordinator(NotificationStatsLogger notificationStatsLogger) {
        this.logger = notificationStatsLogger;
        NotificationStatsLoggerCoordinator$collectionListener$1 notificationStatsLoggerCoordinator$collectionListener$1 = new NotificationStatsLoggerCoordinator$collectionListener$1();
        notificationStatsLoggerCoordinator$collectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectionListener = notificationStatsLoggerCoordinator$collectionListener$1;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addCollectionListener(this.collectionListener);
    }
}
