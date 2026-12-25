package com.android.systemui.media.muteawait;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaMuteAwaitLogger {
    private final LogBuffer buffer;

    public MediaMuteAwaitLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logMutedDeviceAdded(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaMuteAwaitLogger$$ExternalSyntheticLambda0 mediaMuteAwaitLogger$$ExternalSyntheticLambda0 = new MediaMuteAwaitLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaMuteAwait", logLevel, mediaMuteAwaitLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMutedDeviceRemoved(String str, String str2, boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaMuteAwaitLogger$$ExternalSyntheticLambda0 mediaMuteAwaitLogger$$ExternalSyntheticLambda0 = new MediaMuteAwaitLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaMuteAwait", logLevel, mediaMuteAwaitLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }
}
