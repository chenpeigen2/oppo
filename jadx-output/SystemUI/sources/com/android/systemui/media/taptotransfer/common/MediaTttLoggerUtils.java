package com.android.systemui.media.taptotransfer.common;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttLoggerUtils {
    public static final MediaTttLoggerUtils INSTANCE = new MediaTttLoggerUtils();

    public final void logPackageNotFound(LogBuffer logBuffer, String str, String str2) {
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttLoggerUtils$$ExternalSyntheticLambda0 mediaTttLoggerUtils$$ExternalSyntheticLambda0 = new MediaTttLoggerUtils$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, mediaTttLoggerUtils$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStateChange(LogBuffer logBuffer, String str, String str2, String str3, String str4) {
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttLoggerUtils$$ExternalSyntheticLambda0 mediaTttLoggerUtils$$ExternalSyntheticLambda0 = new MediaTttLoggerUtils$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, mediaTttLoggerUtils$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str2);
        logMessageObtain.setStr2(str3);
        logMessageObtain.setStr3(str4);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStateChangeError(LogBuffer logBuffer, String str, int i) {
        LogLevel logLevel = LogLevel.ERROR;
        MediaTttLoggerUtils$$ExternalSyntheticLambda0 mediaTttLoggerUtils$$ExternalSyntheticLambda0 = new MediaTttLoggerUtils$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, mediaTttLoggerUtils$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
