package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BiometricMessageDeferralLogger {
    private final LogBuffer logBuffer;
    private final String tag;

    public BiometricMessageDeferralLogger(LogBuffer logBuffer, String str) {
        this.logBuffer = logBuffer;
        this.tag = str;
    }

    public final void logFrameIgnored(int i) {
        LogBuffer logBuffer = this.logBuffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricMessageDeferralLogger$$ExternalSyntheticLambda1 biometricMessageDeferralLogger$$ExternalSyntheticLambda1 = new BiometricMessageDeferralLogger$$ExternalSyntheticLambda1(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, biometricMessageDeferralLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logFrameProcessed(int i, int i2, String str) {
        LogBuffer logBuffer = this.logBuffer;
        String str2 = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricMessageDeferralLogger$$ExternalSyntheticLambda1 biometricMessageDeferralLogger$$ExternalSyntheticLambda1 = new BiometricMessageDeferralLogger$$ExternalSyntheticLambda1(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str2, logLevel, biometricMessageDeferralLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateMessage(int i, String str) {
        LogBuffer logBuffer = this.logBuffer;
        String str2 = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricMessageDeferralLogger$$ExternalSyntheticLambda1 biometricMessageDeferralLogger$$ExternalSyntheticLambda1 = new BiometricMessageDeferralLogger$$ExternalSyntheticLambda1(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str2, logLevel, biometricMessageDeferralLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void reset() {
        this.logBuffer.log(this.tag, LogLevel.DEBUG, "reset", (Throwable) null);
    }
}
