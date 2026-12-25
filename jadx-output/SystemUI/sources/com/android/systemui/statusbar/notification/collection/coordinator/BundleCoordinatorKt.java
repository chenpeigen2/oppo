package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.UserHandle;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.data.model.AppData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BundleCoordinatorKt {
    public static final AppData access$toAppData(NotificationEntry notificationEntry) {
        return new AppData(notificationEntry.getSbn().getPackageName(), UserHandle.of(notificationEntry.getSbn().getNormalizedUserId()), ((Number) notificationEntry.timeAddedToBundle.second).longValue());
    }
}
