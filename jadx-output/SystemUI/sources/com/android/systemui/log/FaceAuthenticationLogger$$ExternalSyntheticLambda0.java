package com.android.systemui.log;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FaceAuthenticationLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("skipping detection request because it is not supported, faceManager isNull: ", ", sensorPropertiesInternal isNullOrEmpty: ", ", supportsFaceDetection: ", bool1, bool2);
                sbM.append(bool3);
                return sbM.toString();
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Running authenticate for ", logMessage.getStr1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Face authenticated successfully: userId: ", logMessage.getInt1(), ", isStrongBiometric: ", logMessage.getBool1());
            case 3:
                String str1 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("Waiting to process request: reason: ", str1, ", canRunAuth: ", bool12, ", canRunDetect: "), logMessage.getBool2(), ", cancelInProgress: ", logMessage.getBool3());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Ignoring off/aod/dozing -> Lockscreen transition because the last wake up reason is not allow-listed: ", logMessage.getStr1());
            case 5:
                return "addlockoutResetCallback done";
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("canFaceAuthRun value changed to ", logMessage.getBool1());
            case 7:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("Skipping running detection: isAuthRunning: ", ", detectCancellationNotNull: ", logMessage.getBool1(), logMessage.getBool2());
            case 8:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Attempting face auth again because of HW error: retry attempt ");
            case 9:
                int int1 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(int1, "Received authentication error: errorCode: ", ", errString: ", str12, ", isLockoutError: "), logMessage.getBool1(), ", isCancellationError: ", logMessage.getBool2());
            case 10:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Queueing ", logMessage.getStr1(), " request for face auth, fallbackToDetection: ", logMessage.getBool1());
            case 11:
                boolean bool13 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                String str13 = logMessage.getStr1();
                StringBuilder sbM2 = TextFieldImplKt$$ExternalSyntheticOutline0.m("Cancel signal was not received, running timeout handler to reset state. State before reset: isAuthRunning: ", ", isLockedOut: ", ", cancellationInProgress: ", bool13, bool22);
                sbM2.append(bool32);
                sbM2.append(", faceAuthRequestedWhileCancellation: ");
                sbM2.append(str13);
                return sbM2.toString();
            case 12:
                return CursorUtil$$ExternalSyntheticOutline0.m("Ignoring trigger because ", logMessage.getStr2(), ", Trigger reason: ", logMessage.getStr1());
            case 13:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Received face hardware error: ", logMessage.getStr1(), " , code: ", logMessage.getInt1());
            case 14:
                String str14 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("Clearing pending auth: ", str14, ", fallbackToDetection: ", str2, ", reason: ");
                sbM3.append(str3);
                return sbM3.toString();
            case 15:
                return FileProvider$$ExternalSyntheticOutline0.m("Triggering face auth because lockscreen became visible due to wake reason: ", logMessage.getStr1());
            case 16:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Processing face auth request: ", logMessage.getStr1(), ", fallbackToDetect: ", logMessage.getBool1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Requesting face auth for trigger: ", logMessage.getStr1());
        }
    }
}
