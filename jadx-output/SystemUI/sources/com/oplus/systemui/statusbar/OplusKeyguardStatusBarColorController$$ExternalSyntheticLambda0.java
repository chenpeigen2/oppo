package com.oplus.systemui.statusbar;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusKeyguardStatusBarColorController$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        return Boolean.valueOf(0.0f <= fFloatValue && fFloatValue <= 20.0f && 90.0f <= fFloatValue2 && fFloatValue2 <= 100.0f);
    }
}
