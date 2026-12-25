package com.android.systemui.biometrics;

import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda10;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsLogger {
    private final LogBuffer logBuffer;

    public UdfpsLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void e(String str, String str2, Throwable th) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.ERROR;
        KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda10 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda10 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda10();
        keyguardUpdateMonitorLogger$$ExternalSyntheticLambda10.f$0 = str2;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(str, logLevel, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda10, th));
    }

    public final void log(String str, String str2, LogLevel logLevel) {
        this.logBuffer.log(str, logLevel, str2, (Throwable) null);
    }

    public final void v(String str, String str2) {
        log(str, str2, LogLevel.VERBOSE);
    }

    public final void w(String str, String str2) {
        log(str, str2, LogLevel.WARNING);
    }

    public final void e(String str, String str2) {
        log(str, str2, LogLevel.ERROR);
    }
}
