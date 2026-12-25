package com.android.systemui.temporarydisplay;

import android.view.View;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TemporaryViewLogger {
    public static final Companion Companion = new Companion();
    private final LogBuffer buffer;
    private final String tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TemporaryViewLogger(LogBuffer logBuffer, String str) {
        this.buffer = logBuffer;
        this.tag = str;
    }

    public final LogBuffer getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.buffer;
    }

    public final String getTag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.tag;
    }

    public final void logAnimateInFailure() {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.WARNING;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logAnimateOutFailure() {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.WARNING;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logViewAddedToWindowManager(TemporaryViewInfo temporaryViewInfo, View view) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(view.getClass().getName());
        Companion.getClass();
        logMessageObtain.setInt1(System.identityHashCode(view));
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewAddition(TemporaryViewInfo temporaryViewInfo) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(temporaryViewInfo.getPriority().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewAdditionDelayed(TemporaryViewInfo temporaryViewInfo) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(temporaryViewInfo.getPriority().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewExpiration(TemporaryViewInfo temporaryViewInfo) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(temporaryViewInfo.getPriority().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewHidden(TemporaryViewInfo temporaryViewInfo) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(temporaryViewInfo.getPriority().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewRemoval(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        String str3 = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str3, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str2, str, logBuffer, logMessageObtain);
    }

    public final void logViewRemovalIgnored(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        String str3 = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str3, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str2, str, logBuffer, logMessageObtain);
    }

    public final void logViewRemovedFromWindowManager(TemporaryViewInfo temporaryViewInfo, View view, boolean z) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(view.getClass().getName());
        Companion.getClass();
        logMessageObtain.setInt1(System.identityHashCode(view));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewUpdate(TemporaryViewInfo temporaryViewInfo) {
        LogBuffer logBuffer = this.buffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(temporaryViewInfo.getId());
        logMessageObtain.setStr2(temporaryViewInfo.getWindowTitle());
        logMessageObtain.setStr3(temporaryViewInfo.getPriority().name());
        logBuffer.commit(logMessageObtain);
    }
}
