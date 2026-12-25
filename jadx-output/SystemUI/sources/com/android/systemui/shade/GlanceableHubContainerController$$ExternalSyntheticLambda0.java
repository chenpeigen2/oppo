package com.android.systemui.shade;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlanceableHubContainerController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("Lockscreen touch ignored: touchOnNotifications: ", ", touchOnUmo: ", ", touchOnSmartspace: ", logMessage.getBool1(), logMessage.getBool2()), logMessage.getBool3(), ", glanceableHubV2: ", logMessage.getBool4());
            case 1:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Touch started. x: ", int1, int2, ", y: ", ", hubShowing: ");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", isDreaming: ", ", onLockscreen: ", sbM, bool1, bool2);
                sbM.append(bool3);
                return sbM.toString();
            case 2:
                String str = logMessage.getBool1() ? "up" : "cancel";
                int int12 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int12, "Touch ended with ", str, ". x: ", ", y: ");
                ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(int22, ", shadeConsumingTouches: ", ", anyBouncerShowing: ", sbM4621m, bool22);
                sbM4621m.append(bool32);
                return sbM4621m.toString();
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("New value for shadeShowingAndConsumingTouches: ", logMessage.getBool1());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("New value for anyBouncerShowing: ", logMessage.getBool1());
            default:
                String str1 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                boolean bool33 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("Touch handler lifecycle changed to ", str1, ". hubShowing: ", bool12, ", shadeShowingAndConsumingTouches: ");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", anyBouncerShowing: ", ", inEditModeTransition: ", sbM2, bool23, bool33);
                sbM2.append(bool4);
                return sbM2.toString();
        }
    }
}
