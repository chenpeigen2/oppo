package com.android.systemui.statusbar.policy;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SensitiveNotificationProtectionControllerLogger {
    private final LogBuffer buffer;

    public SensitiveNotificationProtectionControllerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logPrivacyReason(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 sensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SNPC", logLevel, sensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logProjectionStart(boolean z, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 sensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SNPC", logLevel, sensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logProjectionStop() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 sensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("SNPC", logLevel, sensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0, null));
    }
}
