package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.PlaybackState;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaTimeoutLogger {
    private final LogBuffer buffer;

    public MediaTimeoutLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logCancelIgnored(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDelayedUpdate(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMigrateListener(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPlaybackState(String str, PlaybackState playbackState) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(playbackState != null ? playbackState.toString() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logReuseListener(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logScheduleTimeout(String str, boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSessionDestroyed(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStateCallback(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        MediaTimeoutLogger$$ExternalSyntheticLambda3 mediaTimeoutLogger$$ExternalSyntheticLambda3 = new MediaTimeoutLogger$$ExternalSyntheticLambda3();
        mediaTimeoutLogger$$ExternalSyntheticLambda3.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTimeout(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTimeoutCancelled(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logUpdateListener(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTimeoutLogger$$ExternalSyntheticLambda0 mediaTimeoutLogger$$ExternalSyntheticLambda0 = new MediaTimeoutLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", logLevel, mediaTimeoutLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }
}
