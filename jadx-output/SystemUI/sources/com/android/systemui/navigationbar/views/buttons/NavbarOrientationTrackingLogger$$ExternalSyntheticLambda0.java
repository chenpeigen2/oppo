package com.android.systemui.navigationbar.views.buttons;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NavbarOrientationTrackingLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        boolean bool3 = logMessage.getBool3();
        int int2 = logMessage.getInt2() - logMessage.getInt1();
        if (int2 < 0) {
            int2 += 4;
        }
        String str = int2 != 1 ? int2 != 2 ? int2 != 3 ? "0" : "270" : "180" : "90";
        int int1 = logMessage.getInt1();
        int int22 = logMessage.getInt2();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Caller Method: ", str1, "\n\tNavbar Visible: ", bool1, "\n\tImmersive Mode: ");
        KeyguardLogger$$ExternalSyntheticOutline0.m("\n\tSecondary Handle Visible: ", "\n\tDelta Rotation: ", sbM, bool2, bool3);
        ConstraintWidget$$ExternalSyntheticOutline0.m(int1, str, "\n\tStarting QuickSwitch Rotation: ", "\n\tCurrent Rotation: ", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(int22, OplusKeyguardSimInputViewController.LINE_BREAKS, sbM);
    }
}
