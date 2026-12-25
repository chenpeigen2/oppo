package com.android.systemui.doze;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DozeLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DozeLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Pulse finish";
            case 1:
                String strReasonToString = DozeLog.reasonToString(logMessage.getInt1());
                boolean bool1 = logMessage.getBool1();
                long long1 = logMessage.getLong1();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Proximity result reason=", strReasonToString, " near=", bool1, " millis=");
                sbM.append(long1);
                return sbM.toString();
            case 2:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Screen off, why=");
            case 3:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("Pending unschedule time tick, isPending=", ", isTimeTickScheduled:", logMessage.getBool1(), logMessage.getBool2());
            case 4:
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("Fling expand=", " aboveThreshold=", " thresholdNeeded=", bool12, bool2), logMessage.getBool3(), " screenOnFromTouch=", logMessage.getBool4());
            case 5:
                return "Notification pulse";
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dozing changed dozing=", logMessage.getBool1());
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("Missed AOD time tick by ", logMessage.getStr1());
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("Pulse dropped, why=", logMessage.getStr1());
            case 9:
                String str1 = logMessage.getStr1();
                boolean bool13 = logMessage.getBool1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("Pulse-", str1, " dozing=", bool13, " pulseReason=");
                sbM2.append(str2);
                return sbM2.toString();
            case 10:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dozing=", logMessage.getBool1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Time tick requested to be scheduled, but in an invalid dozeState:", logMessage.getStr1());
        }
    }
}
