package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenMinimalismCoordinatorLogger {
    private final LogBuffer buffer;

    public LockScreenMinimalismCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logHunHasBeenSeen(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logShadeHidden() {
        this.buffer.log("LockScreenMinimalismCoordinator", LogLevel.DEBUG, "Shade no longer expanded.", (Throwable) null);
    }

    public final void logShadeVisible(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTopHeadsUpRow(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logTrackingUnseen(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenAdded(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenRemoved(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenUpdated(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 = new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", logLevel, lockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }
}
