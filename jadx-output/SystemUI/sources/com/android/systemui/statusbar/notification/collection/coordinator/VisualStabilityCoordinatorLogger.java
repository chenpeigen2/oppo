package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VisualStabilityCoordinatorLogger {
    private final LogBuffer buffer;

    public VisualStabilityCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logAllowancesChanged(boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, boolean z6) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        VisualStabilityCoordinatorLogger$$ExternalSyntheticLambda0 visualStabilityCoordinatorLogger$$ExternalSyntheticLambda0 = new VisualStabilityCoordinatorLogger$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VisualStability", logLevel, visualStabilityCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setBool4(z4);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(z5));
        logMessageObtain.setStr3(String.valueOf(z6));
        logBuffer.commit(logMessageObtain);
    }
}
