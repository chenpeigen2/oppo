package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda6 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return Double.valueOf(dynamicScheme.tertiaryPalette.getKeyColor().getTone());
            case 1:
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme);
                boolean z = dynamicScheme.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z ? 10.0d : 90.0d);
                }
                return Double.valueOf(z ? 20.0d : 100.0d);
            case 2:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 3:
                return dynamicScheme.tertiaryPalette;
            case 4:
                return Double.valueOf(ColorSpec2021.isMonochrome(dynamicScheme) ? 100.0d : 10.0d);
            case 5:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 6:
                return dynamicScheme.tertiaryPalette;
            case 7:
                boolean zIsMonochrome2 = ColorSpec2021.isMonochrome(dynamicScheme);
                boolean z2 = dynamicScheme.isDark;
                if (zIsMonochrome2) {
                    return Double.valueOf(z2 ? 90.0d : 25.0d);
                }
                return Double.valueOf(z2 ? 80.0d : 40.0d);
            case 8:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 9:
                return dynamicScheme.tertiaryPalette;
            case 10:
                return Double.valueOf(ColorSpec2021.isMonochrome(dynamicScheme) ? 90.0d : 30.0d);
            case 11:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 12:
                return dynamicScheme.primaryPalette;
            case 13:
                return Double.valueOf(dynamicScheme.primaryPalette.getKeyColor().getTone());
            case 14:
                return dynamicScheme.secondaryPalette;
            case 15:
                return dynamicScheme.tertiaryPalette;
            case 16:
                return Double.valueOf(dynamicScheme.secondaryPalette.getKeyColor().getTone());
            case 17:
                return dynamicScheme.neutralPalette;
            case 18:
                return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
            case 19:
                return dynamicScheme.secondaryPalette;
            case 20:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
            case 21:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 22:
                return dynamicScheme.tertiaryPalette;
            case 23:
                boolean zIsMonochrome3 = ColorSpec2021.isMonochrome(dynamicScheme);
                boolean z3 = dynamicScheme.isDark;
                if (zIsMonochrome3) {
                    return Double.valueOf(z3 ? 10.0d : 90.0d);
                }
                return Double.valueOf(z3 ? 20.0d : 100.0d);
            case 24:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 25:
                return dynamicScheme.neutralVariantPalette;
            case 26:
                return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
            case 27:
                return dynamicScheme.primaryPalette;
            case 28:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
            default:
                return dynamicScheme.errorPalette;
        }
    }
}
