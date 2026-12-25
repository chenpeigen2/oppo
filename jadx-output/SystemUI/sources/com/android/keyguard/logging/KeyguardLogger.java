package com.android.keyguard.logging;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthRippleController;
import com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController;
import com.android.systemui.keyguard.data.model.OcclusionEventModel;
import com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardLogger {
    private final LogBuffer buffer;

    public KeyguardLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void delayShowingTrustAgentError(CharSequence charSequence, boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardLog", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setStr1(charSequence.toString());
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final String getKeyguardSwitchIndicationNonSensitiveLog(int i, String str) {
        return i == 3 ? CursorUtil$$ExternalSyntheticOutline0.m("type=", KeyguardIndicationRotateTextViewController.indicationTypeToString(i), " message=", str) : "type=".concat(KeyguardIndicationRotateTextViewController.indicationTypeToString(i));
    }

    public final void log(String str, LogLevel logLevel, String str2, Object obj) {
        LogBuffer logBuffer = this.buffer;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setStr1(str2);
        logMessageObtain.setStr2(obj.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logBiometricMessage(String str, Integer num, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardLog", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(num));
        logMessageObtain.setStr3(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDropFaceMessage(CharSequence charSequence, CharSequence charSequence2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setStr1(charSequence.toString());
        logMessageObtain.setStr2(charSequence2 != null ? charSequence2.toString() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logKeyguardSwitchIndication(int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda3 keyguardLogger$$ExternalSyntheticLambda3 = new KeyguardLogger$$ExternalSyntheticLambda3();
        keyguardLogger$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda3, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOcclusionStateChange(OcclusionEventModel occlusionEventModel, ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel, ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardOcclusion", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setStr1(occlusionEventModel.toString());
        logMessageObtain.setStr2(showWhenLockedActivityInfoModel.toString());
        logMessageObtain.setStr3(showWhenLockedActivityInfoModel2.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logRefreshBatteryInfo(int i, boolean z, boolean z2, boolean z3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateBatteryIndication(String str, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logUpdateDeviceEntryIndication(boolean z, boolean z2, boolean z3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateLockScreenUserLockedMsg(int i, boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void notShowingUnlockRipple(boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AuthRippleController.TAG, logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void showingUnlockRippleAt(int i, int i2, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardLogger$$ExternalSyntheticLambda4 keyguardLogger$$ExternalSyntheticLambda4 = new KeyguardLogger$$ExternalSyntheticLambda4(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AuthRippleController.TAG, logLevel, keyguardLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void log(String str, LogLevel logLevel, String str2, Throwable th) {
        this.buffer.log(str, logLevel, str2, th);
    }

    public final void log(String str, LogLevel logLevel, String str2) {
        log(str, logLevel, str2, (Throwable) null);
    }

    public final void logBiometricMessage(String str, Integer num) {
        logBiometricMessage(str, num, null);
    }

    public final void logBiometricMessage(String str) {
        logBiometricMessage(str, null, null);
    }
}
