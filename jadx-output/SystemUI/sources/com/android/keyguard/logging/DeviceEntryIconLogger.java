package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceEntryIconLogger {
    private final LogBuffer logBuffer;

    public DeviceEntryIconLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void d(String str) {
        log(str, LogLevel.DEBUG);
    }

    public final void i(String str) {
        log(str, LogLevel.INFO);
    }

    public final void log(String str, LogLevel logLevel) {
        this.logBuffer.log("DeviceEntryIconLogger", logLevel, str, (Throwable) null);
    }

    public final void logDeviceEntryUdfpsTouchOverlayShouldHandleTouches(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DeviceEntryIconLogger$$ExternalSyntheticLambda0 deviceEntryIconLogger$$ExternalSyntheticLambda0 = new DeviceEntryIconLogger$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryUdfpsTouchOverlay", logLevel, deviceEntryIconLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z2);
        logMessageObtain.setBool2(z4);
        logMessageObtain.setBool3(z5);
        logMessageObtain.setBool4(z);
        logMessageObtain.setBool5(z3);
        logBuffer.commit(logMessageObtain);
    }
}
