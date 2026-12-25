package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2026$$ExternalSyntheticLambda11 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2026 f$0;

    public /* synthetic */ ColorSpec2026$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.PHONE;
        ColorSpec2026 colorSpec2026 = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                return Double.valueOf(colorSpec2026.primaryFixed().getTone(dynamicScheme));
            case 1:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 2:
                return colorSpec2026.secondaryFixed().getTone(dynamicScheme) > 57.0d ? colorSpec2026.secondaryFixedDim() : colorSpec2026.secondaryFixed();
            case 3:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 4:
                return colorSpec2026.primary();
            case 5:
                DynamicScheme dynamicSchemeFrom = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom.specVersion).getTone(dynamicSchemeFrom, colorSpec2026.primaryContainer()));
            case 6:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 7:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 8:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2026.secondaryContainer(), colorSpec2026.secondary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 9:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 10:
                return colorSpec2026.primaryFixed().getTone(dynamicScheme) > 57.0d ? colorSpec2026.primaryFixedDim() : colorSpec2026.primaryFixed();
            case 11:
                return colorSpec2026.tertiaryContainer();
            case 12:
                return colorSpec2026.error();
            case 13:
                return new ToneDeltaPair(colorSpec2026.primaryFixedDim(), colorSpec2026.primaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 14:
                return colorSpec2026.primaryFixed().getTone(dynamicScheme) > 57.0d ? colorSpec2026.primaryFixedDim() : colorSpec2026.primaryFixed();
            case 15:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 16:
                DynamicScheme dynamicSchemeFrom2 = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom2.specVersion).getTone(dynamicSchemeFrom2, colorSpec2026.secondaryContainer()));
            case 17:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 18:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 19:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2026.primaryContainer(), colorSpec2026.primary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 20:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 21:
                return colorSpec2026.inverseSurface();
            case 22:
                DynamicScheme dynamicSchemeFrom3 = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom3.specVersion).getTone(dynamicSchemeFrom3, colorSpec2026.tertiaryContainer()));
            case 23:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 24:
                return colorSpec2026.tertiaryFixed().getTone(dynamicScheme) > 57.0d ? colorSpec2026.tertiaryFixedDim() : colorSpec2026.tertiaryFixed();
            case 25:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 26:
                return colorSpec2026.errorContainer();
            case 27:
                return colorSpec2026.tertiaryFixed().getTone(dynamicScheme) > 57.0d ? colorSpec2026.tertiaryFixedDim() : colorSpec2026.tertiaryFixed();
            case 28:
                return colorSpec2026.highestSurface(dynamicScheme);
            default:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2026.errorContainer(), colorSpec2026.error(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
        }
    }
}
