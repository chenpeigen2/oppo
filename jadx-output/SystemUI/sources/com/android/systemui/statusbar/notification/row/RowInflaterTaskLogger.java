package com.android.systemui.statusbar.notification.row;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotifInflaterLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RowInflaterTaskLogger {
    private final LogBuffer buffer;

    public RowInflaterTaskLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logCreatedRow(NotificationEntry notificationEntry, long j) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        RowInflaterTaskLogger$$ExternalSyntheticLambda0 rowInflaterTaskLogger$$ExternalSyntheticLambda0 = new RowInflaterTaskLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("RowInflaterTask", logLevel, rowInflaterTaskLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInflateFinish(NotificationEntry notificationEntry, long j, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        RowInflaterTaskLogger$$ExternalSyntheticLambda0 rowInflaterTaskLogger$$ExternalSyntheticLambda0 = new RowInflaterTaskLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("RowInflaterTask", logLevel, rowInflaterTaskLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setLong1(j);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInflateStart(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        RowInflaterTaskLogger$$ExternalSyntheticLambda0 rowInflaterTaskLogger$$ExternalSyntheticLambda0 = new RowInflaterTaskLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("RowInflaterTask", logLevel, rowInflaterTaskLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }
}
