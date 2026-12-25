package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class RowAppearanceCoordinatorEx {
    public boolean isAllowedChange(NotificationEntry notificationEntry, List<? extends PipelineEntry> list) {
        return true;
    }

    public boolean isAutoExpandFirstNotificationAllowed(NotificationEntry notificationEntry) {
        return true;
    }

    public boolean isForceExpanded(NotificationEntry notificationEntry) {
        return false;
    }
}
