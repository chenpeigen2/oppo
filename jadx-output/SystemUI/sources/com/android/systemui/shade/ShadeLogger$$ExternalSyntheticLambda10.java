package com.android.systemui.shade;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        double double1 = logMessage.getDouble1();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        StringBuilder sb = new StringBuilder();
        sb.append(str1);
        sb.append(" fraction=");
        sb.append(double1);
        sb.append(",expanded=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(",tracking=", ",dragDownPxAmount=", sb, bool1, bool2);
        sb.append(f);
        return sb.toString();
    }
}
