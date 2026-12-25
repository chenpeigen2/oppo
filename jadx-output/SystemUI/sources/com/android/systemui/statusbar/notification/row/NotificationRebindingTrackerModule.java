package com.android.systemui.statusbar.notification.row;

import com.android.systemui.CoreStartable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationRebindingTrackerModule {
    public static final NotificationRebindingTrackerModule INSTANCE = new NotificationRebindingTrackerModule();

    public final CoreStartable provideNotificationRebindingTracker(NotificationRebindingTracker notificationRebindingTracker) {
        return notificationRebindingTracker;
    }
}
