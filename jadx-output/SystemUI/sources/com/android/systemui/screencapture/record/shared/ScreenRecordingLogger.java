package com.android.systemui.screencapture.record.shared;

import android.util.Size;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration;
import com.android.systemui.screencapture.record.camera.shared.model.CameraState;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingLogger {
    private final LogBuffer logBuffer;

    public ScreenRecordingLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void cameraBackgroundChanged(int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Integer.toHexString(i));
        logBuffer.commit(logMessageObtain);
    }

    public final void cameraConnectedChanged(boolean z, boolean z2) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void cameraStateChanged(CameraState cameraState) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(cameraState.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void cameraSurfaceReady(Integer num, Size size) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(num != null ? num.intValue() : -1);
        logMessageObtain.setStr1(size.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void cameraTapped(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void prepareCameraStream(String str, int i, StreamConfiguration streamConfiguration) {
        String string;
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        String str2 = "null";
        if (str == null) {
            str = "null";
        }
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        if (streamConfiguration != null && (string = streamConfiguration.toString()) != null) {
            str2 = string;
        }
        logMessageObtain.setStr2(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void startCameraStream(Integer num, Size size) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(num != null ? num.intValue() : -1);
        logMessageObtain.setStr1(size.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void startScreenRecording(ScreenRecordingParameters screenRecordingParameters) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        MediaProjectionCaptureTarget captureTarget = screenRecordingParameters.getCaptureTarget();
        logMessageObtain.setInt1(captureTarget != null ? captureTarget.getTaskId() : -1);
        logMessageObtain.setStr1(screenRecordingParameters.getAudioSource().name());
        logMessageObtain.setInt2(screenRecordingParameters.getDisplayId());
        logMessageObtain.setBool1(screenRecordingParameters.getShouldShowTaps());
        logBuffer.commit(logMessageObtain);
    }

    /* renamed from: startingScreenRecording-HG0u8IE, reason: not valid java name */
    public final void m6604startingScreenRecordingHG0u8IE(ScreenRecordingParameters screenRecordingParameters, long j) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        MediaProjectionCaptureTarget captureTarget = screenRecordingParameters.getCaptureTarget();
        logMessageObtain.setInt1(captureTarget != null ? captureTarget.getTaskId() : -1);
        logMessageObtain.setStr1(screenRecordingParameters.getAudioSource().name());
        logMessageObtain.setInt2(screenRecordingParameters.getDisplayId());
        logMessageObtain.setBool1(screenRecordingParameters.getShouldShowTaps());
        logMessageObtain.setLong1(Duration.m11083getInWholeMillisecondsimpl(j));
        logBuffer.commit(logMessageObtain);
    }

    public final void stopCameraStream() {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null));
    }

    public final void stopScreenRecording(int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ScreenRecordingLogger$$ExternalSyntheticLambda0 screenRecordingLogger$$ExternalSyntheticLambda0 = new ScreenRecordingLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ScreenRecording", logLevel, screenRecordingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
