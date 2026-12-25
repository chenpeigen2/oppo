package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2026$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2026$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Variant variant = Variant.CMF;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                return dynamicScheme.neutralPalette;
            case 1:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 0.0d : 100.0d);
                }
                return Double.valueOf(0.0d);
            case 2:
                return dynamicScheme.tertiaryPalette;
            case 3:
                Hct hct = dynamicScheme.sourceColorHctList.size() > 1 ? (Hct) dynamicScheme.sourceColorHctList.get(1) : dynamicScheme.sourceColorHct;
                return Double.valueOf(hct.getTone() > 55.0d ? MathUtils.clampDouble(61.0d, 90.0d, hct.getTone()) : MathUtils.clampDouble(20.0d, 49.0d, hct.getTone()));
            case 4:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 5:
                return dynamicScheme.secondaryPalette;
            case 6:
                return ColorSpec2026.getContrastCurve(7.0d);
            case 7:
                return dynamicScheme.errorPalette;
            case 8:
                boolean z = dynamicScheme.isDark;
                TonalPalette tonalPalette = dynamicScheme.errorPalette;
                return Double.valueOf(z ? MathUtils.clampDouble(0.0d, 100.0d, ColorSpec2026.findBestToneForChroma(tonalPalette.getHue(), tonalPalette.getChroma(), 0.0d, false)) : MathUtils.clampDouble(0.0d, 100.0d, ColorSpec2026.findBestToneForChroma(tonalPalette.getHue(), tonalPalette.getChroma() * 1.0d, 100.0d, true)));
            case 9:
                return dynamicScheme.primaryPalette;
            case 10:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 11:
                return dynamicScheme.primaryPalette;
            case 12:
                return ColorSpec2026.getContrastCurve(6.0d);
            case 13:
                return dynamicScheme.neutralPalette;
            case 14:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 4.0d : 87.0d);
                }
                return Double.valueOf(0.0d);
            case 15:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 1.0d : 1.7d);
                }
                return Double.valueOf(0.0d);
            case 16:
                return dynamicScheme.neutralPalette;
            case 17:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 18.0d : 98.0d);
                }
                return Double.valueOf(0.0d);
            case 18:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 1.7d : 1.0d);
                }
                return Double.valueOf(0.0d);
            case 19:
                return dynamicScheme.primaryPalette;
            case 20:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 21:
                return dynamicScheme.secondaryPalette;
            case 22:
                boolean z2 = dynamicScheme.isDark;
                TonalPalette tonalPalette2 = dynamicScheme.secondaryPalette;
                return Double.valueOf(z2 ? MathUtils.clampDouble(0.0d, 100.0d, ColorSpec2026.findBestToneForChroma(tonalPalette2.getHue(), tonalPalette2.getChroma(), 0.0d, false)) : MathUtils.clampDouble(0.0d, 100.0d, ColorSpec2026.findBestToneForChroma(tonalPalette2.getHue(), tonalPalette2.getChroma() * 1.0d, 100.0d, true)));
            case 23:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 24:
                return dynamicScheme.primaryPalette;
            case 25:
                return ColorSpec2026.getContrastCurve(7.0d);
            case 26:
                return dynamicScheme.tertiaryPalette;
            case 27:
                return ColorSpec2026.getContrastCurve(6.0d);
            case 28:
                return dynamicScheme.errorPalette;
            default:
                return ColorSpec2026.getContrastCurve(6.0d);
        }
    }
}
