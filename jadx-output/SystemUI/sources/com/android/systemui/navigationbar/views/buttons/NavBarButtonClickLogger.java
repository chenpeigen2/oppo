package com.android.systemui.navigationbar.views.buttons;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NavBarButtonClickLogger {
    private final LogBuffer buffer;

    public NavBarButtonClickLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logAccessibilityButtonClick() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavBarButtonClickLogger$$ExternalSyntheticLambda0 navBarButtonClickLogger$$ExternalSyntheticLambda0 = new NavBarButtonClickLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", logLevel, navBarButtonClickLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logBackButtonClick() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavBarButtonClickLogger$$ExternalSyntheticLambda0 navBarButtonClickLogger$$ExternalSyntheticLambda0 = new NavBarButtonClickLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", logLevel, navBarButtonClickLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logHomeButtonClick() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavBarButtonClickLogger$$ExternalSyntheticLambda0 navBarButtonClickLogger$$ExternalSyntheticLambda0 = new NavBarButtonClickLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", logLevel, navBarButtonClickLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logImeSwitcherClick() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavBarButtonClickLogger$$ExternalSyntheticLambda0 navBarButtonClickLogger$$ExternalSyntheticLambda0 = new NavBarButtonClickLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", logLevel, navBarButtonClickLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logRecentsButtonClick() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavBarButtonClickLogger$$ExternalSyntheticLambda0 navBarButtonClickLogger$$ExternalSyntheticLambda0 = new NavBarButtonClickLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", logLevel, navBarButtonClickLogger$$ExternalSyntheticLambda0, null));
    }
}
