package com.android.keyguard.logging;

import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordancesLogger {
    public static final Companion Companion = new Companion();
    private static final String DELIMITER = "::";
    private static final String TAG = "KeyguardQuickAffordancesLogger";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public KeyguardQuickAffordancesLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final void logQuickAffordanceSelected(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 = new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str2, str, logBuffer, logMessageObtain);
    }

    public final void logQuickAffordanceTapped(String str) {
        Pair pair;
        if (str != null) {
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"::"}, 0, 6);
            pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
        } else {
            pair = TuplesKt.to("", "");
        }
        String str2 = (String) pair.component1();
        String str3 = (String) pair.component2();
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 = new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str3, str2, logBuffer, logMessageObtain);
    }

    public final void logQuickAffordanceTriggered(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 = new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str2, str, logBuffer, logMessageObtain);
    }

    public final void logUpdate(KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 = new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, keyguardQuickAffordancesLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(keyguardQuickAffordanceViewModel.toString());
        logBuffer.commit(logMessageObtain);
    }
}
