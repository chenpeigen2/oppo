package com.android.systemui.statusbar.pipeline.shared;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LoggerHelper {
    public static final LoggerHelper INSTANCE = new LoggerHelper();

    public final void logOnCapabilitiesChanged(LogBuffer logBuffer, String str, Network network, NetworkCapabilities networkCapabilities, boolean z) {
        LogLevel logLevel = LogLevel.INFO;
        LoggerHelper$$ExternalSyntheticLambda0 loggerHelper$$ExternalSyntheticLambda0 = new LoggerHelper$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, loggerHelper$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setInt1(network.getNetId());
        logMessageObtain.setStr1(networkCapabilities.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnLost(LogBuffer logBuffer, String str, Network network, boolean z) {
        LogLevel logLevel = LogLevel.INFO;
        LoggerHelper$$ExternalSyntheticLambda0 loggerHelper$$ExternalSyntheticLambda0 = new LoggerHelper$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, loggerHelper$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(network.getNetId());
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
