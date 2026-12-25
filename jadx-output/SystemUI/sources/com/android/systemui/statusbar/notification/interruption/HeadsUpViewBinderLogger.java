package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotifInflaterLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpViewBinderLogger {
    private final LogBuffer buffer;

    public HeadsUpViewBinderLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void currentOngoingBindingAborted(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 headsUpViewBinderLogger$$ExternalSyntheticLambda0 = new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, headsUpViewBinderLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void entryBindStageParamsNullOnUnbind(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 headsUpViewBinderLogger$$ExternalSyntheticLambda0 = new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, headsUpViewBinderLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void entryBoundSuccessfully(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 headsUpViewBinderLogger$$ExternalSyntheticLambda0 = new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, headsUpViewBinderLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void entryContentViewMarkedFreeable(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 headsUpViewBinderLogger$$ExternalSyntheticLambda0 = new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, headsUpViewBinderLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final void entryUnbound(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 headsUpViewBinderLogger$$ExternalSyntheticLambda0 = new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, headsUpViewBinderLogger$$ExternalSyntheticLambda0, null);
        NotifInflaterLogger$$ExternalSyntheticOutline0.m(notificationEntry, logMessageObtain, logBuffer, logMessageObtain);
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final void startBindingHun(NotificationEntry notificationEntry, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 headsUpViewBinderLogger$$ExternalSyntheticLambda0 = new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, headsUpViewBinderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
