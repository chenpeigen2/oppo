package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.events.PrivacyDotCorner;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayStatusBarLogger {
    private final LogBuffer buffer;

    public MultiDisplayStatusBarLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logCreatedStatusBarRootView(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCreatingAndStartingComponents(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCreatingStatusBarRootView(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDisplaysWithSystemDecorationsChange(Set<Integer> set, Set<Integer> set2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(set.toString());
        logMessageObtain.setStr2(set2.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logNewDisplaysWithSystemDecorations(Set<Integer> set) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(set.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logPrivacyDotWindowAddFailure(int i, PrivacyDotCorner privacyDotCorner) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(privacyDotCorner.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logPrivacyDotWindowAdded(int i, PrivacyDotCorner privacyDotCorner) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(privacyDotCorner.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logPrivacyDotWindowRemovalFailure(int i, PrivacyDotCorner privacyDotCorner) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(privacyDotCorner.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logPrivacyDotWindowRemoved(int i, PrivacyDotCorner privacyDotCorner) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(privacyDotCorner.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logStatusBarRootViewAddedToWindow(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStatusBarWindowAddFailure(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStatusBarWindowAdded(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStatusBarWindowRemoveFailure(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logStatusBarWindowRemoved(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 multiDisplayStatusBarLogger$$ExternalSyntheticLambda0 = new MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MultiDisplayStatusBar", logLevel, multiDisplayStatusBarLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
