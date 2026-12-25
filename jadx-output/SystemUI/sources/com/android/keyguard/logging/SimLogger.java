package com.android.keyguard.logging;

import android.content.Intent;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SimLogger {
    private final LogBuffer logBuffer;

    public SimLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void d(String str) {
        log(str, LogLevel.DEBUG);
    }

    public final void e(String str) {
        log(str, LogLevel.ERROR);
    }

    public final void log(String str, LogLevel logLevel) {
        this.logBuffer.log("SimLog", logLevel, str, (Throwable) null);
    }

    public final void logInvalidSubId(int i, int i2) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logServiceProvidersUpdated(Intent intent) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1));
        logMessageObtain.setStr1(intent.getStringExtra("android.telephony.extra.SPN"));
        logMessageObtain.setStr2(intent.getStringExtra("android.telephony.extra.PLMN"));
        logBuffer.commit(logMessageObtain);
    }

    public final void logServiceStateChange(int i, ServiceState serviceState) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(String.valueOf(serviceState));
        logBuffer.commit(logMessageObtain);
    }

    public final void logServiceStateIntent(String str, ServiceState serviceState, int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(serviceState));
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSimState(int i, int i2, String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSimStateFromIntent(String str, String str2, int i, int i2) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSimUnlocked(int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSubInfo(SubscriptionInfo subscriptionInfo) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SimLogger$$ExternalSyntheticLambda0 simLogger$$ExternalSyntheticLambda0 = new SimLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", logLevel, simLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(subscriptionInfo));
        logBuffer.commit(logMessageObtain);
    }

    public final void v(String str) {
        log(str, LogLevel.VERBOSE);
    }

    public final void w(String str) {
        log(str, LogLevel.WARNING);
    }
}
