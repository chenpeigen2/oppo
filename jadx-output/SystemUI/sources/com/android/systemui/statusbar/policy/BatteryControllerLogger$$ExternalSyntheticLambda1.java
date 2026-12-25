package com.android.systemui.statusbar.policy;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BatteryControllerLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Received intent ", logMessage.getStr1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("BatteryController INIT (", Integer.toHexString(logMessage.getInt1()), ") hasReceivedBattery=", logMessage.getBool1());
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("BatteryController CREATE (", Integer.toHexString(logMessage.getInt1()), ")");
            case 3:
                return "Detected test intent. Will not execute battery level callbacks.";
            case 4:
                return "Entering test mode for BATTERY_LEVEL_TEST intent";
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Sending onPowerSaveChanged callback with powerSave=", logMessage.getBool1());
            case 6:
                int int1 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Sending onBatteryLevelChanged callbacks with level=", int1, ", plugged=", ", charging=", bool1);
                sbM.append(bool2);
                return sbM.toString();
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Sending onBatteryStateUnknown callback with isUnknown=", logMessage.getBool1());
            default:
                return "Exiting test mode";
        }
    }
}
