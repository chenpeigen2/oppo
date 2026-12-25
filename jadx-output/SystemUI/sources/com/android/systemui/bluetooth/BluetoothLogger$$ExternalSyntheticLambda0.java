package com.android.systemui.bluetooth;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BluetoothLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("DeviceAdded. address=", logMessage.getStr1());
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("DeviceConnectionStateChanged. address=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("ActiveDeviceChanged. address=", logMessage.getStr1(), " profileId=", logMessage.getInt1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("DeviceDeleted. address=", logMessage.getStr1());
            case 4:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ProfileConnectionStateChanged. address=", str1, " state=", str2, " profileId=");
                sbM.append(int1);
                return sbM.toString();
            case 5:
                return CursorUtil$$ExternalSyntheticOutline0.m("AclConnectionStateChanged. address=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("BluetoothStateChanged. state=", logMessage.getStr1());
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("DeviceBondStateChanged. address=", logMessage.getStr1(), " state=", logMessage.getInt1());
            case 8:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Connection status: maxConnectionState=", logMessage.getInt1(), ", connectedDevices=", logMessage.getStr1());
            default:
                return "DeviceAttributesChanged.";
        }
    }
}
