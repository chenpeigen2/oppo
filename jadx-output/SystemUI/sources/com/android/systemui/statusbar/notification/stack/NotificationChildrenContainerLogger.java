package com.android.systemui.statusbar.notification.stack;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationChildrenContainerLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotifChildrenContainer";
    private final LogBuffer notificationRenderBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationChildrenContainerLogger(LogBuffer logBuffer) {
        this.notificationRenderBuffer = logBuffer;
    }

    public final void addTransientRow(String str, String str2, int i) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationChildrenContainerLogger$$ExternalSyntheticLambda0 notificationChildrenContainerLogger$$ExternalSyntheticLambda0 = new NotificationChildrenContainerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationChildrenContainerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void removeTransientRow(String str, String str2) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationChildrenContainerLogger$$ExternalSyntheticLambda0 notificationChildrenContainerLogger$$ExternalSyntheticLambda0 = new NotificationChildrenContainerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationChildrenContainerLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }
}
