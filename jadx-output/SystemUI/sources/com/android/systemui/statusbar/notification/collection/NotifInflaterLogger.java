package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import kotlin.ExceptionsKt__ExceptionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifInflaterLogger {
    private final LogBuffer buffer;

    public NotifInflaterLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logAbortInflationAbortedTask(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void logInflatedViews(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void logInflatingViews(NotificationEntry notificationEntry, NotifInflater.Params params) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(params.getReason());
        logBuffer.commit(logMessageObtain);
    }

    public final void logInflationException(NotificationEntry notificationEntry, InflationException inflationException) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(ExceptionsKt__ExceptionsKt.stackTraceToString(inflationException));
        logBuffer.commit(logMessageObtain);
    }

    public final void logRebindingViews(NotificationEntry notificationEntry, NotifInflater.Params params) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(params.getReason());
        logBuffer.commit(logMessageObtain);
    }

    public final void logReboundViews(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void logReleasingViews(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotifInflaterLogger$$ExternalSyntheticLambda1 notifInflaterLogger$$ExternalSyntheticLambda1 = new NotifInflaterLogger$$ExternalSyntheticLambda1(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", logLevel, notifInflaterLogger$$ExternalSyntheticLambda1, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }
}
