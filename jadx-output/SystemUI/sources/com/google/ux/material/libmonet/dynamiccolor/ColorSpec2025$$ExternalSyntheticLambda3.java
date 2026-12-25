package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda3 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Variant variant = Variant.TONAL_SPOT;
        Variant variant2 = Variant.NEUTRAL;
        Variant variant3 = Variant.EXPRESSIVE;
        Variant variant4 = Variant.VIBRANT;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.PHONE;
        switch (i) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                Variant variant5 = dynamicScheme.variant;
                TonalPalette tonalPalette = dynamicScheme.primaryPalette;
                boolean z = dynamicScheme.isDark;
                DynamicScheme.Platform platform3 = dynamicScheme.f131platform;
                if (variant5 == variant2) {
                    if (platform3 == platform2) {
                        return Double.valueOf(z ? 80.0d : 40.0d);
                    }
                    return Double.valueOf(90.0d);
                }
                if (variant5 == variant) {
                    return platform3 == platform2 ? z ? Double.valueOf(80.0d) : Double.valueOf(ColorSpec2025.tMaxC(tonalPalette)) : Double.valueOf(ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d));
                }
                if (variant5 == variant3) {
                    if (platform3 == platform2) {
                        return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette, 0.0d, Hct.isYellow(tonalPalette.getHue()) ? 25.0d : Hct.isCyan(tonalPalette.getHue()) ? 88.0d : 98.0d, 1.0d));
                    }
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette));
                }
                if (platform3 == platform2) {
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette, 0.0d, Hct.isCyan(tonalPalette.getHue()) ? 88.0d : 98.0d, 1.0d));
                }
                return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette));
            case 2:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(4.5d) : ColorSpec2025.getContrastCurve(7.0d);
            case 3:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 4:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 5:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 6:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            case 7:
                return ((DynamicScheme) obj).neutralPalette;
            case 8:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 9:
                return ((DynamicScheme) obj).neutralPalette;
            case 10:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                return dynamicScheme2.f131platform == platform2 ? dynamicScheme2.isDark ? Double.valueOf(6.0d) : Hct.isYellow(dynamicScheme2.neutralPalette.getHue()) ? Double.valueOf(98.0d) : dynamicScheme2.variant == variant4 ? Double.valueOf(95.0d) : Double.valueOf(96.0d) : Double.valueOf(15.0d);
            case 11:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                if (dynamicScheme3.f131platform == platform2) {
                    Variant variant6 = dynamicScheme3.variant;
                    if (variant6 == variant2) {
                        return Double.valueOf(1.3d);
                    }
                    if (variant6 == variant) {
                        return Double.valueOf(1.25d);
                    }
                    if (variant6 == variant3) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme3.neutralPalette.getHue()) ? 1.3d : 1.15d);
                    }
                    if (variant6 == variant4) {
                        return Double.valueOf(1.08d);
                    }
                }
                return Double.valueOf(1.0d);
            case 12:
                return ((DynamicScheme) obj).errorPalette;
            case 13:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(4.5d) : ColorSpec2025.getContrastCurve(7.0d);
            case 14:
                return ((DynamicScheme) obj).primaryPalette;
            case 15:
                return Double.valueOf(ColorSpec2025.tMaxC(((DynamicScheme) obj).primaryPalette));
            case 16:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            case 17:
                return ((DynamicScheme) obj).neutralPalette;
            case 18:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 0.0d : 100.0d);
            case 19:
                return ((DynamicScheme) obj).neutralPalette;
            case 20:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                return dynamicScheme4.isDark ? Double.valueOf(15.0d) : Hct.isYellow(dynamicScheme4.neutralPalette.getHue()) ? Double.valueOf(92.0d) : dynamicScheme4.variant == variant4 ? Double.valueOf(88.0d) : Double.valueOf(90.0d);
            case 21:
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                Variant variant7 = dynamicScheme5.variant;
                if (variant7 == variant2) {
                    return Double.valueOf(2.2d);
                }
                if (variant7 == variant) {
                    return Double.valueOf(1.7d);
                }
                if (variant7 == variant3) {
                    return Double.valueOf(Hct.isYellow(dynamicScheme5.neutralPalette.getHue()) ? 2.3d : 1.6d);
                }
                return variant7 == variant4 ? Double.valueOf(1.29d) : Double.valueOf(1.0d);
            case 22:
                return ((DynamicScheme) obj).secondaryPalette;
            case 23:
                return ((DynamicScheme) obj).secondaryPalette;
            case 24:
                DynamicScheme dynamicScheme6 = (DynamicScheme) obj;
                DynamicScheme.Platform platform4 = dynamicScheme6.f131platform;
                boolean z2 = dynamicScheme6.isDark;
                if (platform4 == DynamicScheme.Platform.WATCH) {
                    return Double.valueOf(30.0d);
                }
                Variant variant8 = dynamicScheme6.variant;
                if (variant8 == variant4) {
                    TonalPalette tonalPalette2 = dynamicScheme6.secondaryPalette;
                    return Double.valueOf(z2 ? ColorSpec2025.tMinC(tonalPalette2, 30.0d, 40.0d) : ColorSpec2025.tMaxC(tonalPalette2, 84.0d, 90.0d, 1.0d));
                }
                if (variant8 == variant3) {
                    return Double.valueOf(z2 ? 15.0d : ColorSpec2025.tMaxC(dynamicScheme6.secondaryPalette, 90.0d, 95.0d, 1.0d));
                }
                return Double.valueOf(z2 ? 25.0d : 90.0d);
            case 25:
                DynamicScheme dynamicScheme7 = (DynamicScheme) obj;
                if (dynamicScheme7.f131platform != platform2 || dynamicScheme7.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 26:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 27:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 28:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                return ColorSpec2025.getContrastCurve(7.0d);
        }
    }
}
