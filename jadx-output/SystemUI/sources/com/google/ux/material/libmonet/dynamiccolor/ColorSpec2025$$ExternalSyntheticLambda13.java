package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda13 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double d;
        int i = this.$r8$classId;
        Variant variant = Variant.TONAL_SPOT;
        Variant variant2 = Variant.NEUTRAL;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.PHONE;
        switch (i) {
            case 0:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 1:
                return ((DynamicScheme) obj).secondaryPalette;
            case 2:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                if (dynamicScheme.f131platform != platform2 || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 3:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 4:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                DynamicScheme.Platform platform3 = dynamicScheme2.f131platform;
                boolean z = dynamicScheme2.isDark;
                Variant variant3 = dynamicScheme2.variant;
                if (platform3 == DynamicScheme.Platform.WATCH) {
                    TonalPalette tonalPalette = dynamicScheme2.tertiaryPalette;
                    return Double.valueOf(variant3 == variant ? ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette));
                }
                if (variant3 == variant2) {
                    TonalPalette tonalPalette2 = dynamicScheme2.tertiaryPalette;
                    return Double.valueOf(z ? ColorSpec2025.tMaxC(tonalPalette2, 0.0d, 93.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette2, 0.0d, 96.0d, 1.0d));
                }
                TonalPalette tonalPalette3 = dynamicScheme2.tertiaryPalette;
                if (variant3 == variant) {
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette3, 0.0d, z ? 93.0d : 100.0d, 1.0d));
                }
                if (variant3 != Variant.EXPRESSIVE) {
                    return Double.valueOf(z ? ColorSpec2025.tMaxC(tonalPalette3, 0.0d, 93.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette3, 72.0d, 100.0d, 1.0d));
                }
                if (Hct.isCyan(tonalPalette3.getHue())) {
                    d = 88.0d;
                } else {
                    d = z ? 93 : 100;
                }
                return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette3, 75.0d, d, 1.0d));
            case 5:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                if (dynamicScheme3.f131platform != platform2 || dynamicScheme3.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 6:
                return ((DynamicScheme) obj).neutralPalette;
            case 7:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                return dynamicScheme4.f131platform == platform2 ? dynamicScheme4.isDark ? Double.valueOf(4.0d) : Hct.isYellow(dynamicScheme4.neutralPalette.getHue()) ? Double.valueOf(99.0d) : dynamicScheme4.variant == Variant.VIBRANT ? Double.valueOf(97.0d) : Double.valueOf(98.0d) : Double.valueOf(0.0d);
            case 8:
                return ((DynamicScheme) obj).neutralPalette;
            case 9:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 98.0d : 4.0d);
            case 10:
                return ((DynamicScheme) obj).errorPalette;
            case 11:
                return Double.valueOf(ColorSpec2025.tMinC(((DynamicScheme) obj).errorPalette, 0.0d, 100.0d));
            case 12:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 13:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 14:
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                Variant variant4 = dynamicScheme5.variant;
                TonalPalette tonalPalette4 = dynamicScheme5.tertiaryPalette;
                return variant4 == variant ? Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4, 0.0d, 90.0d, 1.0d)) : Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4));
            case 15:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 16:
                return ((DynamicScheme) obj).secondaryPalette;
            case 17:
                DynamicScheme dynamicScheme6 = (DynamicScheme) obj;
                return dynamicScheme6.variant == variant2 ? Double.valueOf(85.0d) : Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme6.secondaryPalette, 0.0d, 90.0d, 1.0d));
            case 18:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 19:
                return ((DynamicScheme) obj).primaryPalette;
            case 20:
                DynamicScheme dynamicScheme7 = (DynamicScheme) obj;
                Variant variant5 = dynamicScheme7.variant;
                if (variant5 == variant2) {
                    return Double.valueOf(85.0d);
                }
                TonalPalette tonalPalette5 = dynamicScheme7.primaryPalette;
                return variant5 == variant ? Double.valueOf(ColorSpec2025.tMaxC(tonalPalette5, 0.0d, 90.0d, 1.0d)) : Double.valueOf(ColorSpec2025.tMaxC(tonalPalette5));
            case 21:
                DynamicScheme dynamicScheme8 = (DynamicScheme) obj;
                if (dynamicScheme8.f131platform != platform2 || dynamicScheme8.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 22:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 23:
                return ((DynamicScheme) obj).primaryPalette;
            case 24:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            case 25:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 26:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            case 27:
                return ((DynamicScheme) obj).secondaryPalette;
            case 28:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            default:
                return ((DynamicScheme) obj).primaryPalette;
        }
    }
}
