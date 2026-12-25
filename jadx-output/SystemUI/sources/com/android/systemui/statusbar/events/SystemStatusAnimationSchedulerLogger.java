package com.android.systemui.statusbar.events;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SystemStatusAnimationSchedulerLogger {
    private final LogBuffer logBuffer;

    public SystemStatusAnimationSchedulerLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void logAnimationStateUpdate(SystemEventAnimationState systemEventAnimationState) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 = new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", logLevel, systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(systemEventAnimationState.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logHidePersistentDotCallbackInvoked() {
        this.logBuffer.log("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, "Hide persistent dot callback invoked", (Throwable) null);
    }

    public final void logIgnoreEvent(StatusEvent statusEvent) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 = new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", logLevel, systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(statusEvent.getClass().getSimpleName());
        logMessageObtain.setInt1(statusEvent.getPriority());
        logMessageObtain.setBool1(statusEvent.getForceVisible());
        logMessageObtain.setBool2(statusEvent.getShowAnimation());
        logBuffer.commit(logMessageObtain);
    }

    public final void logNotifyEvent(StatusEvent statusEvent) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 = new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", logLevel, systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(statusEvent.getClass().getSimpleName());
        logMessageObtain.setInt1(statusEvent.getPriority());
        logMessageObtain.setBool1(statusEvent.getForceVisible());
        logMessageObtain.setBool2(statusEvent.getShowAnimation());
        logBuffer.commit(logMessageObtain);
    }

    public final void logScheduleEvent(StatusEvent statusEvent) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 = new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", logLevel, systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(statusEvent.getClass().getSimpleName());
        logMessageObtain.setInt1(statusEvent.getPriority());
        logMessageObtain.setBool1(statusEvent.getForceVisible());
        logMessageObtain.setBool2(statusEvent.getShowAnimation());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTransitionToPersistentDotCallbackInvoked() {
        this.logBuffer.log("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, "Transition to persistent dot callback invoked", (Throwable) null);
    }

    public final void logUpdateEvent(StatusEvent statusEvent, SystemEventAnimationState systemEventAnimationState) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 = new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", logLevel, systemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(statusEvent.getClass().getSimpleName());
        logMessageObtain.setInt1(statusEvent.getPriority());
        logMessageObtain.setBool1(statusEvent.getForceVisible());
        logMessageObtain.setBool2(statusEvent.getShowAnimation());
        logMessageObtain.setStr2(systemEventAnimationState.name());
        logBuffer.commit(logMessageObtain);
    }
}
