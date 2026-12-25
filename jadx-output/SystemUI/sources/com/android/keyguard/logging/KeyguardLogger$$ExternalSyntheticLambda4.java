package com.android.keyguard.logging;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardLogger$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardLogger$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return logMessage.getStr1() + " msgId: " + logMessage.getStr2() + " msg: " + logMessage.getStr3();
            case 1:
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(" ", KeyguardLogger$$ExternalSyntheticOutline0.m("Delay showing trustAgentError:", logMessage.getStr1(), ". fpEngaged:", logMessage.getBool1(), " faceRunning:"), logMessage.getBool2());
            case 2:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateDeviceEntryIndication animate:", " visible:", " dozing ", bool1, bool2);
                sbM.append(bool3);
                return sbM.toString();
            case 3:
                int int1 = logMessage.getInt1();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("updateLockScreenUserLockedMsg userId=", int1, " userStorageUnlocked:", " encryptedOrLockdown:", bool12);
                sbM2.append(bool22);
                return sbM2.toString();
            case 4:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("Not showing unlock ripple: keyguardNotShowing: ", ", unlockNotAllowed: ", logMessage.getBool1(), logMessage.getBool2());
            case 5:
                boolean bool13 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                int int12 = logMessage.getInt1();
                StringBuilder sbM3 = TextFieldImplKt$$ExternalSyntheticOutline0.m("refreshBatteryInfo isChargingOrFull:", " powerPluggedIn:", " batteryOverheated:", bool13, bool23);
                sbM3.append(bool32);
                sbM3.append(" batteryLevel:");
                sbM3.append(int12);
                return sbM3.toString();
            case 6:
                int int13 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM4 = FloatList$$ExternalSyntheticOutline0.m("Showing unlock ripple with center (x, y): (", int13, int2, ", ", "), context: ");
                sbM4.append(str1);
                return sbM4.toString();
            case 7:
                return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 8:
                return CursorUtil$$ExternalSyntheticOutline0.m("droppingFaceMessage message=", logMessage.getStr1(), " followUpMessage:", logMessage.getStr2());
            case 9:
                String str12 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM5 = ExifInterface$$ExternalSyntheticOutline1.m("Occlusion Event: ", str12, " | Transition: ", str2, " -> ");
                sbM5.append(str3);
                return sbM5.toString();
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("updateBatteryIndication powerIndication:", logMessage.getStr1(), " pluggedIn:", logMessage.getBool1());
        }
    }
}
