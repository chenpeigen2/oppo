package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda6 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Variant variant = Variant.VIBRANT;
        Variant variant2 = Variant.EXPRESSIVE;
        Variant variant3 = Variant.TONAL_SPOT;
        Variant variant4 = Variant.NEUTRAL;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.PHONE;
        switch (i) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            case 2:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                return dynamicScheme.isDark ? Double.valueOf(18.0d) : Hct.isYellow(dynamicScheme.neutralPalette.getHue()) ? Double.valueOf(99.0d) : dynamicScheme.variant == variant ? Double.valueOf(97.0d) : Double.valueOf(98.0d);
            case 3:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                if (dynamicScheme2.isDark) {
                    Variant variant5 = dynamicScheme2.variant;
                    if (variant5 == variant4) {
                        return Double.valueOf(2.5d);
                    }
                    if (variant5 == variant3) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant5 == variant2) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme2.neutralPalette.getHue()) ? 2.7d : 1.75d);
                    }
                    if (variant5 == variant) {
                        return Double.valueOf(1.36d);
                    }
                }
                return Double.valueOf(1.0d);
            case 4:
                return ((DynamicScheme) obj).neutralPalette;
            case 5:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                if (dynamicScheme3.f131platform == platform2) {
                    Variant variant6 = dynamicScheme3.variant;
                    if (variant6 == variant4) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant6 == variant3) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant6 == variant2) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme3.neutralPalette.getHue()) ? dynamicScheme3.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case 6:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(1.5d) : ColorSpec2025.getContrastCurve(3.0d);
            case 7:
                return ((DynamicScheme) obj).errorPalette;
            case 8:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                if (dynamicScheme4.f131platform == DynamicScheme.Platform.WATCH) {
                    return Double.valueOf(30.0d);
                }
                boolean z = dynamicScheme4.isDark;
                TonalPalette tonalPalette = dynamicScheme4.errorPalette;
                return Double.valueOf(z ? ColorSpec2025.tMinC(tonalPalette, 30.0d, 93.0d) : ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d));
            case 9:
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                return dynamicScheme5.isDark ? Double.valueOf(4.0d) : Hct.isYellow(dynamicScheme5.neutralPalette.getHue()) ? Double.valueOf(90.0d) : dynamicScheme5.variant == variant ? Double.valueOf(85.0d) : Double.valueOf(87.0d);
            case 10:
                DynamicScheme dynamicScheme6 = (DynamicScheme) obj;
                if (dynamicScheme6.f131platform != platform2 || dynamicScheme6.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 11:
                return ((DynamicScheme) obj).primaryPalette;
            case 12:
                DynamicScheme dynamicScheme7 = (DynamicScheme) obj;
                if (dynamicScheme7.f131platform != platform2 || dynamicScheme7.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 13:
                return ((DynamicScheme) obj).neutralPalette;
            case 14:
                DynamicScheme dynamicScheme8 = (DynamicScheme) obj;
                if (dynamicScheme8.f131platform == platform2) {
                    Variant variant7 = dynamicScheme8.variant;
                    if (variant7 == variant4) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant7 == variant3) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant7 == variant2) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme8.neutralPalette.getHue()) ? dynamicScheme8.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case 15:
                DynamicScheme dynamicScheme9 = (DynamicScheme) obj;
                return ColorSpec2025.getContrastCurve((dynamicScheme9.isDark && dynamicScheme9.f131platform == platform2) ? 11.0d : 9.0d);
            case 16:
                DynamicScheme dynamicScheme10 = (DynamicScheme) obj;
                if (!dynamicScheme10.isDark) {
                    Variant variant8 = dynamicScheme10.variant;
                    if (variant8 == variant4) {
                        return Double.valueOf(2.5d);
                    }
                    if (variant8 == variant3) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant8 == variant2) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme10.neutralPalette.getHue()) ? 2.7d : 1.75d);
                    }
                    if (variant8 == variant) {
                        return Double.valueOf(1.36d);
                    }
                }
                return Double.valueOf(1.0d);
            case 17:
                return ((DynamicScheme) obj).secondaryPalette;
            case 18:
                return ColorSpec2025.getContrastCurve(((DynamicScheme) obj).f131platform == platform2 ? 6.0d : 7.0d);
            case 19:
                return ((DynamicScheme) obj).primaryPalette;
            case 20:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                DynamicScheme dynamicScheme11 = (DynamicScheme) obj;
                if (dynamicScheme11.f131platform == platform2) {
                    Variant variant9 = dynamicScheme11.variant;
                    if (variant9 == variant4) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant9 == variant3) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant9 == variant2) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme11.neutralPalette.getHue()) ? dynamicScheme11.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            default:
                return ((DynamicScheme) obj).f131platform == platform2 ? ColorSpec2025.getContrastCurve(3.0d) : ColorSpec2025.getContrastCurve(4.5d);
        }
    }
}
