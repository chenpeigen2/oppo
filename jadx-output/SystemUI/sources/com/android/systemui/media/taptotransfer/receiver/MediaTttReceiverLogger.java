package com.android.systemui.media.taptotransfer.receiver;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.taptotransfer.common.MediaTttLoggerUtils;
import com.android.systemui.temporarydisplay.TemporaryViewLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttReceiverLogger extends TemporaryViewLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaTttReceiver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaTttReceiverLogger(LogBuffer logBuffer) {
        super(logBuffer, TAG);
    }

    public final void logPackageNotFound(String str) {
        MediaTttLoggerUtils.INSTANCE.logPackageNotFound(getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), TAG, str);
    }

    public final void logRippleAnimationEnd(int i, String str) {
        LogBuffer buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        String tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getTag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttReceiverLogger$$ExternalSyntheticLambda0 mediaTttReceiverLogger$$ExternalSyntheticLambda0 = new MediaTttReceiverLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.obtain(tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, logLevel, mediaTttReceiverLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.commit(logMessageObtain);
    }

    public final void logRippleAnimationStart(int i, String str) {
        LogBuffer buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        String tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getTag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttReceiverLogger$$ExternalSyntheticLambda0 mediaTttReceiverLogger$$ExternalSyntheticLambda0 = new MediaTttReceiverLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.obtain(tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, logLevel, mediaTttReceiverLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.commit(logMessageObtain);
    }

    public final void logStateChange(String str, String str2, String str3) {
        MediaTttLoggerUtils.INSTANCE.logStateChange(getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), TAG, str, str2, str3);
    }
}
