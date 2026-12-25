package com.android.systemui.toast;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToastLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str2 = logMessage.getStr2();
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str2, "] Skip toast for [", str1, "] scheduled on unavailable display #");
                sbM.append(int1);
                return sbM.toString();
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Orientation change for toast. msg='", logMessage.getStr1(), "' isPortrait=", logMessage.getBool1());
            case 2:
                return CarZone$$ExternalSyntheticOutline0.m("[", logMessage.getStr2(), "] Hide toast for [", logMessage.getStr1(), "]");
            default:
                String str3 = logMessage.getStr3();
                String str12 = logMessage.getStr1();
                int int12 = logMessage.getInt1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("[", str3, "] Show toast for (", str12, ", ");
                sbM2.append(int12);
                sbM2.append("). msg='");
                sbM2.append(str22);
                sbM2.append("'");
                return sbM2.toString();
        }
    }
}
