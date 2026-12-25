package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda96 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
            case 1:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            default:
                return dynamicScheme.neutralVariantPalette;
        }
    }
}
