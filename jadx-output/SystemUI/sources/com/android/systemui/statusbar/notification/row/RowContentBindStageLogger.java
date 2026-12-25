package com.android.systemui.statusbar.notification.row;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotifInflaterLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RowContentBindStageLogger {
    private final LogBuffer buffer;

    public RowContentBindStageLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logAbortStageCancelledBind(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        RowContentBindStageLogger$$ExternalSyntheticLambda0 rowContentBindStageLogger$$ExternalSyntheticLambda0 = new RowContentBindStageLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("RowContentBindStage", logLevel, rowContentBindStageLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void logExecutingStage(NotificationEntry notificationEntry, RowContentBindParams rowContentBindParams) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        RowContentBindStageLogger$$ExternalSyntheticLambda0 rowContentBindStageLogger$$ExternalSyntheticLambda0 = new RowContentBindStageLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("RowContentBindStage", logLevel, rowContentBindStageLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(rowContentBindParams.toString());
        logBuffer.commit(logMessageObtain);
    }
}
