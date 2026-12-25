package com.android.systemui.statusbar.notification.collection.coalescer;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GroupCoalescerLogger {
    private final LogBuffer buffer;

    public GroupCoalescerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logEarlyEmit(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        GroupCoalescerLogger$$ExternalSyntheticLambda0 groupCoalescerLogger$$ExternalSyntheticLambda0 = new GroupCoalescerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", logLevel, groupCoalescerLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logEmitBatch(String str, int i, long j) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        GroupCoalescerLogger$$ExternalSyntheticLambda0 groupCoalescerLogger$$ExternalSyntheticLambda0 = new GroupCoalescerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", logLevel, groupCoalescerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEventCoalesced(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        GroupCoalescerLogger$$ExternalSyntheticLambda0 groupCoalescerLogger$$ExternalSyntheticLambda0 = new GroupCoalescerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", logLevel, groupCoalescerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMaxBatchTimeout(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        GroupCoalescerLogger$$ExternalSyntheticLambda0 groupCoalescerLogger$$ExternalSyntheticLambda0 = new GroupCoalescerLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", logLevel, groupCoalescerLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logMissingRanking(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        GroupCoalescerLogger$$ExternalSyntheticLambda0 groupCoalescerLogger$$ExternalSyntheticLambda0 = new GroupCoalescerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", logLevel, groupCoalescerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }
}
