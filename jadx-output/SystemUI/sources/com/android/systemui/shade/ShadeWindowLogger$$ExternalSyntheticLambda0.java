package com.android.systemui.shade;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShadeWindowLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Updating shade, should be focusable : ", ((LogMessage) obj).getBool1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Applying new state: ", ((LogMessage) obj).getStr1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Updating visibility, should be visible : ", ((LogMessage) obj).getBool1());
            case 3:
                LogMessage logMessage = (LogMessage) obj;
                return DozeLogger$$ExternalSyntheticOutline0.m("setIsLaunchingActivity(", "): ", logMessage.getStr1(), logMessage.getBool1());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Updating shade, should be visible and focusable: ", ((LogMessage) obj).getBool1());
            case 5:
                LogMessage logMessage2 = (LogMessage) obj;
                String str1 = logMessage2.getStr1();
                boolean bool1 = logMessage2.getBool1();
                boolean bool2 = logMessage2.getBool2();
                boolean bool3 = logMessage2.getBool3();
                boolean bool4 = logMessage2.getBool4();
                boolean z = logMessage2.getInt1() == 1;
                boolean z2 = logMessage2.getInt2() == 1;
                boolean z3 = logMessage2.getLong1() == 1;
                boolean z4 = logMessage2.getLong2() == 1;
                boolean z5 = logMessage2.getDouble1() == 1.0d;
                boolean bool5 = logMessage2.getBool5();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Setting isExpanded to ", str1, ": forceWindowCollapsed ", bool1, ", isKeyguardShowingAndNotOccluded ");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", panelVisible ", ", keyguardFadingAway ", sbM, bool2, bool3);
                KeyguardLogger$$ExternalSyntheticOutline0.m(", bouncerShowing ", ", headsUpNotificationShowing ", sbM, bool4, z);
                KeyguardLogger$$ExternalSyntheticOutline0.m(", scrimsVisibilityNotTransparent ", ", launchingActivityFromNotification ", sbM, z2, z3);
                KeyguardLogger$$ExternalSyntheticOutline0.m(", forceHideAfterActivityLaunch ", ", isAnimatingGoneToAod ", sbM, z4, z5);
                sbM.append(bool5);
                return sbM.toString();
            case 6:
                LogMessage logMessage3 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("Setting isExpanded to ", ": isPowerBlock ", ", isErrorFpTouchWhenScreenOff ", logMessage3.getBool1(), logMessage3.getBool2()), logMessage3.getBool3(), ", qsPanelVisible ", logMessage3.getBool4());
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Setting isExpanded: isAodMaskShow=", ((LogMessage) obj).getBool1());
        }
    }
}
