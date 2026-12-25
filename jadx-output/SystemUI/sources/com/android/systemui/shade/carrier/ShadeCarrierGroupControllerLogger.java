package com.android.systemui.shade.carrier;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeCarrierGroupControllerLogger {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "SCGC";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ShadeCarrierGroupControllerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final void logHandleUpdateCarrierInfo(CarrierTextManager.CarrierTextCallbackInfo carrierTextCallbackInfo) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 = new ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(carrierTextCallbackInfo.carrierText));
        logMessageObtain.setBool1(carrierTextCallbackInfo.anySimReady);
        logMessageObtain.setBool2(carrierTextCallbackInfo.airplaneMode);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInvalidArrayLengths(int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 = new ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUsingNoSimView(CharSequence charSequence) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 = new ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(charSequence));
        logBuffer.commit(logMessageObtain);
    }

    public final void logUsingSatelliteText(CharSequence charSequence) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 = new ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(charSequence));
        logBuffer.commit(logMessageObtain);
    }

    public final void logUsingSimViews() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 = new ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, shadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0, null));
    }
}
