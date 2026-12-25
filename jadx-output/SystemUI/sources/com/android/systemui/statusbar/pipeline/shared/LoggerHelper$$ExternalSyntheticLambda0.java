package com.android.systemui.statusbar.pipeline.shared;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LoggerHelper$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str = logMessage.getBool1() ? "Default" : "";
                int int1 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "on", str, "CapabilitiesChanged: net=", " capabilities=");
                sbM4621m.append(str1);
                return sbM4621m.toString();
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("on", logMessage.getBool1() ? "Default" : "", "Lost: net=", logMessage.getInt1());
        }
    }
}
