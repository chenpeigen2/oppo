package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DynamicColor$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ Function f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Function function = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        return Double.valueOf(function.apply(dynamicScheme) != null ? ((DynamicColor) function.apply(dynamicScheme)).getTone(dynamicScheme) : 50.0d);
    }
}
