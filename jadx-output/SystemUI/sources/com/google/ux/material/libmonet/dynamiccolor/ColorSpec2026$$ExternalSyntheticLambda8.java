package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2026$$ExternalSyntheticLambda8 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2026$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Variant variant = Variant.CMF;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 12.0d : 92.0d);
                }
                return Double.valueOf(0.0d);
            case 1:
                return ColorSpec2026.getContrastCurve(6.0d);
            case 2:
                return dynamicScheme.secondaryPalette;
            case 3:
                return ColorSpec2026.getContrastCurve(6.0d);
            case 4:
                return dynamicScheme.neutralPalette;
            case 5:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 4.0d : 98.0d);
                }
                return Double.valueOf(0.0d);
            case 6:
                return dynamicScheme.neutralPalette;
            case 7:
                return dynamicScheme.variant == variant ? Double.valueOf(1.7d) : Double.valueOf(0.0d);
            case 8:
                return ColorSpec2026.getContrastCurve(1.5d);
            case 9:
                return dynamicScheme.secondaryPalette;
            case 10:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 11:
                return dynamicScheme.neutralPalette;
            default:
                return dynamicScheme.variant == variant ? Double.valueOf(1.5d) : Double.valueOf(0.0d);
        }
    }
}
