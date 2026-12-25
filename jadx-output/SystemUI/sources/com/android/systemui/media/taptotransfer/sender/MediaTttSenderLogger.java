package com.android.systemui.media.taptotransfer.sender;

import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.taptotransfer.common.MediaTttLoggerUtils;
import java.util.Map;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttSenderLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaTttSender";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaTttSenderLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logInvalidStateTransitionError(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        MediaTttSenderLogger$$ExternalSyntheticLambda0 mediaTttSenderLogger$$ExternalSyntheticLambda0 = new MediaTttSenderLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaTttSenderLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logPackageNotFound(String str) {
        MediaTttLoggerUtils.INSTANCE.logPackageNotFound(this.buffer, TAG, str);
    }

    public final void logRemovalBypass(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttSenderLogger$$ExternalSyntheticLambda0 mediaTttSenderLogger$$ExternalSyntheticLambda0 = new MediaTttSenderLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaTttSenderLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logStateChange(String str, String str2, String str3) {
        MediaTttLoggerUtils.INSTANCE.logStateChange(this.buffer, TAG, str, str2, str3);
    }

    public final void logStateChangeError(int i) {
        MediaTttLoggerUtils.INSTANCE.logStateChangeError(this.buffer, TAG, i);
    }

    public final void logStateMap(Map<String, ? extends Pair<InstanceId, ? extends ChipStateSender>> map) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttSenderLogger$$ExternalSyntheticLambda0 mediaTttSenderLogger$$ExternalSyntheticLambda0 = new MediaTttSenderLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaTttSenderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(map.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logStateMapRemoval(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttSenderLogger$$ExternalSyntheticLambda0 mediaTttSenderLogger$$ExternalSyntheticLambda0 = new MediaTttSenderLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, mediaTttSenderLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }
}
