package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.content.pm.ApplicationInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusNotificationContentInflaterEx {
    default void addFieldsFromContext(ApplicationInfo applicationInfo, Notification notification) {
        if (applicationInfo == null || notification == null) {
            return;
        }
        Notification.addFieldsFromContext(applicationInfo, notification);
    }
}
