package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double d;
        boolean z;
        int i = this.$r8$classId;
        Variant variant = Variant.CONTENT;
        Variant variant2 = Variant.FIDELITY;
        Variant variant3 = Variant.MONOCHROME;
        switch (i) {
            case 0:
                return ((DynamicScheme) obj).secondaryPalette;
            case 1:
                return ((DynamicScheme) obj).primaryPalette;
            case 2:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 40.0d : 80.0d);
            case 3:
                return ((DynamicScheme) obj).neutralPalette;
            case 4:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 24.0d : 98.0d);
            case 5:
                return ((DynamicScheme) obj).secondaryPalette;
            case 6:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 40.0d);
            case 7:
                return ((DynamicScheme) obj).neutralPalette;
            case 8:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 6.0d : 87.0d);
            case 9:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean z2 = dynamicScheme.isDark;
                TonalPalette tonalPalette = dynamicScheme.secondaryPalette;
                double d2 = z2 ? 30.0d : 90.0d;
                Variant variant4 = dynamicScheme.variant;
                if (variant4 == variant3) {
                    return Double.valueOf(z2 ? 30.0d : 85.0d);
                }
                if (variant4 != variant2 && variant4 != variant) {
                    return Double.valueOf(d2);
                }
                double hue = tonalPalette.getHue();
                double chroma = tonalPalette.getChroma();
                boolean z3 = dynamicScheme.isDark;
                Hct hctFrom = Hct.from(hue, chroma, d2);
                if (hctFrom.getChroma() < chroma) {
                    Hct hct = hctFrom;
                    double chroma2 = hctFrom.getChroma();
                    while (hct.getChroma() < chroma) {
                        double d3 = d2 + (!z3 ? -1.0d : 1.0d);
                        Hct hctFrom2 = Hct.from(hue, chroma, d3);
                        if (chroma2 <= hctFrom2.getChroma() && Math.abs(hctFrom2.getChroma() - chroma) >= 0.4d) {
                            if (Math.abs(hctFrom2.getChroma() - chroma) < Math.abs(hct.getChroma() - chroma)) {
                                hct = hctFrom2;
                            }
                            chroma2 = Math.max(chroma2, hctFrom2.getChroma());
                            d2 = d3;
                        } else {
                            d = d3;
                        }
                    }
                    d = d2;
                } else {
                    d = d2;
                }
                return Double.valueOf(MaterialDynamicColors.performAlbers(Hct.from(tonalPalette.hue, tonalPalette.chroma, d), dynamicScheme));
            case 10:
                return ((DynamicScheme) obj).primaryPalette;
            case 11:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                Variant variant5 = dynamicScheme2.variant;
                z = variant5 == variant2 || variant5 == variant;
                Hct hct2 = dynamicScheme2.sourceColorHct;
                if (z) {
                    MaterialDynamicColors.performAlbers(hct2, dynamicScheme2);
                    hct2.getTone();
                }
                Variant variant6 = dynamicScheme2.variant;
                boolean z4 = dynamicScheme2.isDark;
                if (variant6 == variant3) {
                    return Double.valueOf(z4 ? 85.0d : 25.0d);
                }
                return Double.valueOf(z4 ? 30.0d : 90.0d);
            case 12:
                return ((DynamicScheme) obj).neutralPalette;
            case 13:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 20.0d);
            case 14:
                return ((DynamicScheme) obj).primaryPalette;
            case 15:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                z = dynamicScheme3.variant == variant3;
                boolean z5 = dynamicScheme3.isDark;
                if (z) {
                    return Double.valueOf(z5 ? 100.0d : 0.0d);
                }
                return Double.valueOf(z5 ? 80.0d : 40.0d);
        }
    }
}
