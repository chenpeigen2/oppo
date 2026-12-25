package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GutsCoordinatorLogger {
    private final LogBuffer buffer;

    public GutsCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logGutsClosed(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        GutsCoordinatorLogger$$ExternalSyntheticLambda0 gutsCoordinatorLogger$$ExternalSyntheticLambda0 = new GutsCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GutsCoordinator", logLevel, gutsCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logGutsOpened(String str, NotificationGuts notificationGuts) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        boolean z = false;
        GutsCoordinatorLogger$$ExternalSyntheticLambda0 gutsCoordinatorLogger$$ExternalSyntheticLambda0 = new GutsCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("GutsCoordinator", logLevel, gutsCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(Reflection.getOrCreateKotlinClass(notificationGuts.getGutsContent().getClass()).getSimpleName());
        NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
        if (gutsContent != null && gutsContent.isLeavebehind()) {
            z = true;
        }
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
