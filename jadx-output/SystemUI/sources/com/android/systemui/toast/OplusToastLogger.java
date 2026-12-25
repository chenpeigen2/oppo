package com.android.systemui.toast;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusToastLogger {
    private final LogBuffer buffer;

    public OplusToastLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logOnHideToast(String str, String str2) {
        LogLevel logLevel = LogLevel.DEBUG;
        OplusToastLogger$$ExternalSyntheticLambda0 oplusToastLogger$$ExternalSyntheticLambda0 = new OplusToastLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.buffer;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("OplusToastLog", logLevel, oplusToastLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logOnShowToast(int i, String str, String str2, String str3) {
        LogLevel logLevel = LogLevel.DEBUG;
        OplusToastLogger$$ExternalSyntheticLambda0 oplusToastLogger$$ExternalSyntheticLambda0 = new OplusToastLogger$$ExternalSyntheticLambda0(0);
        LogBuffer logBuffer = this.buffer;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("OplusToastLog", logLevel, oplusToastLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setStr3(str3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOrientationChange(String str, boolean z) {
        LogLevel logLevel = LogLevel.DEBUG;
        OplusToastLogger$$ExternalSyntheticLambda0 oplusToastLogger$$ExternalSyntheticLambda0 = new OplusToastLogger$$ExternalSyntheticLambda0(2);
        LogBuffer logBuffer = this.buffer;
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("OplusToastLog", logLevel, oplusToastLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }
}
