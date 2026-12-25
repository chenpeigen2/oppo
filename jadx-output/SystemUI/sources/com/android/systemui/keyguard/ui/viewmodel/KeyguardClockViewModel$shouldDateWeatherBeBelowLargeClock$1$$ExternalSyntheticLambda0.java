package com.android.systemui.keyguard.ui.viewmodel;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                boolean bool1 = logMessage.getBool1();
                int int1 = logMessage.getInt1();
                double double1 = logMessage.getDouble1();
                StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("belowLargeClock:", int1, ", Width:", ", FontScale:", bool1);
                sbM.append(double1);
                return sbM.toString();
            case 1:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "fallBelowClock:true, FontAxesWidth:");
            default:
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                int int12 = logMessage.getInt1();
                double double12 = logMessage.getDouble1();
                StringBuilder sbM2 = TextFieldImplKt$$ExternalSyntheticOutline0.m("fallBelowClock:", ", isShadeWide:", ", Width:", bool12, bool2);
                sbM2.append(int12);
                sbM2.append(", FontScale:");
                sbM2.append(double12);
                return sbM2.toString();
        }
    }
}
