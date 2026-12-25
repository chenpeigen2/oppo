package com.android.systemui.dreams.suppression;

import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        return DozeLogger$$ExternalSyntheticOutline0.m("Dream suppression updated: suppressed=", " reason=", logMessage.getStr1(), logMessage.getBool1());
    }
}
