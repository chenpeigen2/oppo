package com.android.systemui.inputdevice.tutorial;

import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.android.systemui.shared.system.SysUiStatsLog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardTouchpadTutorialMetricsLogger {
    public final void logPeripheralTutorialLaunched(String str, String str2) {
        int i = 3;
        int i2 = Intrinsics.areEqual(str, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_SCHEDULER) ? 2 : Intrinsics.areEqual(str, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_CONTEXTUAL_EDU) ? 3 : 4;
        if (Intrinsics.areEqual(str2, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEYBOARD)) {
            i = 1;
        } else if (Intrinsics.areEqual(str2, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_TOUCHPAD)) {
            i = 2;
        }
        SysUiStatsLog.write(942, i2, i);
    }
}
