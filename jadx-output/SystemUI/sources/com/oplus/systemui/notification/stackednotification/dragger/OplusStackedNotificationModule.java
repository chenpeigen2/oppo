package com.oplus.systemui.notification.stackednotification.dragger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStackedNotificationModule {
    public static final OplusStackedNotificationModule INSTANCE = new OplusStackedNotificationModule();
    private static final String STACKED_NOTIFICATION_LOG_BUFFER = "StackedNotificationLog";

    public final LogBuffer provideStackedNotificationLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, STACKED_NOTIFICATION_LOG_BUFFER, 500, false, null, 28);
    }
}
