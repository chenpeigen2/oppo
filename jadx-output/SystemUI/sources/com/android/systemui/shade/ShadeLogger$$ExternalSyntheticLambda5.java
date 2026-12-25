package com.android.systemui.shade;

import com.android.systemui.log.core.LogMessage;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ Boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Boolean bool = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "SHADE TOUCH REROUTED";
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            str = "SHADE TOUCH BLOCKED";
        } else {
            if (bool != null) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            str = "SHADE TOUCH DISPATCHED";
        }
        return str + ": eventTime=" + logMessage.getLong1() + ",downTime=" + logMessage.getLong2() + ", reason=" + logMessage.getStr1();
    }
}
