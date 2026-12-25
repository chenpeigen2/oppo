package com.android.systemui.doze;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.policy.DevicePostureController;
import java.util.Date;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DozeLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DozeLogger$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Doze state sent to all DozeMachineParts stateSent=", logMessage.getStr1());
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("Posture changed, posture=", DevicePostureController.devicePostureToString(logMessage.getInt1()), " partUpdated=", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Doze immediately ended due to ", logMessage.getStr1());
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("Always-on state suppressed, suppressed state=", logMessage.getStr1(), " reason=", logMessage.getStr2());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onFingerprintScreenOffPulseEvent - state=", logMessage.getStr1(), " failureCount=", logMessage.getInt1());
            case 5:
                return DozeLogger$$ExternalSyntheticOutline0.m("Power save active=", " nextState=", logMessage.getStr1(), logMessage.getBool1());
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("onUltrasonicUdfpsPulseWhileScreenOff - state=", logMessage.getStr1());
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("Doze state changed to ", logMessage.getStr1());
            case 8:
                return DozeLogger$$ExternalSyntheticOutline0.m("Always on (AOD) suppressed changed, suppressed=", " nextState=", logMessage.getStr1(), logMessage.getBool1());
            case 9:
                return "Doze aod dimming scrim opacity set, opacity=" + logMessage.getDouble1();
            case 10:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("SensorEvent [", logMessage.getInt1(), "] dropped, reason=", logMessage.getStr1());
            case 11:
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Unregister sensor. reason=", str2, ". Success=", bool1, " sensor=");
                sbM.append(str1);
                return sbM.toString();
            case 12:
                return CursorUtil$$ExternalSyntheticOutline0.m("Pulse dropped, cannot pulse from=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case 13:
                return "Emergency call";
            case 14:
                return CursorUtil$$ExternalSyntheticOutline0.m("Time tick scheduledAt=", DozeLoggerKt.getDATE_FORMAT().format(new Date(logMessage.getLong1())), " triggerAt=", DozeLoggerKt.getDATE_FORMAT().format(new Date(logMessage.getLong2())));
            case 15:
                return CursorUtil$$ExternalSyntheticOutline0.m("Display state ", logMessage.getBool1() ? "changed" : "requested", " to ", logMessage.getStr1());
            case 16:
                return DozeLogger$$ExternalSyntheticOutline0.m("Register sensor. Success=", " sensor=", logMessage.getStr1(), logMessage.getBool1());
            case 17:
                return FileProvider$$ExternalSyntheticOutline0.m("Skipping sensor registration because its already registered. sensor=", logMessage.getStr1());
            case 18:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Prox changed while pulsing. setIgnoreTouchWhilePulsing=", logMessage.getBool1());
            case 19:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Pulse touch modified by prox, disabled=", logMessage.getBool1());
            case 20:
                return "Pulse start, reason=".concat(DozeLog.reasonToString(logMessage.getInt1()));
            case 21:
                return DozeLogger$$ExternalSyntheticOutline0.m("Unregister sensor. Success=", " sensor=", logMessage.getStr1(), logMessage.getBool1());
            case 22:
                return "Doze screen brightness " + (logMessage.getBool1() ? XmlAnimatorParser_androidKt.TagSet : "requested") + ", brightness=" + logMessage.getDouble1();
            case 23:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Keyguard visibility change, isVisible=", logMessage.getBool1());
            case 24:
                return "Sensor triggered, type=".concat(DozeLog.reasonToString(logMessage.getInt1()));
            case 25:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("PickupWakeup withinVibrationThreshold=", logMessage.getBool1());
            case 26:
                return Bundler$$ExternalSyntheticOutline0.m("Delaying display state change to: ", logMessage.getStr1(), " due to UDFPS activity");
            case 27:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Keyguard bouncer changed, showing=", logMessage.getBool1());
            case 28:
                return DozeLogger$$ExternalSyntheticOutline0.m("Display wakefulness changed, isAwake=", ", reason=", DozeLog.reasonToString(logMessage.getInt1()), logMessage.getBool1());
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Screen on, pulsing=", logMessage.getBool1());
        }
    }
}
