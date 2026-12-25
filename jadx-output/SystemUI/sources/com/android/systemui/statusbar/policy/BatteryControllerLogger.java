package com.android.systemui.statusbar.policy;

import android.content.Intent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryControllerLogger {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BatteryControllerLog";
    private final LogBuffer logBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public BatteryControllerLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void logBatteryChangedIntent(Intent intent) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda0 batteryControllerLogger$$ExternalSyntheticLambda0 = new BatteryControllerLogger$$ExternalSyntheticLambda0();
        batteryControllerLogger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(intent.getIntExtra("level", -11));
        logMessageObtain.setInt2(intent.getIntExtra(SurfaceAnimValueHolder.PROPERTY_SCALE, -11));
        logBuffer.commit(logMessageObtain);
    }

    public final void logBatteryChangedSkipBecauseTest() {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null));
    }

    public final void logBatteryControllerInit(BatteryController batteryController, boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(System.identityHashCode(batteryController));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBatteryControllerInstance(BatteryController batteryController) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(System.identityHashCode(batteryController));
        logBuffer.commit(logMessageObtain);
    }

    public final void logBatteryLevelChangedCallback(int i, boolean z, boolean z2) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBatteryUnknownStateChangedCallback(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEnterTestMode() {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null));
    }

    public final void logExitTestMode() {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null));
    }

    public final void logIntentReceived(String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPowerSaveChangedCallback(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BatteryControllerLogger$$ExternalSyntheticLambda1 batteryControllerLogger$$ExternalSyntheticLambda1 = new BatteryControllerLogger$$ExternalSyntheticLambda1(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, batteryControllerLogger$$ExternalSyntheticLambda1, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
