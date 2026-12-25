package com.android.systemui.util.wakelock;

import android.os.PowerManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WakeLockLogger {
    private final LogBuffer buffer;

    public WakeLockLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logAcquire(PowerManager.WakeLock wakeLock, String str, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        WakeLockLogger$$ExternalSyntheticLambda0 wakeLockLogger$$ExternalSyntheticLambda0 = new WakeLockLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("WakeLock", logLevel, wakeLockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(wakeLock.getTag());
        logMessageObtain.setStr2(str);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRelease(PowerManager.WakeLock wakeLock, String str, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        WakeLockLogger$$ExternalSyntheticLambda0 wakeLockLogger$$ExternalSyntheticLambda0 = new WakeLockLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("WakeLock", logLevel, wakeLockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(wakeLock.getTag());
        logMessageObtain.setStr2(str);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
