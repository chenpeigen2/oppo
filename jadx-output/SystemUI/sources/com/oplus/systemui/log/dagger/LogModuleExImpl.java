package com.oplus.systemui.log.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogModuleExImpl {
    public static final LogModuleExImpl INSTANCE = new LogModuleExImpl();

    public final LogBuffer provideCommandQueueLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "CommandQueueLog", 60, false, null, 16);
    }
}
