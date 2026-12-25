package com.android.systemui.communal.shared.log;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalSceneLogger$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Scene change requested: " + logMessage.getStr1() + " → " + logMessage.getStr2());
        if (z) {
            sb.append(" (instant)");
        }
        sb.append(", reason: " + logMessage.getStr3());
        return sb.toString();
    }
}
