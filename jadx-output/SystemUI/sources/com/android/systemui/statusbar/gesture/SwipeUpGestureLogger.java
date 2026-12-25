package com.android.systemui.statusbar.gesture;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SwipeUpGestureLogger {
    private final LogBuffer buffer;

    public SwipeUpGestureLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logGestureDetected(String str, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        SwipeUpGestureLogger$$ExternalSyntheticLambda0 swipeUpGestureLogger$$ExternalSyntheticLambda0 = new SwipeUpGestureLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, swipeUpGestureLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logGestureDetectionEndedWithoutTriggering(String str, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SwipeUpGestureLogger$$ExternalSyntheticLambda0 swipeUpGestureLogger$$ExternalSyntheticLambda0 = new SwipeUpGestureLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, swipeUpGestureLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logGestureDetectionStarted(String str, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SwipeUpGestureLogger$$ExternalSyntheticLambda0 swipeUpGestureLogger$$ExternalSyntheticLambda0 = new SwipeUpGestureLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, swipeUpGestureLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInputListeningStarted(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        SwipeUpGestureLogger$$ExternalSyntheticLambda0 swipeUpGestureLogger$$ExternalSyntheticLambda0 = new SwipeUpGestureLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(str, logLevel, swipeUpGestureLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logInputListeningStopped(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        SwipeUpGestureLogger$$ExternalSyntheticLambda0 swipeUpGestureLogger$$ExternalSyntheticLambda0 = new SwipeUpGestureLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(str, logLevel, swipeUpGestureLogger$$ExternalSyntheticLambda0, null));
    }
}
