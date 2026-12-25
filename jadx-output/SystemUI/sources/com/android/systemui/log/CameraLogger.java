package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CameraLog";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CameraLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logCameraAccessException() {
        this.buffer.log(TAG, LogLevel.DEBUG, "Cameraserver isn't available", (Throwable) null);
    }
}
