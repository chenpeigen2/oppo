package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dislike.DislikeAnalyzer;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda8 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2021 f$0;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        TonePolarity tonePolarity = TonePolarity.NEARER;
        switch (i) {
            case 0:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme);
                boolean z = dynamicScheme.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z ? 60.0d : 49.0d);
                }
                if (!ColorSpec2021.isFidelity(dynamicScheme)) {
                    return Double.valueOf(z ? 30.0d : 90.0d);
                }
                TonalPalette tonalPalette = dynamicScheme.tertiaryPalette;
                return Double.valueOf(DislikeAnalyzer.fixIfDisliked(Hct.from(tonalPalette.hue, tonalPalette.chroma, dynamicScheme.sourceColorHct.getTone())).getTone());
            case 1:
                return this.f$0.background();
            case 2:
                ColorSpec2021 colorSpec2021 = this.f$0;
                return new ToneDeltaPair(colorSpec2021.tertiaryFixed(), colorSpec2021.tertiaryFixedDim(), TonePolarity.LIGHTER, true);
            case 3:
                return this.f$0.secondary();
            case 4:
                return this.f$0.primary();
            case 5:
                return this.f$0.tertiaryFixedDim();
            case 6:
                return this.f$0.tertiaryFixed();
            case 7:
                ColorSpec2021 colorSpec20212 = this.f$0;
                return new ToneDeltaPair(colorSpec20212.tertiaryContainer(), colorSpec20212.tertiary(), tonePolarity, false);
            case 8:
                return this.f$0.tertiaryFixedDim();
            case 9:
                return this.f$0.tertiaryFixed();
            case 10:
                ColorSpec2021 colorSpec20213 = this.f$0;
                return new ToneDeltaPair(colorSpec20213.secondaryContainer(), colorSpec20213.secondary(), tonePolarity, false);
            case 11:
                return this.f$0.tertiary();
            case 12:
                ColorSpec2021 colorSpec20214 = this.f$0;
                return new ToneDeltaPair(colorSpec20214.errorContainer(), colorSpec20214.error(), tonePolarity, false);
            default:
                return this.f$0.highestSurface((DynamicScheme) obj);
        }
    }
}
