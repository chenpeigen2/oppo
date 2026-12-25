package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class VisualStabilityCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        boolean bool3 = logMessage.getBool3();
        boolean bool4 = logMessage.getBool4();
        String str1 = logMessage.getStr1();
        String str2 = logMessage.getStr2();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        String str3 = logMessage.getStr3();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("reorderAllowed ", "->", " from ", bool3, bool4);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str1, "=", str2, " pipelineRunAllowed ");
        KeyguardLogger$$ExternalSyntheticOutline0.m("->", " async=", sbM, bool1, bool2);
        sbM.append(str3);
        return sbM.toString();
    }
}
