package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpCoordinatorLogger {
    private final LogBuffer buffer;
    public final boolean verbose;

    public HeadsUpCoordinatorLogger(LogBuffer logBuffer, boolean z) {
        this.buffer = logBuffer;
        this.verbose = z;
    }

    public final void logEntryDisqualifiedFromFullScreen(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logEntryUpdatedByRanking(String str, boolean z, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr2(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEntryUpdatedToFullScreen(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logEvaluatingGroup(String str, int i, int i2) {
        if (this.verbose) {
            LogBuffer logBuffer = this.buffer;
            LogLevel logLevel = LogLevel.VERBOSE;
            HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(9);
            LogBuffer.Companion.getClass();
            if (LogBuffer.isLogBufferDisabled) {
                return;
            }
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(str);
            logMessageObtain.setInt1(i);
            logMessageObtain.setInt2(i2);
            logBuffer.commit(logMessageObtain);
        }
    }

    public final void logEvaluatingGroups(int i) {
        if (this.verbose) {
            LogBuffer logBuffer = this.buffer;
            LogLevel logLevel = LogLevel.VERBOSE;
            HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(2);
            LogBuffer.Companion.getClass();
            if (LogBuffer.isLogBufferDisabled) {
                return;
            }
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            logBuffer.commit(logMessageObtain);
        }
    }

    public final void logHidePromotedNotificationHeadsUp(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNotifEntryMismatch(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logPostedEntryWillEvaluate(HeadsUpCoordinator.PostedEntry postedEntry, String str) {
        if (this.verbose) {
            LogBuffer logBuffer = this.buffer;
            LogLevel logLevel = LogLevel.VERBOSE;
            HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(10);
            LogBuffer.Companion.getClass();
            if (LogBuffer.isLogBufferDisabled) {
                return;
            }
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(postedEntry.getKey());
            logMessageObtain.setStr2(str);
            logMessageObtain.setBool1(postedEntry.getShouldHeadsUpEver());
            logMessageObtain.setBool2(postedEntry.getShouldHeadsUpAgain());
            logBuffer.commit(logMessageObtain);
        }
    }

    public final void logPostedEntryWillNotEvaluate(HeadsUpCoordinator.PostedEntry postedEntry, String str) {
        if (this.verbose) {
            LogBuffer logBuffer = this.buffer;
            LogLevel logLevel = LogLevel.VERBOSE;
            HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(6);
            LogBuffer.Companion.getClass();
            if (LogBuffer.isLogBufferDisabled) {
                return;
            }
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(postedEntry.getKey());
            logMessageObtain.setStr2(str);
            logBuffer.commit(logMessageObtain);
        }
    }

    public final void logPromotedNotificationForHeadsUpNotFound(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logShowPromotedNotificationHeadsUp(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSummaryMarkedInterrupted(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 headsUpCoordinatorLogger$$ExternalSyntheticLambda0 = new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", logLevel, headsUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public HeadsUpCoordinatorLogger(LogBuffer logBuffer) {
        this(logBuffer, false);
    }
}
