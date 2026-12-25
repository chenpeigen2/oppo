package com.oplus.systemui.notification.aod.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusPanoramicAodModule {
    private static final String BUFFER_NAME = "OplusNotificationAodUpLogBuffer";
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LogBuffer provideNotificationAodLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, OplusPanoramicAodModule.BUFFER_NAME, 1000, false, null, 24);
        }
    }
}
