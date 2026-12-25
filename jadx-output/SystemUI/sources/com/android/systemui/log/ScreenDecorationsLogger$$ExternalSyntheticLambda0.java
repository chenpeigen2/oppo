package com.android.systemui.log;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenDecorationsLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Hwc layer present camera protection bounds: ", logMessage.getStr1());
            case 1:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt2(), logMessage.getInt2(), "Rotation changed, deferring ", ", staying at ");
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Face scanning overlay present camera protection bounds: ", logMessage.getStr1());
            case 3:
                long long1 = logMessage.getLong1();
                int int1 = logMessage.getInt1();
                long long2 = logMessage.getLong2();
                int int2 = logMessage.getInt2();
                StringBuilder sb = new StringBuilder("Face scanning animation: widthMeasureSpec: ");
                sb.append(long1);
                sb.append(" measuredWidth: ");
                sb.append(int1);
                DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", heightMeasureSpec: ", long2, " measuredHeight: ");
                sb.append(int2);
                return sb.toString();
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Reinflating view: Face sensor location: ", logMessage.getStr1(), ", faceScanningHeight: ", logMessage.getInt1());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("DisplayCutoutView id=", logMessage.getInt1(), " present, camera protection bounds: ", logMessage.getStr1());
            case 6:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                String str2 = logMessage.getStr2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("cameraProtectionShownOrHidden showAnimationNow: ", str1, ", isFaceDetectionRunning: ", bool1, ", isBiometricPromptShowing: ");
                DeviceItem$$ExternalSyntheticOutline0.m(", faceAuthenticated: ", str2, ", isCameraActive: ", sbM, bool2);
                return KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, bool3, ", currentState: ", bool4);
            case 7:
                return CursorUtil$$ExternalSyntheticOutline0.m("Resolution changed, deferring size change to ", logMessage.getStr2(), ", staying at ", logMessage.getStr1());
            case 8:
                return CursorUtil$$ExternalSyntheticOutline0.m("Bounding rect ", logMessage.getStr1(), " : ", logMessage.getStr2());
            case 9:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "UserSwitched newUserId=", ". Updating color inversion setting");
            default:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "Rotation changed from ", " to ");
        }
    }
}
