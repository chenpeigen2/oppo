package com.android.systemui.lowlightclock;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightLogger {
    private final LogBuffer buffer;

    public LowLightLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void d(String str, String str2) {
        this.buffer.log(str, LogLevel.DEBUG, str2, (Throwable) null);
    }
}
