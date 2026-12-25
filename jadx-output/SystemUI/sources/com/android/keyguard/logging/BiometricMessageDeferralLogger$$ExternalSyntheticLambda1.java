package com.android.keyguard.logging;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BiometricMessageDeferralLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("frameProcessed acquiredInfo=", int1, int2, " totalFrames=", " messageToShowOnTimeout=");
                sbM.append(str1);
                return sbM.toString();
            case 1:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "frameIgnored acquiredInfo=");
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("updateMessage acquiredInfo=", logMessage.getInt1(), " helpString=", logMessage.getStr1());
        }
    }
}
