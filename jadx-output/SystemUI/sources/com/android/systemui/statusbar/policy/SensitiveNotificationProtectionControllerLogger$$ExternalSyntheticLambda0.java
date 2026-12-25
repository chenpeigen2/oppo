package com.android.systemui.statusbar.policy;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("logPrivacyReason pkg:", logMessage.getStr1(), ", reason=", logMessage.getStr2());
            case 1:
                return DozeLogger$$ExternalSyntheticOutline0.m("Projection started - protection enabled:", ", pkg=", logMessage.getStr1(), logMessage.getBool1());
            default:
                return "Projection ended - protection disabled";
        }
    }
}
