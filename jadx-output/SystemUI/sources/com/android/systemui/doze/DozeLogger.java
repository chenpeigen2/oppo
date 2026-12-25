package com.android.systemui.doze;

import android.view.Display;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DozeLogger {
    private final LogBuffer buffer;

    public DozeLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void log(String str) {
        this.buffer.log("DozeLog", LogLevel.DEBUG, str, (Throwable) null);
    }

    public final void logAlwaysOnSuppressed(DozeMachine.State state, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(state.name());
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logAlwaysOnSuppressedChange(boolean z, DozeMachine.State state) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(state.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logDisplayStateChanged(int i, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(15);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(Display.stateToString(i));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDisplayStateDelayedByUdfps(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(26);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(Display.stateToString(i));
        logBuffer.commit(logMessageObtain);
    }

    public final void logDozeScreenBrightness(float f, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(22);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setDouble1(f);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDozeStateChanged(DozeMachine.State state) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(state.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logDozing(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDozingChanged(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEmergencyCall() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null));
    }

    public final void logFingerprintScreenOffPulseEvent(FingerprintAuthenticationStatus fingerprintAuthenticationStatus, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(fingerprintAuthenticationStatus.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logFling(boolean z, boolean z2, boolean z3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool4(z3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logImmediatelyEndDoze(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logKeyguardBouncerChanged(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(27);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logKeyguardVisibilityChange(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(23);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMissedTick(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNotificationPulse() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null));
    }

    public final void logPendingUnscheduleTimeTick(boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPickupWakeup(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(25);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPostureChanged(int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPowerSaveChanged(boolean z, DozeMachine.State state) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(state.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logProximityResult(int i, long j, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setLong1(j);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPulseDropped(String str, DozeMachine.State state) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(state != null ? state.name() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPulseEvent(String str, boolean z, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr2(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPulseFinish() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null));
    }

    public final void logPulseStart(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(20);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPulseTouchDisabledByProx(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(19);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logScreenOff(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logScreenOn(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(29);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSensorEventDropped(int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSensorRegisterAttempt(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(16);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logSensorTriggered(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(24);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSensorUnregisterAttempt(String str, boolean z, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr2(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetAodDimmingScrim(float f) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setDouble1(f);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetIgnoreTouchWhilePulsing(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(18);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSkipSensorRegistration(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(17);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStateChangedSent(DozeMachine.State state) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(state.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTimeTickIgnored(DozeMachine.State state) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(state.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTimeTickScheduled(long j, long j2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(14);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setLong1(j);
        logMessageObtain.setLong2(j2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUltrasonicScreenOffPulseEvent(FingerprintAuthenticationStatus fingerprintAuthenticationStatus) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(fingerprintAuthenticationStatus.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logWakeDisplay(int i, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(28);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSensorUnregisterAttempt(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda1 dozeLogger$$ExternalSyntheticLambda1 = new DozeLogger$$ExternalSyntheticLambda1(21);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda1, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logPulseDropped(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        DozeLogger$$ExternalSyntheticLambda3 dozeLogger$$ExternalSyntheticLambda3 = new DozeLogger$$ExternalSyntheticLambda3(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, dozeLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }
}
