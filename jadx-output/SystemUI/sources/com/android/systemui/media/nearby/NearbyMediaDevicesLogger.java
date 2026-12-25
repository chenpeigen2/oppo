package com.android.systemui.media.nearby;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NearbyMediaDevicesLogger {
    private final LogBuffer buffer;

    public NearbyMediaDevicesLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logProviderBinderDied(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NearbyMediaDevicesLogger$$ExternalSyntheticLambda0 nearbyMediaDevicesLogger$$ExternalSyntheticLambda0 = new NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NearbyMediaDevices", logLevel, nearbyMediaDevicesLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logProviderRegistered(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NearbyMediaDevicesLogger$$ExternalSyntheticLambda0 nearbyMediaDevicesLogger$$ExternalSyntheticLambda0 = new NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NearbyMediaDevices", logLevel, nearbyMediaDevicesLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logProviderUnregistered(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NearbyMediaDevicesLogger$$ExternalSyntheticLambda0 nearbyMediaDevicesLogger$$ExternalSyntheticLambda0 = new NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NearbyMediaDevices", logLevel, nearbyMediaDevicesLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
