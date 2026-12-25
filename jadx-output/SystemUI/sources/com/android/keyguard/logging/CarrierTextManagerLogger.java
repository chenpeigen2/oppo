package com.android.keyguard.logging;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CarrierTextManagerLogger {
    public static final Companion Companion = new Companion();
    private final LogBuffer buffer;
    private String location;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CarrierTextManagerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final String getLocation() {
        return this.location;
    }

    public final void logCallbackSentFromUpdate(CarrierTextManager.CarrierTextCallbackInfo carrierTextCallbackInfo) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(String.valueOf(carrierTextCallbackInfo.carrierText));
        logMessageObtain.setBool1(carrierTextCallbackInfo.anySimReady);
        logMessageObtain.setBool2(carrierTextCallbackInfo.airplaneMode);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMarqueStack(String str, String str2, String str3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setStr3(str3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNewSatelliteCarrierText(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSimStateChangedCallback(int i, int i2, int i3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setInt2(i3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStopListeningForSatelliteCarrierText(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, this.location, str, logBuffer, logMessageObtain);
    }

    public final void logUpdate(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(this.location);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateCarrierTextForReason(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        CarrierTextManagerLogger$$ExternalSyntheticLambda10 carrierTextManagerLogger$$ExternalSyntheticLambda10 = new CarrierTextManagerLogger$$ExternalSyntheticLambda10();
        carrierTextManagerLogger$$ExternalSyntheticLambda10.f$0 = i;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda10, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(this.location);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateFromStickyBroadcast(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logUpdateLoopStart(int i, int i2, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateWfcCheck() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null));
    }

    public final void logUsingSatelliteText(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        CarrierTextManagerLogger$$ExternalSyntheticLambda3 carrierTextManagerLogger$$ExternalSyntheticLambda3 = new CarrierTextManagerLogger$$ExternalSyntheticLambda3(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void setLocation(String str) {
        this.location = str;
    }
}
