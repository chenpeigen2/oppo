package com.android.systemui.statusbar.notification;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationClickerLogger {
    private final LogBuffer buffer;

    public NotificationClickerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logChildrenExpanded(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationClickerLogger$$ExternalSyntheticLambda0 notificationClickerLogger$$ExternalSyntheticLambda0 = new NotificationClickerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationClicker", logLevel, notificationClickerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logGutsExposed(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationClickerLogger$$ExternalSyntheticLambda0 notificationClickerLogger$$ExternalSyntheticLambda0 = new NotificationClickerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationClicker", logLevel, notificationClickerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMenuVisible(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationClickerLogger$$ExternalSyntheticLambda0 notificationClickerLogger$$ExternalSyntheticLambda0 = new NotificationClickerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationClicker", logLevel, notificationClickerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnClick(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationClickerLogger$$ExternalSyntheticLambda0 notificationClickerLogger$$ExternalSyntheticLambda0 = new NotificationClickerLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationClicker", logLevel, notificationClickerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logParentMenuVisible(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationClickerLogger$$ExternalSyntheticLambda0 notificationClickerLogger$$ExternalSyntheticLambda0 = new NotificationClickerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationClicker", logLevel, notificationClickerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }
}
