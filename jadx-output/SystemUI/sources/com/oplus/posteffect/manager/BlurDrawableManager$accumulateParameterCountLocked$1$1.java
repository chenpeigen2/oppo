package com.oplus.posteffect.manager;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final /* synthetic */ class BlurDrawableManager$accumulateParameterCountLocked$1$1 extends FunctionReferenceImpl implements Function2 {
    public static final BlurDrawableManager$accumulateParameterCountLocked$1$1 INSTANCE = new BlurDrawableManager$accumulateParameterCountLocked$1$1();

    public BlurDrawableManager$accumulateParameterCountLocked$1$1() {
        super(2, Integer.TYPE, "plus", "plus(I)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
    }

    public final Integer invoke(int i, int i2) {
        return Integer.valueOf(i + i2);
    }
}
