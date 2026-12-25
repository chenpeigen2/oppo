package com.oplus.systemui.notification.aod.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusPanoramicAodModule_Companion_ProvideNotificationAodLogBufferFactory implements Factory {
    public static LogBuffer provideNotificationAodLogBuffer(LogBufferFactory logBufferFactory) {
        LogBuffer logBufferProvideNotificationAodLogBuffer = OplusPanoramicAodModule.Companion.provideNotificationAodLogBuffer(logBufferFactory);
        logBufferProvideNotificationAodLogBuffer.getClass();
        return logBufferProvideNotificationAodLogBuffer;
    }
}
