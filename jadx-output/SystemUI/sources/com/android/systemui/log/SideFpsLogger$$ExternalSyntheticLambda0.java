package com.android.systemui.log;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SideFpsLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                boolean bool1 = logMessage.getBool1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                boolean bool3 = logMessage.getBool3();
                long long1 = logMessage.getLong1();
                StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("SFPS progress bar state changed: visible: ", int1, ", sensorLocation (x, y): (", ", ", bool1);
                BluetoothUtils$$ExternalSyntheticOutline0.m(int2, "), rotation = ", str1, ", fpDetectRunning: ", sbM);
                sbM.append(bool3);
                sbM.append(", sensorWidth: ");
                sbM.append(long1);
                return sbM.toString();
            case 1:
                return MultiSelectionLayout$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "SideFpsSensor auth duration changed: ");
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("restToUnlockSettingEnabled: ", logMessage.getBool1());
            default:
                int int12 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                String str2 = logMessage.getStr2();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("SideFpsSensorLocation state changed: pointOnScreen: (", int12, int22, ", ", "), sensorLength: ");
                sbM2.append(str2);
                sbM2.append(", sensorVerticalInDefaultOrientation: ");
                sbM2.append(bool12);
                return sbM2.toString();
        }
    }
}
