package com.android.systemui.flashlight.shared.logger;

import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashlightLogger {
    private final LogBuffer buffer;

    public FlashlightLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void d(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        FlashlightLogger$$ExternalSyntheticLambda0 flashlightLogger$$ExternalSyntheticLambda0 = new FlashlightLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("Flashlight", logLevel, flashlightLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void dialogW(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        FlashlightLogger$$ExternalSyntheticLambda0 flashlightLogger$$ExternalSyntheticLambda0 = new FlashlightLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("Flashlight", logLevel, flashlightLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStateChanged(FlashlightModel flashlightModel) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        FlashlightLogger$$ExternalSyntheticLambda0 flashlightLogger$$ExternalSyntheticLambda0 = new FlashlightLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("Flashlight", logLevel, flashlightLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(flashlightModel.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void w(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        FlashlightLogger$$ExternalSyntheticLambda0 flashlightLogger$$ExternalSyntheticLambda0 = new FlashlightLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("Flashlight", logLevel, flashlightLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void wtf(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WTF;
        FlashlightLogger$$ExternalSyntheticLambda0 flashlightLogger$$ExternalSyntheticLambda0 = new FlashlightLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("Flashlight", logLevel, flashlightLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }
}
