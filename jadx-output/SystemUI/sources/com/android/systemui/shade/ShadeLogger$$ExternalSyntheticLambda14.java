package com.android.systemui.shade;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("QS fling with type ", ((LogMessage) obj).getStr1(), ", originated from click: ", this.f$0);
    }
}
