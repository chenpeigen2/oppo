package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda11 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2021 f$0;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Variant variant = Variant.MONOCHROME;
        TonePolarity tonePolarity = TonePolarity.NEARER;
        TonePolarity tonePolarity2 = TonePolarity.LIGHTER;
        switch (i) {
            case 0:
                ColorSpec2021 colorSpec2021 = this.f$0;
                return new ToneDeltaPair(colorSpec2021.tertiaryContainer(), colorSpec2021.tertiary(), tonePolarity, false);
            case 1:
                return this.f$0.secondaryFixedDim();
            case 2:
                return this.f$0.secondaryFixed();
            case 3:
                ColorSpec2021 colorSpec20212 = this.f$0;
                return new ToneDeltaPair(colorSpec20212.tertiaryFixed(), colorSpec20212.tertiaryFixedDim(), tonePolarity2, true);
            case 4:
                ColorSpec2021 colorSpec20213 = this.f$0;
                return new ToneDeltaPair(colorSpec20213.errorContainer(), colorSpec20213.error(), tonePolarity, false);
            case 5:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean z = dynamicScheme.isDark;
                TonalPalette tonalPalette = dynamicScheme.secondaryPalette;
                double d = z ? 30.0d : 90.0d;
                if (dynamicScheme.variant == variant) {
                    return Double.valueOf(z ? 30.0d : 85.0d);
                }
                if (!ColorSpec2021.isFidelity(dynamicScheme)) {
                    return Double.valueOf(d);
                }
                double hue = tonalPalette.getHue();
                double chroma = tonalPalette.getChroma();
                boolean z2 = dynamicScheme.isDark;
                Hct hctFrom = Hct.from(hue, chroma, d);
                if (hctFrom.getChroma() < chroma) {
                    Hct hct = hctFrom;
                    double chroma2 = hctFrom.getChroma();
                    while (hct.getChroma() < chroma) {
                        double d2 = d + (!z2 ? -1.0d : 1.0d);
                        Hct hctFrom2 = Hct.from(hue, chroma, d2);
                        if (chroma2 <= hctFrom2.getChroma() && Math.abs(hctFrom2.getChroma() - chroma) >= 0.4d) {
                            if (Math.abs(hctFrom2.getChroma() - chroma) < Math.abs(hct.getChroma() - chroma)) {
                                hct = hctFrom2;
                            }
                            chroma2 = Math.max(chroma2, hctFrom2.getChroma());
                            d = d2;
                        } else {
                            d = d2;
                        }
                    }
                }
                return Double.valueOf(d);
            case 6:
                ColorSpec2021 colorSpec20214 = this.f$0;
                return new ToneDeltaPair(colorSpec20214.secondaryContainer(), colorSpec20214.secondary(), tonePolarity, false);
            case 7:
                ColorSpec2021 colorSpec20215 = this.f$0;
                return new ToneDeltaPair(colorSpec20215.primaryFixed(), colorSpec20215.primaryFixedDim(), tonePolarity2, true);
            case 8:
                return this.f$0.primaryFixedDim();
            case 9:
                return this.f$0.primaryFixed();
            case 10:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                if (ColorSpec2021.isFidelity(dynamicScheme2)) {
                    return Double.valueOf(dynamicScheme2.sourceColorHct.getTone());
                }
                Variant variant2 = dynamicScheme2.variant;
                boolean z3 = dynamicScheme2.isDark;
                if (variant2 == variant) {
                    return Double.valueOf(z3 ? 85.0d : 25.0d);
                }
                return Double.valueOf(z3 ? 30.0d : 90.0d);
            case 11:
                ColorSpec2021 colorSpec20216 = this.f$0;
                return new ToneDeltaPair(colorSpec20216.primaryContainer(), colorSpec20216.primary(), tonePolarity, false);
            case 12:
                ColorSpec2021 colorSpec20217 = this.f$0;
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                if (ColorSpec2021.isFidelity(dynamicScheme3)) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) colorSpec20217.primaryContainer().tone.apply(dynamicScheme3)).doubleValue(), 4.5d));
                }
                Variant variant3 = dynamicScheme3.variant;
                boolean z4 = dynamicScheme3.isDark;
                if (variant3 == variant) {
                    return Double.valueOf(z4 ? 0.0d : 100.0d);
                }
                return Double.valueOf(z4 ? 90.0d : 30.0d);
            case 13:
                return this.f$0.primaryContainer();
            case 14:
                return this.f$0.secondaryFixedDim();
            case 15:
                return this.f$0.secondaryFixed();
            case 16:
                return this.f$0.error();
            case 17:
                ColorSpec2021 colorSpec20218 = this.f$0;
                return new ToneDeltaPair(colorSpec20218.secondaryFixed(), colorSpec20218.secondaryFixedDim(), tonePolarity2, true);
            case 18:
                ColorSpec2021 colorSpec20219 = this.f$0;
                return new ToneDeltaPair(colorSpec20219.primaryContainer(), colorSpec20219.primary(), tonePolarity, false);
            case 19:
                ColorSpec2021 colorSpec202110 = this.f$0;
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme4);
                boolean z5 = dynamicScheme4.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z5 ? 90.0d : 10.0d);
                }
                if (ColorSpec2021.isFidelity(dynamicScheme4)) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) colorSpec202110.secondaryContainer().tone.apply(dynamicScheme4)).doubleValue(), 4.5d));
                }
                return Double.valueOf(z5 ? 90.0d : 30.0d);
            case 20:
                return this.f$0.secondaryContainer();
            case 21:
                ColorSpec2021 colorSpec202111 = this.f$0;
                return new ToneDeltaPair(colorSpec202111.primaryFixed(), colorSpec202111.primaryFixedDim(), tonePolarity2, true);
            case 22:
                return this.f$0.inverseSurface();
            case 23:
                return this.f$0.primaryFixedDim();
            case 24:
                return this.f$0.primaryFixed();
            case 25:
                ColorSpec2021 colorSpec202112 = this.f$0;
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                boolean zIsMonochrome2 = ColorSpec2021.isMonochrome(dynamicScheme5);
                boolean z6 = dynamicScheme5.isDark;
                if (zIsMonochrome2) {
                    return Double.valueOf(z6 ? 0.0d : 100.0d);
                }
                if (ColorSpec2021.isFidelity(dynamicScheme5)) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) colorSpec202112.tertiaryContainer().tone.apply(dynamicScheme5)).doubleValue(), 4.5d));
                }
                return Double.valueOf(z6 ? 90.0d : 30.0d);
            case 26:
                return this.f$0.tertiaryContainer();
            case 27:
                ColorSpec2021 colorSpec202113 = this.f$0;
                return new ToneDeltaPair(colorSpec202113.secondaryFixed(), colorSpec202113.secondaryFixedDim(), tonePolarity2, true);
            case 28:
                return this.f$0.inverseSurface();
            default:
                return this.f$0.errorContainer();
        }
    }
}
