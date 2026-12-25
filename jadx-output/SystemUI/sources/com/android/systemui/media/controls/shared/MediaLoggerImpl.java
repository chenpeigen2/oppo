package com.android.systemui.media.controls.shared;

import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaLoggerImpl implements MediaLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaLog";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaLoggerImpl(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logCreateFailed(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logDuplicateMediaNotification(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logLoadingMediaDataCanceled(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logMedia3UnsupportedCommand(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMediaCarouselSize(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logMediaLoaded(InstanceId instanceId, boolean z, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(instanceId.toString());
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logMediaNotificationEnteredPipeline(String str, CharSequence charSequence) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(charSequence));
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logMediaNotificationExitedPipeline(String str, CharSequence charSequence) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(charSequence));
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logMediaRemoved(InstanceId instanceId, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(instanceId.toString());
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.media.controls.shared.MediaLogger
    public void logReleaseFailed(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLoggerImpl$$ExternalSyntheticLambda0 mediaLoggerImpl$$ExternalSyntheticLambda0 = new MediaLoggerImpl$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaLoggerImpl$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }
}
