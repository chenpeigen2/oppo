package com.android.systemui.temporarydisplay.chipbar;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.temporarydisplay.TemporaryViewLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ChipbarLogger extends TemporaryViewLogger {
    public ChipbarLogger(LogBuffer logBuffer) {
        super(logBuffer, "ChipbarLog");
    }

    public final void logSwipeGestureError(String str, String str2) {
        LogBuffer buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        String tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getTag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        LogLevel logLevel = LogLevel.WARNING;
        ChipbarLogger$$ExternalSyntheticLambda0 chipbarLogger$$ExternalSyntheticLambda0 = new ChipbarLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.obtain(tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, logLevel, chipbarLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, logMessageObtain);
    }

    public final void logViewUpdate(String str, String str2, String str3) {
        LogBuffer buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        String tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getTag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        LogLevel logLevel = LogLevel.DEBUG;
        ChipbarLogger$$ExternalSyntheticLambda0 chipbarLogger$$ExternalSyntheticLambda0 = new ChipbarLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.obtain(tag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, logLevel, chipbarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setStr3(str3);
        buffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.commit(logMessageObtain);
    }
}
