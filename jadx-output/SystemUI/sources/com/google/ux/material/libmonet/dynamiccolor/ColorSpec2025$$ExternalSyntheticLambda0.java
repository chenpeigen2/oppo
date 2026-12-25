package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double d;
        double dTMaxC;
        double dTMaxC2;
        int i = this.$r8$classId;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.WATCH;
        Variant variant = Variant.EXPRESSIVE;
        Variant variant2 = Variant.TONAL_SPOT;
        Variant variant3 = Variant.NEUTRAL;
        Variant variant4 = Variant.VIBRANT;
        DynamicScheme.Platform platform3 = DynamicScheme.Platform.PHONE;
        switch (i) {
            case 0:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            case 2:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                if (dynamicScheme.f131platform == platform3) {
                    Variant variant5 = dynamicScheme.variant;
                    if (variant5 == variant3) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant5 == variant2) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant5 == variant) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.getHue()) ? dynamicScheme.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case 3:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                return dynamicScheme2.f131platform == platform3 ? dynamicScheme2.isDark ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(4.5d) : ColorSpec2025.getContrastCurve(7.0d);
            case 4:
                return ((DynamicScheme) obj).secondaryPalette;
            case 5:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 6:
                return ((DynamicScheme) obj).secondaryPalette;
            case 7:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 8:
                return ((DynamicScheme) obj).neutralPalette;
            case 9:
                return ((DynamicScheme) obj).neutralPalette;
            case 10:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                return dynamicScheme3.f131platform == platform3 ? dynamicScheme3.isDark ? Double.valueOf(12.0d) : Hct.isYellow(dynamicScheme3.neutralPalette.getHue()) ? Double.valueOf(94.0d) : dynamicScheme3.variant == variant4 ? Double.valueOf(90.0d) : Double.valueOf(92.0d) : Double.valueOf(25.0d);
            case 11:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                if (dynamicScheme4.f131platform == platform3) {
                    Variant variant6 = dynamicScheme4.variant;
                    if (variant6 == variant3) {
                        return Double.valueOf(1.9d);
                    }
                    if (variant6 == variant2) {
                        return Double.valueOf(1.5d);
                    }
                    if (variant6 == variant) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme4.neutralPalette.getHue()) ? 1.95d : 1.45d);
                    }
                    if (variant6 == variant4) {
                        return Double.valueOf(1.22d);
                    }
                }
                return Double.valueOf(1.0d);
            case 12:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 13:
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                DynamicScheme.Platform platform4 = dynamicScheme5.f131platform;
                boolean z = dynamicScheme5.isDark;
                Variant variant7 = dynamicScheme5.variant;
                if (platform4 == platform2) {
                    TonalPalette tonalPalette = dynamicScheme5.tertiaryPalette;
                    return Double.valueOf(variant7 == variant2 ? ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette));
                }
                if (variant7 != variant && variant7 != variant4) {
                    TonalPalette tonalPalette2 = dynamicScheme5.tertiaryPalette;
                    return Double.valueOf(z ? ColorSpec2025.tMaxC(tonalPalette2, 0.0d, 98.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette2));
                }
                TonalPalette tonalPalette3 = dynamicScheme5.tertiaryPalette;
                if (Hct.isCyan(tonalPalette3.getHue())) {
                    d = 88.0d;
                } else {
                    d = z ? 98 : 100;
                }
                return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette3, 0.0d, d, 1.0d));
            case 14:
                return ((DynamicScheme) obj).f131platform == platform3 ? ColorSpec2025.getContrastCurve(4.5d) : ColorSpec2025.getContrastCurve(7.0d);
            case 15:
                return ((DynamicScheme) obj).secondaryPalette;
            case 16:
                DynamicScheme dynamicScheme6 = (DynamicScheme) obj;
                DynamicScheme.Platform platform5 = dynamicScheme6.f131platform;
                TonalPalette tonalPalette4 = dynamicScheme6.secondaryPalette;
                boolean z2 = dynamicScheme6.isDark;
                Variant variant8 = dynamicScheme6.variant;
                if (platform5 == platform2) {
                    return Double.valueOf(variant8 != variant3 ? ColorSpec2025.tMaxC(tonalPalette4, 0.0d, 90.0d, 1.0d) : 90.0d);
                }
                if (variant8 == variant3) {
                    return Double.valueOf(z2 ? ColorSpec2025.tMinC(tonalPalette4, 0.0d, 98.0d) : ColorSpec2025.tMaxC(tonalPalette4));
                }
                if (variant8 == variant4) {
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4, 0.0d, z2 ? 90.0d : 98.0d, 1.0d));
                }
                return Double.valueOf(z2 ? 80.0d : ColorSpec2025.tMaxC(tonalPalette4));
            case 17:
                DynamicScheme dynamicScheme7 = (DynamicScheme) obj;
                return dynamicScheme7.f131platform == platform3 ? dynamicScheme7.isDark ? Double.valueOf(9.0d) : Hct.isYellow(dynamicScheme7.neutralPalette.getHue()) ? Double.valueOf(96.0d) : dynamicScheme7.variant == variant4 ? Double.valueOf(92.0d) : Double.valueOf(94.0d) : Double.valueOf(20.0d);
            case 18:
                return ((DynamicScheme) obj).f131platform == platform3 ? ColorSpec2025.getContrastCurve(4.5d) : ColorSpec2025.getContrastCurve(7.0d);
            case 19:
                return ((DynamicScheme) obj).errorPalette;
            case 20:
                return ((DynamicScheme) obj).f131platform == platform3 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            case 21:
                return ((DynamicScheme) obj).primaryPalette;
            case 22:
                return ((DynamicScheme) obj).f131platform == platform3 ? ColorSpec2025.getContrastCurve(6.0d) : ColorSpec2025.getContrastCurve(7.0d);
            case 23:
                return ((DynamicScheme) obj).errorPalette;
            case 24:
                DynamicScheme dynamicScheme8 = (DynamicScheme) obj;
                if (dynamicScheme8.f131platform == platform3) {
                    Variant variant9 = dynamicScheme8.variant;
                    if (variant9 == variant3) {
                        return Double.valueOf(1.6d);
                    }
                    if (variant9 == variant2) {
                        return Double.valueOf(1.4d);
                    }
                    if (variant9 == variant) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme8.neutralPalette.getHue()) ? 1.6d : 1.3d);
                    }
                    if (variant9 == variant4) {
                        return Double.valueOf(1.15d);
                    }
                }
                return Double.valueOf(1.0d);
            case 25:
                DynamicScheme dynamicScheme9 = (DynamicScheme) obj;
                DynamicScheme.Platform platform6 = dynamicScheme9.f131platform;
                TonalPalette tonalPalette5 = dynamicScheme9.errorPalette;
                if (platform6 == platform3) {
                    return Double.valueOf(dynamicScheme9.isDark ? ColorSpec2025.tMinC(tonalPalette5, 0.0d, 98.0d) : ColorSpec2025.tMaxC(tonalPalette5));
                }
                return Double.valueOf(ColorSpec2025.tMinC(tonalPalette5, 0.0d, 100.0d));
            case 26:
                return ((DynamicScheme) obj).f131platform == platform3 ? ColorSpec2025.getContrastCurve(4.5d) : ColorSpec2025.getContrastCurve(7.0d);
            case 27:
                return ((DynamicScheme) obj).primaryPalette;
            case 28:
                DynamicScheme dynamicScheme10 = (DynamicScheme) obj;
                DynamicScheme.Platform platform7 = dynamicScheme10.f131platform;
                boolean z3 = dynamicScheme10.isDark;
                if (platform7 == platform2) {
                    return Double.valueOf(30.0d);
                }
                Variant variant10 = dynamicScheme10.variant;
                if (variant10 == variant3) {
                    return Double.valueOf(z3 ? 30.0d : 90.0d);
                }
                TonalPalette tonalPalette6 = dynamicScheme10.primaryPalette;
                if (variant10 == variant2) {
                    return Double.valueOf(z3 ? ColorSpec2025.tMinC(tonalPalette6, 35.0d, 93.0d) : ColorSpec2025.tMaxC(tonalPalette6, 0.0d, 90.0d, 1.0d));
                }
                if (variant10 == variant) {
                    if (z3) {
                        dTMaxC2 = ColorSpec2025.tMaxC(tonalPalette6, 30.0d, 93.0d, 1.0d);
                    } else {
                        dTMaxC2 = ColorSpec2025.tMaxC(tonalPalette6, 78.0d, Hct.isCyan(tonalPalette6.getHue()) ? 88.0d : 90.0d, 1.0d);
                    }
                    return Double.valueOf(dTMaxC2);
                }
                if (z3) {
                    dTMaxC = ColorSpec2025.tMinC(tonalPalette6, 66.0d, 93.0d);
                } else {
                    dTMaxC = ColorSpec2025.tMaxC(tonalPalette6, 66.0d, Hct.isCyan(tonalPalette6.getHue()) ? 88.0d : 93.0d, 1.0d);
                }
                return Double.valueOf(dTMaxC);
            default:
                DynamicScheme dynamicScheme11 = (DynamicScheme) obj;
                if (dynamicScheme11.f131platform != platform3 || dynamicScheme11.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
        }
    }
}
