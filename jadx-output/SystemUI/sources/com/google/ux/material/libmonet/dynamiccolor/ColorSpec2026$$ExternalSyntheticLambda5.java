package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2026$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2026 f$0;

    public /* synthetic */ ColorSpec2026$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ColorSpec2026 colorSpec2026 = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 1:
                return Double.valueOf(colorSpec2026.tertiaryFixed().getTone(dynamicScheme));
            case 2:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 3:
                return new ToneDeltaPair(colorSpec2026.tertiaryFixedDim(), colorSpec2026.tertiaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 4:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 5:
                if (dynamicScheme.f131platform == DynamicScheme.Platform.PHONE) {
                    return new ToneDeltaPair(colorSpec2026.tertiaryContainer(), colorSpec2026.tertiary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 6:
                return colorSpec2026.primaryContainer();
            case 7:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 8:
                return colorSpec2026.secondaryFixed().getTone(dynamicScheme) > 57.0d ? colorSpec2026.secondaryFixedDim() : colorSpec2026.secondaryFixed();
            case 9:
                return colorSpec2026.tertiary();
            case 10:
                return colorSpec2026.secondaryContainer();
            case 11:
                return colorSpec2026.secondary();
            case 12:
                return colorSpec2026.highestSurface(dynamicScheme);
            case 13:
                return Double.valueOf(colorSpec2026.secondaryFixed().getTone(dynamicScheme));
            case 14:
                return colorSpec2026.highestSurface(dynamicScheme);
            default:
                return new ToneDeltaPair(colorSpec2026.secondaryFixedDim(), colorSpec2026.secondaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
        }
    }
}
