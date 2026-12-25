package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotifInflaterLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PreparationCoordinatorLogger {
    private final LogBuffer buffer;

    public PreparationCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logBypassingGroupInflateWait(GroupEntry groupEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(groupEntry));
        logBuffer.commit(logMessageObtain);
    }

    public final void logDelayingGroupRelease(GroupEntry groupEntry, NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(groupEntry));
        logMessageObtain.setStr2(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logBuffer.commit(logMessageObtain);
    }

    public final void logDoneWaitingForGroupInflation(GroupEntry groupEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(groupEntry));
        logBuffer.commit(logMessageObtain);
    }

    public final void logFreeNotifViews(NotificationEntry notificationEntry, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logGroupInflationTookTooLong(GroupEntry groupEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(groupEntry));
        logBuffer.commit(logMessageObtain);
    }

    public final void logInflationAborted(NotificationEntry notificationEntry, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNotifInflated(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        PreparationCoordinatorLogger$$ExternalSyntheticLambda0 preparationCoordinatorLogger$$ExternalSyntheticLambda0 = new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", logLevel, preparationCoordinatorLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }
}
