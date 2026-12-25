package com.android.systemui.screenrecord;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RecordingControllerLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "RecordingController";
    private final LogBuffer logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RecordingControllerLogger(LogBuffer logBuffer) {
        this.logger = logBuffer;
    }

    public final void logCountdownCancelErrorNoTimer() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.ERROR;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logCountdownCancelled() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logIntentMissingState() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.ERROR;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logIntentStateUpdated(boolean z) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPendingIntentCancelled(Exception exc) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.ERROR;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, exc));
    }

    public final void logRecordingStopError(Exception exc) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, exc));
    }

    public final void logRecordingStopErrorNoStopIntent() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.ERROR;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logRecordingStopped() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logSentStartIntent() {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logStateUpdated(boolean z) {
        LogBuffer logBuffer = this.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        RecordingControllerLogger$$ExternalSyntheticLambda0 recordingControllerLogger$$ExternalSyntheticLambda0 = new RecordingControllerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, recordingControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
