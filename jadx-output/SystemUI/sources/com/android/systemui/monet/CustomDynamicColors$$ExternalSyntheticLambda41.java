package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.ContrastCurve;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.Variant;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda41 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double d;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return dynamicScheme.neutralPalette;
            case 1:
                return Double.valueOf(dynamicScheme.isDark ? 6.0d : 98.0d);
            case 2:
                d = 0.54d;
                break;
            case 3:
                return dynamicScheme.primaryPalette;
            case 4:
                Variant variant = dynamicScheme.variant;
                com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette = dynamicScheme.primaryPalette;
                int iOrdinal = variant.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return Double.valueOf(CustomDynamicColors.tMaxC(tonalPalette, 0.0d, 100.0d));
                    }
                    if (iOrdinal != 4) {
                        return Double.valueOf(70.0d);
                    }
                }
                return Double.valueOf(CustomDynamicColors.tMaxC(tonalPalette, 0.0d, 70.0d));
            case 5:
                return new ContrastCurve(1.8d, 1.8d, 3.0d, 4.5d);
            case 6:
                return dynamicScheme.primaryPalette;
            case 7:
                return Double.valueOf(dynamicScheme.isDark ? 60.0d : 50.0d);
            case 8:
                return dynamicScheme.isDark ? new ContrastCurve(6.0d, 6.0d, 9.0d, 11.0d) : new ContrastCurve(4.0d, 4.0d, 7.0d, 8.0d);
            case 9:
                return dynamicScheme.primaryPalette;
            case 10:
                return Double.valueOf(dynamicScheme.isDark ? 20.0d : 90.0d);
            case 11:
                d = 0.5d;
                break;
            case 12:
                return dynamicScheme.primaryPalette;
            case 13:
                return Double.valueOf(dynamicScheme.isDark ? 90.0d : 40.0d);
            case 14:
                return new ContrastCurve(6.5d, 6.5d, 10.0d, 15.0d);
            case 15:
                return dynamicScheme.tertiaryPalette;
            case 16:
                return Double.valueOf(dynamicScheme.isDark ? 90.0d : 59.0d);
            case 17:
                return dynamicScheme.isDark ? new ContrastCurve(13.0d, 13.0d, 14.0d, 15.0d) : new ContrastCurve(3.0d, 3.0d, 4.5d, 6.0d);
            case 18:
                return dynamicScheme.primaryPalette;
            case 19:
                return Double.valueOf(90.0d);
            case 20:
                return new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d);
            case 21:
                return dynamicScheme.primaryPalette;
            case 22:
                d = 30.0d;
                break;
            case 23:
                return new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d);
            case 24:
                return dynamicScheme.secondaryPalette;
            case 25:
                return Double.valueOf(dynamicScheme.isDark ? 20.0d : 95.0d);
            case 26:
                return dynamicScheme.secondaryPalette;
            case 27:
                return Double.valueOf(dynamicScheme.isDark ? 98.0d : 70.0d);
            case 28:
                return dynamicScheme.isDark ? new ContrastCurve(16.0d, 16.0d, 16.5d, 17.0d) : new ContrastCurve(2.0d, 2.0d, 3.0d, 4.5d);
            default:
                return dynamicScheme.primaryPalette;
        }
        return Double.valueOf(d);
    }
}
