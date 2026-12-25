package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return dynamicScheme.neutralPalette;
            case 1:
                return Double.valueOf(dynamicScheme.neutralVariantPalette.getKeyColor().getTone());
            case 2:
                return dynamicScheme.secondaryPalette;
            case 3:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 4:
                return dynamicScheme.neutralVariantPalette;
            case 5:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
            case 6:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 7:
                return dynamicScheme.neutralPalette;
            case 8:
                return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
            case 9:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 10:
                return dynamicScheme.tertiaryPalette;
            case 11:
                return Double.valueOf(ColorSpec2021.isMonochrome(dynamicScheme) ? 30.0d : 80.0d);
            case 12:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 13:
                return dynamicScheme.errorPalette;
            case 14:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
            case 15:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 16:
                return dynamicScheme.secondaryPalette;
            case 17:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 18:
                return dynamicScheme.primaryPalette;
            case 19:
                return Double.valueOf(ColorSpec2021.isMonochrome(dynamicScheme) ? 30.0d : 80.0d);
            case 20:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 21:
                return dynamicScheme.primaryPalette;
            case 22:
                return Double.valueOf(ColorSpec2021.isMonochrome(dynamicScheme) ? 90.0d : 30.0d);
            case 23:
                return dynamicScheme.neutralVariantPalette;
            case 24:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 25:
                return dynamicScheme.neutralVariantPalette;
            case 26:
                return Double.valueOf(dynamicScheme.isDark ? 30.0d : 80.0d);
            case 27:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 28:
                return dynamicScheme.primaryPalette;
            default:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
        }
    }
}
