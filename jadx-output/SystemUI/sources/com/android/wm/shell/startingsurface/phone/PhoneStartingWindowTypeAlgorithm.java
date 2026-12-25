package com.android.wm.shell.startingsurface.phone;

import android.util.Slog;
import android.window.StartingWindowInfo;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.startingsurface.StartingWindowTypeAlgorithm;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PhoneStartingWindowTypeAlgorithm implements StartingWindowTypeAlgorithm {
    private static int getSplashscreenType(boolean z, boolean z2) {
        if (z) {
            return 3;
        }
        return z2 ? 4 : 1;
    }

    @Override // com.android.wm.shell.startingsurface.StartingWindowTypeAlgorithm
    public int getSuggestedWindowType(StartingWindowInfo startingWindowInfo) {
        int i = startingWindowInfo.startingWindowTypeParameter;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        boolean z4 = (i & 8) != 0;
        boolean z5 = (i & 16) != 0;
        boolean z6 = (i & 32) != 0;
        boolean z7 = (Integer.MIN_VALUE & i) != 0;
        boolean z8 = (i & 64) != 0;
        boolean z9 = (i & 256) != 0;
        boolean z10 = startingWindowInfo.taskInfo.topActivityType == 2;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("newTask=", ", taskSwitch=", ", processRunning=", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", allowTaskSnapshot=", ", activityCreated=", sbM, z3, z4);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isSolidColorSplashScreen=", ", legacySplashScreen=", sbM, z5, z6);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", activityDrawn=", ", windowless=", sbM, z7, z8);
        Slog.d("PhoneStartingWindowTypeAlgorithm", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", topIsHome=", "preferredStartingWindowType ", sbM, z9, z10));
        if (z9) {
            return 5;
        }
        if (!z10 && (!z3 || z || (z2 && !z5))) {
            return getSplashscreenType(z6, z7);
        }
        if (z2) {
            if (z4) {
                if (startingWindowInfo.taskSnapshot != null) {
                    return 2;
                }
                if (!z10) {
                    return getSplashscreenType(z6, z7);
                }
            }
            if (!z8 && !z10) {
                return getSplashscreenType(z6, z7);
            }
        }
        return 0;
    }
}
