package com.android.systemui.bluetooth.qsdialog;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothTileDialogLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("ActiveDeviceChanged. address=", logMessage.getStr1(), " profileId=", logMessage.getInt1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("AttributesChanged. address=", logMessage.getStr1());
            case 2:
                return CursorUtil$$ExternalSyntheticOutline0.m("BluetoothState. stage=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("AudioSharingStateChanged. state=", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("DeviceClick. in audio sharing=", logMessage.getStr1());
            case 5:
                return "AudioSourceStateUpdate";
            case 6:
                return "DeviceUiUpdate. duration=" + logMessage.getLong1() + " deviceItem=" + logMessage.getStr1();
            case 7:
                return CursorUtil$$ExternalSyntheticOutline0.m("AudioSharingButtonClick. click=", logMessage.getStr1(), " deviceItem=", logMessage.getStr2());
            case 8:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "BatteryChanged. address=", str1, " key=", " value=");
                sbM4621m.append(str2);
                return sbM4621m.toString();
            case 9:
                return FileProvider$$ExternalSyntheticOutline0.m("AudioSharingRequest. apiCall=", logMessage.getStr1());
            case 10:
                return CursorUtil$$ExternalSyntheticOutline0.m("DeviceClick. address=", logMessage.getStr1(), " type=", logMessage.getStr2());
            case 11:
                return FileProvider$$ExternalSyntheticOutline0.m("ConnectedLeByGroupId. map=", logMessage.getStr1());
            case 12:
                return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ". deviceItem=", logMessage.getStr2());
            case 13:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                long long1 = logMessage.getLong1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("DeviceFetch. status=", str12, " trigger=", str22, " duration=");
                sbM.append(long1);
                return sbM.toString();
            default:
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                int int12 = logMessage.getInt1();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("ProfileConnectionStateChanged. address=", str13, " state=", str23, " profileId=");
                sbM2.append(int12);
                return sbM2.toString();
        }
    }
}
