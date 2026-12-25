package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaDeviceLog";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaDeviceLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logBroadcastEvent(String str, int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBroadcastMetadataChanged(int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceName(MediaDevice mediaDevice, MediaController mediaController, CharSequence charSequence, CharSequence charSequence2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1("device " + mediaDevice + ", controller: " + mediaController);
        logMessageObtain.setStr2(charSequence != null ? charSequence.toString() : null);
        logMessageObtain.setStr3(charSequence2 != null ? charSequence2.toString() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logLocalDevice(MediaDeviceData mediaDeviceData, MediaDeviceData mediaDeviceData2, MediaDeviceData mediaDeviceData3) {
        CharSequence name;
        CharSequence name2;
        CharSequence name3;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        String string = null;
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1((mediaDeviceData == null || (name3 = mediaDeviceData.getName()) == null) ? null : name3.toString());
        logMessageObtain.setStr2((mediaDeviceData2 == null || (name2 = mediaDeviceData2.getName()) == null) ? null : name2.toString());
        if (mediaDeviceData3 != null && (name = mediaDeviceData3.getName()) != null) {
            string = name.toString();
        }
        logMessageObtain.setStr3(string);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMediaNotificationEnteredDeviceManager(String str, CharSequence charSequence) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(charSequence));
        logBuffer.commit(logMessageObtain);
    }

    public final void logNewDeviceName(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRemoteDevice(CharSequence charSequence, MediaDeviceData mediaDeviceData) {
        CharSequence name;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        String string = null;
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(charSequence != null ? charSequence.toString() : null);
        if (mediaDeviceData != null && (name = mediaDeviceData.getName()) != null) {
            string = name.toString();
        }
        logMessageObtain.setStr2(string);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBroadcastEvent(String str, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaDeviceLogger$$ExternalSyntheticLambda0 mediaDeviceLogger$$ExternalSyntheticLambda0 = new MediaDeviceLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaDeviceLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
