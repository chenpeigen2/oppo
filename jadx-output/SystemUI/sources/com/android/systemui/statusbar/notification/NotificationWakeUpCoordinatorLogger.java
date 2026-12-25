package com.android.systemui.statusbar.notification;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationWakeUpCoordinatorLogger {
    private final LogBuffer buffer;
    public boolean lastOnDozeAmountChangedLogWasFractional;
    public boolean lastSetDozeAmountLogInputWasFractional;
    private Float lastSetHardOverride;
    public boolean lastSetHideAmountLogWasFractional;
    public boolean lastSetVisibilityAmountLogWasFractional;
    public int lastSetDozeAmountLogState = -1;
    public float lastSetHideAmount = -1.0f;

    public NotificationWakeUpCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logMaybeClearHardDozeAmountOverrideHidingNotifs(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("willRemove=", " onKeyguard=", " dozing=", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" bypass=", " animating=", sbM, z3, z4);
        sbM.append(z6);
        sbM.append(" idleOnCommunal=");
        sbM.append(z5);
        logMessageObtain.setStr1(sbM.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnDozeAmountChanged(float f, float f2) {
        boolean z = (f == 1.0f || f == 0.0f) ? false : true;
        if (this.lastOnDozeAmountChangedLogWasFractional && z) {
            return;
        }
        this.lastOnDozeAmountChangedLogWasFractional = z;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logMessageObtain.setStr2(String.valueOf(f2));
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnPanelExpansionChanged(boolean z, boolean z2, float f, boolean z3, boolean z4) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setBool4(z4);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnStateChanged(int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetDozeAmountOverride(boolean z, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetHideAmount(float f) {
        if (this.lastSetHideAmount == f) {
            return;
        }
        this.lastSetHideAmount = f;
        boolean z = (f == 1.0f || f == 0.0f) ? false : true;
        if (this.lastSetHideAmountLogWasFractional && z) {
            return;
        }
        this.lastSetHideAmountLogWasFractional = z;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetVisibilityAmount(float f) {
        boolean z = (f == 1.0f || f == 0.0f) ? false : true;
        if (this.lastSetVisibilityAmountLogWasFractional && z) {
            return;
        }
        this.lastSetVisibilityAmountLogWasFractional = z;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetWakingUp(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUpdateDozeAmount(float f, Float f2, float f3, int i, boolean z) {
        boolean z2 = (f == 1.0f || f == 0.0f) ? false : true;
        if (z2 && this.lastSetDozeAmountLogInputWasFractional == z2 && this.lastSetDozeAmountLogState == i && Intrinsics.areEqual(this.lastSetHardOverride, f2)) {
            return;
        }
        this.lastSetDozeAmountLogInputWasFractional = z2;
        this.lastSetDozeAmountLogState = i;
        this.lastSetHardOverride = f2;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 = new NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NotificationWakeUpCoordinator", logLevel, notificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logMessageObtain.setStr1(String.valueOf(f2));
        logMessageObtain.setStr2(String.valueOf(f3));
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
