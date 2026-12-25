package com.android.systemui.statusbar.notification.collection.render;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ShadeViewDifferLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Moving child view ", str1, " in ", str2, " to index ");
                sbM.append(int1);
                return sbM.toString();
            case 1:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Skip detaching ", str12, " from ", str22, " isTransfer="), logMessage.getBool1(), " isParentRemoved=", logMessage.getBool2());
            case 2:
                String str13 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                String str23 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("Detach ", str13, " isTransfer=", bool1, " isParentRemoved=");
                DeviceItem$$ExternalSyntheticOutline0.m(" oldParent=", str23, " newParent=", sbM2, bool2);
                sbM2.append(str3);
                return sbM2.toString();
            case 3:
                String str14 = logMessage.getStr1();
                String str24 = logMessage.getStr2();
                int int12 = logMessage.getInt1();
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("Attaching view ", str14, " to ", str24, " at index ");
                sbM3.append(int12);
                return sbM3.toString();
            default:
                return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), " when mapping tree: ", logMessage.getStr2());
        }
    }
}
