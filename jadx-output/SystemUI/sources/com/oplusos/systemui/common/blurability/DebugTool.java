package com.oplusos.systemui.common.blurability;

import com.android.systemui.log.LogBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DebugTool {
    public static final DebugTool INSTANCE = new DebugTool();
    private static LogBuffer logBuffer;
    public static boolean openDebug;

    public final LogBuffer getLogBuffer() {
        return logBuffer;
    }

    public final boolean getOpenDebug() {
        return openDebug;
    }

    public final void setLogBuffer(LogBuffer logBuffer2) {
        logBuffer = logBuffer2;
    }

    public final void setOpenDebug(boolean z) {
        openDebug = z;
    }
}
