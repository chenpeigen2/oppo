package com.android.keyguard.logging;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.TrustGrantFlags;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userRemoved userId: ");
            case 1:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("#update secure=", " canDismissKeyguard=", " trusted=", bool1, bool2), logMessage.getBool3(), " trustManaged=", logMessage.getBool4());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("initiate active unlock triggerReason=", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("handleTimeFormatUpdate timeFormat=", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("*** unregister callback for ", logMessage.getStr1());
            case 5:
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", TextFieldImplKt$$ExternalSyntheticOutline0.m("keyguardShowingChanged(showing=", " occluded=", " visible=", bool12, bool22), logMessage.getBool3());
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Updating mAssistantVisible to new value: ", logMessage.getBool1());
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Cancellation signal is not null, high chance of bug in fp auth lifecycle management. FP state: ", logMessage.getInt1(), ", unlockPossible: ", logMessage.getBool1());
            case 8:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Face error received: ", logMessage.getStr1(), " msgId= ", logMessage.getInt1());
            case 9:
                int int1 = logMessage.getInt1();
                boolean bool13 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onTrustChanged[user=", int1, "] wasTrusted=", " isNowTrusted=", bool13);
                sbM.append(bool23);
                return sbM.toString();
            case 10:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Fingerprint error received: ", logMessage.getStr1(), " msgId= ", logMessage.getInt1());
            case 11:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("userSwitchComplete: ", logMessage.getStr1(), ", userId: ", logMessage.getInt1());
            case 12:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "MSG_BIOMETRIC_AUTHENTICATION_CONTINUE already queued up, ignoring updating FP listening state to ");
            case 13:
                return FileProvider$$ExternalSyntheticOutline0.m("*** register callback for ", logMessage.getStr1());
            case 14:
                int int12 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(int12, "action SERVICE_PROVIDERS_UPDATED subId=", " spn=", str1, " plmn=");
                sbM2.append(str2);
                return sbM2.toString();
            case 15:
                int int13 = logMessage.getInt1();
                boolean bool14 = logMessage.getBool1();
                boolean bool24 = logMessage.getBool2();
                String str12 = logMessage.getStr1();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m("trustUsuallyManaged changed for userId: ", int13, " old: ", ", new: ", bool14);
                sbM3.append(bool24);
                sbM3.append(" context: ");
                sbM3.append(str12);
                return sbM3.toString();
            case 16:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("sendPrimaryBouncerChanged primaryBouncerIsOrWillBeShowing=", " primaryBouncerFullyShown=", logMessage.getBool1(), logMessage.getBool2());
            case 17:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("keepUnlockedOnFold changed to: ", logMessage.getBool1());
            case 18:
                return FileProvider$$ExternalSyntheticOutline0.m("notifying about enrollments changed: ", logMessage.getStr1());
            case 19:
                return FileProvider$$ExternalSyntheticOutline0.m("received broadcast ", logMessage.getStr1());
            case 20:
                String str13 = logMessage.getStr1();
                str13.getClass();
                return str13;
            case 21:
                int int2 = logMessage.getInt2();
                boolean bool15 = logMessage.getBool1();
                TrustGrantFlags trustGrantFlags = new TrustGrantFlags(logMessage.getInt1());
                String str14 = logMessage.getStr1();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m("trustGrantedWithFlags[user=", int2, "] newlyUnlocked=", " flags=", bool15);
                sbM4.append(trustGrantFlags);
                sbM4.append(" message=");
                sbM4.append(str14);
                return sbM4.toString();
            case 22:
                boolean bool16 = logMessage.getBool1();
                int int14 = logMessage.getInt1();
                long long1 = logMessage.getLong1();
                String str15 = logMessage.getStr1();
                int int22 = logMessage.getInt2();
                long long2 = logMessage.getLong2();
                StringBuilder sbM5 = OplusLockIconView$$ExternalSyntheticOutline0.m("handleBatteryUpdate: isNotNull: ", int14, " BatteryStatus{status= ", ", level=", bool16);
                sbM5.append(long1);
                sbM5.append(", plugged=");
                sbM5.append(str15);
                sbM5.append(", chargingStatus=");
                sbM5.append(int22);
                sbM5.append(", maxChargingWattage= ");
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(long2, "}", sbM5);
            case 23:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "fingerprintRunningState: ");
            case 24:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userUnlocked userId: ");
            case 25:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "handleFingerprintLockoutReset: ");
            case 26:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Fingerprint authenticated for wrong user: ");
            case 27:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("reporting successful biometric unlock: isStrongBiometric: ", logMessage.getBool1(), ", userId: ", logMessage.getInt1());
            case 28:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Fingerprint disabled by DPM for userId: ");
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Face authenticated for wrong user: ");
        }
    }
}
