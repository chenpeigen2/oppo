package com.android.systemui.media.controls.ui.controller;

import android.view.ViewGroup;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardMediaControllerLogger {
    private static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardMediaControllerLog";
    private final LogBuffer logBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public KeyguardMediaControllerLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void logActiveMediaContainer(String str, ViewGroup viewGroup) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardMediaControllerLogger$$ExternalSyntheticLambda0 keyguardMediaControllerLogger$$ExternalSyntheticLambda0 = new KeyguardMediaControllerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, keyguardMediaControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(String.valueOf(viewGroup));
        logBuffer.commit(logMessageObtain);
    }

    public final void logRefreshMediaPosition(String str, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardMediaControllerLogger$$ExternalSyntheticLambda0 keyguardMediaControllerLogger$$ExternalSyntheticLambda0 = new KeyguardMediaControllerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, keyguardMediaControllerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setBool4(z4);
        logMessageObtain.setInt2(z5 ? 1 : 0);
        logMessageObtain.setStr2(String.valueOf(z6));
        logBuffer.commit(logMessageObtain);
    }
}
