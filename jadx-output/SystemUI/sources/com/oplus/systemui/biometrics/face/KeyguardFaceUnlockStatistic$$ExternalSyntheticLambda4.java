package com.oplus.systemui.biometrics.face;

import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda4 implements BiFunction {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        return Integer.valueOf(num.intValue() != 0 ? 1 + num.intValue() : 1);
    }
}
