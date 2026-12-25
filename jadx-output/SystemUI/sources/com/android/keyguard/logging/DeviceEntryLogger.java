package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryLogger {
    private final LogBuffer logBuffer;

    public DeviceEntryLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void d(String str) {
        log(str, LogLevel.DEBUG);
    }

    public final void log(String str, LogLevel logLevel) {
        this.logBuffer.log("DeviceEntryLogger", logLevel, str, (Throwable) null);
    }
}
