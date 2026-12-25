package com.android.systemui.keyguard.ui.viewmodel;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "runTransition: skipping ", str1, ": currentPriority=", "; config=");
                sbM4621m.append(str2);
                return sbM4621m.toString();
            case 1:
                String str12 = logMessage.getStr1();
                int int12 = logMessage.getInt1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int12, "runTransition: running ", str12, ": currentPriority=", "; config=");
                sbM4621m2.append(str22);
                return sbM4621m2.toString();
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("onTransitionPause: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("onTransitionEnd: ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("onTransitionResume: ", logMessage.getStr1());
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("onTransitionStart: ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("onTransitionCancel: ", logMessage.getStr1());
        }
    }
}
