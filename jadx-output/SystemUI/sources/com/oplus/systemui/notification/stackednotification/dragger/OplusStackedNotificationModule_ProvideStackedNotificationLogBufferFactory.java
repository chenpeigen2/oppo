package com.oplus.systemui.notification.stackednotification.dragger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusStackedNotificationModule_ProvideStackedNotificationLogBufferFactory implements Factory {
    public static LogBuffer provideStackedNotificationLogBuffer(LogBufferFactory logBufferFactory) {
        LogBuffer logBufferProvideStackedNotificationLogBuffer = OplusStackedNotificationModule.INSTANCE.provideStackedNotificationLogBuffer(logBufferFactory);
        logBufferProvideStackedNotificationLogBuffer.getClass();
        return logBufferProvideStackedNotificationLogBuffer;
    }
}
