package com.android.keyguard.logging;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BiometricUnlockLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strM;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("calculateModeForPassiveAuth unlockingAllowed=true deviceInteractive=", " isKeyguardShowing=", " deviceDreaming=", logMessage.getBool1(), logMessage.getBool2()), logMessage.getBool3(), " bypass=", logMessage.getBool4());
            case 1:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("calculateModeForFingerprint unlockingAllowed=true deviceInteractive=", " isKeyguardShowing=", " deviceDreaming=", bool1, bool2);
                sbM.append(bool3);
                return sbM.toString();
            case 2:
                boolean z = logMessage.getInt1() == 1;
                int int2 = logMessage.getInt2();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m("calculateModeForPassiveAuth unlockingAllowed=false strongBiometric=", int2, " strongAuthFlags=", " nonStrongBiometricAllowed=", z);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" deviceInteractive=", " isKeyguardShowing=", sbM2, bool12, bool22);
                return KeyguardLogger$$ExternalSyntheticOutline0.m(sbM2, bool32, " bypass=", bool4);
            case 3:
                boolean bool13 = logMessage.getBool1();
                int int1 = logMessage.getInt1();
                boolean bool23 = logMessage.getBool2();
                boolean bool33 = logMessage.getBool3();
                boolean bool42 = logMessage.getBool4();
                StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m("calculateModeForFingerprint unlockingAllowed=false strongBiometric=", int1, " strongAuthFlags=", " nonStrongBiometricAllowed=", bool13);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" deviceInteractive=", " isKeyguardShowing=", sbM3, bool23, bool33);
                sbM3.append(bool42);
                return sbM3.toString();
            case 4:
                int int12 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                boolean bool24 = logMessage.getBool2();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m(int12, "onBiometricAuthenticated, deferring auth: userId: ", ", biometricSourceType: ", str1, ", goingToSleep: true, mPendingAuthentication != null: ");
                sbM4.append(bool24);
                return sbM4.toString();
            case 5:
                int int13 = logMessage.getInt1();
                switch (int13) {
                    case 0:
                        strM = "MODE_NONE";
                        break;
                    case 1:
                        strM = "MODE_WAKE_AND_UNLOCK";
                        break;
                    case 2:
                        strM = "MODE_WAKE_AND_UNLOCK_PULSING";
                        break;
                    case 3:
                        strM = "MODE_SHOW_BOUNCER";
                        break;
                    case 4:
                        strM = "MODE_ONLY_WAKE";
                        break;
                    case 5:
                        strM = "MODE_UNLOCK_COLLAPSING";
                        break;
                    case 6:
                        strM = "MODE_WAKE_AND_UNLOCK_FROM_DREAM";
                        break;
                    case 7:
                        strM = "MODE_DISMISS_BOUNCER";
                        break;
                    case 8:
                        strM = "MODE_NONE_UNLOCKED";
                        break;
                    case 9:
                        strM = "MODE_ONLY_WAKE_UNLOCKED";
                        break;
                    default:
                        strM = ActionsConstraints$$ExternalSyntheticOutline0.m(int13, "UNKNOWN{", "}");
                        break;
                }
                return Bundler$$ExternalSyntheticOutline0.m("startWakeAndUnlock(", strM, ")");
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "udfpsAttemptThresholdMet consecutiveFailedAttempts=");
        }
    }
}
