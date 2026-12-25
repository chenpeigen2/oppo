package com.android.keyguard.logging;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScrimLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG;
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final String getTAG() {
            return ScrimLogger.TAG;
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(ScrimLogger.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public ScrimLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void d(String str, String str2, Object obj) {
        log(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, KeyguardQuickAffordanceInteractor.DELIMITER, TAG), LogLevel.DEBUG, str2, obj);
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final void log(String str, LogLevel logLevel, String str2, Object obj) {
        LogBuffer logBuffer = this.buffer;
        ScrimLogger$$ExternalSyntheticLambda0 scrimLogger$$ExternalSyntheticLambda0 = new ScrimLogger$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, scrimLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str2);
        logMessageObtain.setStr2(obj.toString());
        logBuffer.commit(logMessageObtain);
    }
}
