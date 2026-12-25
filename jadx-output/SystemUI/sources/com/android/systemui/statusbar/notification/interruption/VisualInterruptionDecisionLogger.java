package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotifInflaterLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VisualInterruptionDecisionLogger {
    private final LogBuffer buffer;

    public VisualInterruptionDecisionLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final boolean getSpew() {
        return false;
    }

    public final void logCooldownSetting(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 visualInterruptionDecisionLogger$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, visualInterruptionDecisionLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDecision(String str, NotificationEntry notificationEntry, VisualInterruptionDecisionProvider.Decision decision) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 visualInterruptionDecisionLogger$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, visualInterruptionDecisionLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(decision.getShouldInterrupt());
        logMessageObtain.setStr2(decision.getLogReason());
        logMessageObtain.setStr3(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logBuffer.commit(logMessageObtain);
    }

    public final void logFullScreenIntentDecision(NotificationEntry notificationEntry, VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecision, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = z ? LogLevel.WARNING : LogLevel.DEBUG;
        VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 visualInterruptionDecisionLogger$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, visualInterruptionDecisionLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(fullScreenIntentDecision.getShouldInterrupt());
        logMessageObtain.setBool2(fullScreenIntentDecision.getWouldInterruptWithoutDnd());
        logMessageObtain.setStr1(fullScreenIntentDecision.getLogReason());
        logMessageObtain.setStr2(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logBuffer.commit(logMessageObtain);
    }

    public final void logHeadsUpFeatureChanged(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 visualInterruptionDecisionLogger$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, visualInterruptionDecisionLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSilentSystemServerUpdateDuringHeadsUp(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 visualInterruptionDecisionLogger$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, visualInterruptionDecisionLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void logWillDismissAll() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 visualInterruptionDecisionLogger$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, visualInterruptionDecisionLogger$$ExternalSyntheticLambda0, null));
    }
}
