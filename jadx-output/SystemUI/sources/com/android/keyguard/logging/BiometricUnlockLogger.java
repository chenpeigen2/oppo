package com.android.keyguard.logging;

import android.hardware.biometrics.BiometricSourceType;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricUnlockLogger {
    private final LogBuffer logBuffer;

    public BiometricUnlockLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void d(String str) {
        log(str, LogLevel.DEBUG);
    }

    public final void deferringAuthenticationDueToSleep(int i, BiometricSourceType biometricSourceType, boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(biometricSourceType.name());
        logMessageObtain.setBool2(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void finishedGoingToSleepWithPendingAuth() {
        this.logBuffer.log("BiometricUnlockLogger", LogLevel.DEBUG, "onFinishedGoingToSleep with pendingAuthenticated != null", (Throwable) null);
    }

    public final void i(String str) {
        log(str, LogLevel.INFO);
    }

    public final void log(String str, LogLevel logLevel) {
        this.logBuffer.log("BiometricUnlockLogger", logLevel, str, (Throwable) null);
    }

    public final void logCalculateModeForFingerprintUnlockingAllowed(boolean z, boolean z2, boolean z3) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCalculateModeForFingerprintUnlockingNotAllowed(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setBool4(z4);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCalculateModeForPassiveAuthUnlockingAllowed(boolean z, boolean z2, boolean z3, boolean z4) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setBool4(z4);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCalculateModeForPassiveAuthUnlockingNotAllowed(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(z ? 1 : 0);
        logMessageObtain.setInt2(i);
        logMessageObtain.setBool1(z2);
        logMessageObtain.setBool2(z3);
        logMessageObtain.setBool3(z4);
        logMessageObtain.setBool4(z5);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStartWakeAndUnlock(int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUdfpsAttemptThresholdMet(int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BiometricUnlockLogger$$ExternalSyntheticLambda3 biometricUnlockLogger$$ExternalSyntheticLambda3 = new BiometricUnlockLogger$$ExternalSyntheticLambda3(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", logLevel, biometricUnlockLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
