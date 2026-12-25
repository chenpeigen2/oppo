package com.android.systemui.statusbar.events;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                int int1 = logMessage.getInt1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Scheduling event: ", str1, "(forceVisible=", bool1, ", priority=");
                sbM.append(int1);
                sbM.append(", showAnimation=");
                sbM.append(bool2);
                sbM.append(")");
                return sbM.toString();
            case 1:
                String str12 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                int int12 = logMessage.getInt1();
                boolean bool22 = logMessage.getBool2();
                String str2 = logMessage.getStr2();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("Updating current event from: ", str12, "(forceVisible=", bool12, ", priority=");
                ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(int12, ", showAnimation=", "), animationState=", sbM2, bool22);
                sbM2.append(str2);
                return sbM2.toString();
            case 2:
                String str13 = logMessage.getStr1();
                boolean bool13 = logMessage.getBool1();
                int int13 = logMessage.getInt1();
                boolean bool23 = logMessage.getBool2();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m("Notifying event: ", str13, "(forceVisible=", bool13, ", priority=");
                sbM3.append(int13);
                sbM3.append(", showAnimation=");
                sbM3.append(bool23);
                sbM3.append(")");
                return sbM3.toString();
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("AnimationState update: ", logMessage.getStr1());
            default:
                String str14 = logMessage.getStr1();
                boolean bool14 = logMessage.getBool1();
                int int14 = logMessage.getInt1();
                boolean bool24 = logMessage.getBool2();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m("Ignore event: ", str14, "(forceVisible=", bool14, ", priority=");
                sbM4.append(int14);
                sbM4.append(", showAnimation=");
                sbM4.append(bool24);
                sbM4.append(")");
                return sbM4.toString();
        }
    }
}
