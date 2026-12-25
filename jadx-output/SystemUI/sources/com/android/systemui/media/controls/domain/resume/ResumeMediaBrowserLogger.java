package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ResumeMediaBrowserLogger {
    private final LogBuffer buffer;

    public ResumeMediaBrowserLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logConnection(ComponentName componentName, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ResumeMediaBrowserLogger$$ExternalSyntheticLambda0 resumeMediaBrowserLogger$$ExternalSyntheticLambda0 = new ResumeMediaBrowserLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaBrowser", logLevel, resumeMediaBrowserLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(componentName.toShortString());
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDisconnect(ComponentName componentName) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ResumeMediaBrowserLogger$$ExternalSyntheticLambda0 resumeMediaBrowserLogger$$ExternalSyntheticLambda0 = new ResumeMediaBrowserLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaBrowser", logLevel, resumeMediaBrowserLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(componentName.toShortString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSessionDestroyed(boolean z, ComponentName componentName) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ResumeMediaBrowserLogger$$ExternalSyntheticLambda0 resumeMediaBrowserLogger$$ExternalSyntheticLambda0 = new ResumeMediaBrowserLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaBrowser", logLevel, resumeMediaBrowserLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(componentName.toShortString());
        logBuffer.commit(logMessageObtain);
    }
}
