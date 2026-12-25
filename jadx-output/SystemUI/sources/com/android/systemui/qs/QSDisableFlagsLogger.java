package com.android.systemui.qs;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSDisableFlagsLogger {
    private final LogBuffer buffer;
    private final DisableFlagsLogger disableFlagsLogger;

    public QSDisableFlagsLogger(LogBuffer logBuffer, DisableFlagsLogger disableFlagsLogger) {
        this.buffer = logBuffer;
        this.disableFlagsLogger = disableFlagsLogger;
    }

    public final void logDisableFlagChange(DisableFlagsLogger.DisableState disableState, DisableFlagsLogger.DisableState disableState2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        QSDisableFlagsLogger$$ExternalSyntheticLambda0 qSDisableFlagsLogger$$ExternalSyntheticLambda0 = new QSDisableFlagsLogger$$ExternalSyntheticLambda0();
        qSDisableFlagsLogger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("QSDisableFlagsLog", logLevel, qSDisableFlagsLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(disableState.getDisable1());
        logMessageObtain.setInt2(disableState.getDisable2());
        logMessageObtain.setLong1(disableState2.getDisable1());
        logMessageObtain.setLong2(disableState2.getDisable2());
        logBuffer.commit(logMessageObtain);
    }
}
