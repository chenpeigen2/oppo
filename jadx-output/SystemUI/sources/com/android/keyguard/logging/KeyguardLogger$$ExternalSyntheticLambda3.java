package com.android.keyguard.logging;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardLogger$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ KeyguardLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        return FileProvider$$ExternalSyntheticOutline0.m("keyguardSwitchIndication ", this.f$0.getKeyguardSwitchIndicationNonSensitiveLog(logMessage.getInt1(), logMessage.getStr1()));
    }
}
