package com.android.systemui.statusbar.notification;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RemoteInputControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str2 = logMessage.getStr2();
                String str1 = logMessage.getStr1();
                String str3 = logMessage.getStr3();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("removeRemoteInput reason: ", str2, " entry: ", str1, ", style: ");
                DeviceSettingItem$$ExternalSyntheticOutline0.m(str3, ", remoteEditImeVisible: ", ", remoteEditImeAnimatingAway: ", sbM, bool1);
                KeyguardLogger$$ExternalSyntheticOutline0.m(", isRemoteInputActiveForEntry: ", ", isRemoteInputActive: ", sbM, bool2, bool3);
                sbM.append(bool4);
                return sbM.toString();
            case 1:
                String str22 = logMessage.getStr2();
                String str12 = logMessage.getStr1();
                return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("removeRemoteInput[apply is skipped] reason: ", str22, "for entry: ", str12, ", style: "), logMessage.getStr3(), " ");
            default:
                String str23 = logMessage.getStr2();
                String str13 = logMessage.getStr1();
                String str32 = logMessage.getStr3();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("addRemoteInput reason:", str23, " entry: ", str13, ", style:");
                DeviceSettingItem$$ExternalSyntheticOutline0.m(str32, ", isAlreadyActive: ", ", isFound:", sbM2, bool12);
                sbM2.append(bool22);
                return sbM2.toString();
        }
    }
}
