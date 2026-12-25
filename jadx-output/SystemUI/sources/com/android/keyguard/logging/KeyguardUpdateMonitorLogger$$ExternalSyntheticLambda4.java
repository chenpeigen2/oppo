package com.android.keyguard.logging;

import android.os.PowerManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("userCurrentlySwitching: ", logMessage.getStr1(), ", userId: ", logMessage.getInt1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("TaskStackChanged for ACTIVITY_TYPE_ASSISTANT, assistant visible: ", logMessage.getBool1());
            case 2:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Face auth succeeded for user ");
            case 3:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Retrying fingerprint attempt: ");
            case 4:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "No Profile Owner or Device Owner supervision app found for User ");
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("allowFingerprintOnCurrentOccludingActivityChanged: ", logMessage.getBool1());
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Fingerprint detected: userId: ", logMessage.getInt1(), ", isStrongBiometric: ", logMessage.getBool1());
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("Skip requesting active unlock from wake reason that doesn't trigger face auth reason=", PowerManager.wakeReasonToString(logMessage.getInt1()));
            case 8:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onUdfpsPointerUp, sensorId: ");
            case 9:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "fingerprint acquire message: ");
            case 10:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("userStopped userId: ", logMessage.getInt1(), " isUnlocked: ", logMessage.getBool1());
            case 11:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Face detected: userId: ", logMessage.getInt1(), ", isStrongBiometric: ", logMessage.getBool1());
            case 12:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onUdfpsPointerDown, sensorId: ");
            case 13:
                return OplusLockIconView$$ExternalSyntheticOutline0.m("onAuthInterruptDetected(", ")", logMessage.getBool1());
            case 14:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("DEVICE_PROVISIONED state = ", logMessage.getBool1());
            case 15:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("reportUserRequestedUnlock origin=", str1, " reason=", str2, " dismissKeyguard=");
                sbM.append(bool1);
                return sbM.toString();
            case 16:
                return Bundler$$ExternalSyntheticOutline0.m("handlePhoneStateChanged(", logMessage.getStr1(), ")");
            case 17:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Fingerprint auth successful: userId: ", logMessage.getInt1(), ", isStrongBiometric: ", logMessage.getBool1());
            case 18:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("handlePrimaryBouncerChanged primaryBouncerIsOrWillBeShowing=", " primaryBouncerFullyShown=", logMessage.getBool1(), logMessage.getBool2());
            default:
                int int2 = logMessage.getInt2();
                int int1 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("Fingerprint scheduling retry auth after ", int2, int1, " ms due to(", ") -> ");
                sbM2.append(str12);
                return sbM2.toString();
        }
    }
}
