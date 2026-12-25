package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class NotifInflaterLogger$$ExternalSyntheticOutline0 {
    public static void m(NotificationEntry notificationEntry, LogMessage logMessage, LogBuffer logBuffer, LogMessage logMessage2) {
        logMessage.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logBuffer.commit(logMessage2);
    }
}
