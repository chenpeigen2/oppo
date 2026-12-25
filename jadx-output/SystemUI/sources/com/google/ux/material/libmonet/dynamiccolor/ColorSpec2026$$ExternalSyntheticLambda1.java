package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2026$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2026$$ExternalSyntheticLambda1(int i) {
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
                    return Double.valueOf(dynamicScheme.isDark ? 6.0d : 96.0d);
                }
                return Double.valueOf(0.0d);
            case 1:
                return dynamicScheme.primaryPalette;
            case 2:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 3:
                return dynamicScheme.secondaryPalette;
            case 4:
                boolean z = dynamicScheme.isDark;
                TonalPalette tonalPalette = dynamicScheme.secondaryPalette;
                return Double.valueOf(z ? MathUtils.clampDouble(20.0d, 49.0d, ColorSpec2026.findBestToneForChroma(tonalPalette.getHue(), tonalPalette.getChroma(), 0.0d, false)) : MathUtils.clampDouble(61.0d, 90.0d, ColorSpec2026.findBestToneForChroma(tonalPalette.getHue(), 1.0d * tonalPalette.getChroma(), 100.0d, true)));
            case 5:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 6:
                return dynamicScheme.neutralPalette;
            case 7:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 15.0d : 90.0d);
                }
                return Double.valueOf(0.0d);
            case 8:
                return dynamicScheme.variant == variant ? Double.valueOf(1.7d) : Double.valueOf(0.0d);
            case 9:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 10:
                return dynamicScheme.secondaryPalette;
            case 11:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 12:
                return dynamicScheme.primaryPalette;
            case 13:
                return Double.valueOf(dynamicScheme.sourceColorHct.getChroma() <= 12.0d ? dynamicScheme.isDark ? 80.0d : 40.0d : dynamicScheme.sourceColorHct.getTone());
            case 14:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 15:
                return dynamicScheme.primaryPalette;
            case 16:
                boolean z2 = dynamicScheme.isDark;
                Hct hct = dynamicScheme.sourceColorHct;
                if (z2 || hct.getChroma() > 12.0d) {
                    return Double.valueOf(hct.getTone() > 55.0d ? MathUtils.clampDouble(61.0d, 90.0d, hct.getTone()) : MathUtils.clampDouble(30.0d, 49.0d, hct.getTone()));
                }
                return Double.valueOf(90.0d);
            case 17:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 18:
                return dynamicScheme.neutralPalette;
            case 19:
                return dynamicScheme.variant == variant ? Double.valueOf(1.25d) : Double.valueOf(0.0d);
            case 20:
                return ColorSpec2026.getContrastCurve(7.0d);
            case 21:
                return dynamicScheme.tertiaryPalette;
            case 22:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 23:
                return dynamicScheme.tertiaryPalette;
            case 24:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 25:
                return dynamicScheme.neutralPalette;
            case 26:
                return dynamicScheme.variant == variant ? Double.valueOf(1.7d) : Double.valueOf(0.0d);
            case 27:
                return dynamicScheme.neutralPalette;
            case 28:
                return ColorSpec2026.getContrastCurve(3.0d);
            default:
                return dynamicScheme.errorPalette;
        }
    }
}
