package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2026$$ExternalSyntheticLambda4 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2026$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Variant variant = Variant.CMF;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                return dynamicScheme.variant == variant ? Double.valueOf(1.7d) : Double.valueOf(0.0d);
            case 1:
                return ColorSpec2026.getContrastCurve(6.0d);
            case 2:
                return dynamicScheme.neutralPalette;
            case 3:
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(dynamicScheme.isDark ? 9.0d : 94.0d);
                }
                return Double.valueOf(0.0d);
            case 4:
                return dynamicScheme.variant == variant ? Double.valueOf(1.4d) : Double.valueOf(0.0d);
            case 5:
                return dynamicScheme.tertiaryPalette;
            case 6:
                return ColorSpec2026.getContrastCurve(7.0d);
            case 7:
                return dynamicScheme.errorPalette;
            case 8:
                TonalPalette tonalPalette = dynamicScheme.errorPalette;
                return Double.valueOf(MathUtils.clampDouble(0.0d, 100.0d, ColorSpec2026.findBestToneForChroma(tonalPalette.getHue(), 1.0d * tonalPalette.getChroma(), 100.0d, true)));
            case 9:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 10:
                return dynamicScheme.tertiaryPalette;
            case 11:
                if (dynamicScheme.contrastLevel > 0.0d) {
                    return ColorSpec2026.getContrastCurve(1.5d);
                }
                return null;
            case 12:
                return dynamicScheme.tertiaryPalette;
            case 13:
                return Double.valueOf(dynamicScheme.sourceColorHctList.size() > 1 ? ((Hct) dynamicScheme.sourceColorHctList.get(1)).getTone() : dynamicScheme.sourceColorHct.getTone());
            case 14:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 15:
                return dynamicScheme.primaryPalette;
            case 16:
                return ColorSpec2026.getContrastCurve(6.0d);
            case 17:
                return dynamicScheme.neutralPalette;
            case 18:
                return dynamicScheme.isDark ? ColorSpec2026.getContrastCurve(6.0d) : ColorSpec2026.getContrastCurve(4.5d);
            case 19:
                return dynamicScheme.variant == variant ? Double.valueOf(1.7d) : Double.valueOf(0.0d);
            case 20:
                return dynamicScheme.isDark ? ColorSpec2026.getContrastCurve(11.0d) : ColorSpec2026.getContrastCurve(9.0d);
            case 21:
                return dynamicScheme.secondaryPalette;
            case 22:
                return ColorSpec2026.getContrastCurve(4.5d);
            case 23:
                return dynamicScheme.neutralPalette;
            case 24:
                return Double.valueOf(dynamicScheme.isDark ? 98.0d : 4.0d);
            case 25:
                return dynamicScheme.variant == variant ? Double.valueOf(1.7d) : Double.valueOf(0.0d);
            case 26:
                return dynamicScheme.tertiaryPalette;
            case 27:
                return dynamicScheme.neutralPalette;
            case 28:
                return ColorSpec2026.getContrastCurve(6.0d);
            default:
                return dynamicScheme.secondaryPalette;
        }
    }
}
