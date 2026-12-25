package com.android.systemui.toast;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusToastLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str3 = logMessage.getStr3();
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str3, "] Show toast for (", str1, ", ");
                sbM.append(int1);
                sbM.append("). msg='");
                sbM.append(str2);
                sbM.append("'");
                return sbM.toString();
            case 1:
                return CarZone$$ExternalSyntheticOutline0.m("[", logMessage.getStr2(), "] Hide toast for [", logMessage.getStr1(), "]");
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Orientation change for toast. msg='", logMessage.getStr1(), "' isPortrait=", logMessage.getBool1());
        }
    }
}
