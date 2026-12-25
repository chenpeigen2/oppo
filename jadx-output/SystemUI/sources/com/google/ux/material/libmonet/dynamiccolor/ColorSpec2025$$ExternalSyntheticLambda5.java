package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2025 f$0;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.WATCH;
        DynamicScheme.Platform platform3 = DynamicScheme.Platform.PHONE;
        ColorSpec2025 colorSpec2025 = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                return new ToneDeltaPair(colorSpec2025.primaryFixedDim(), colorSpec2025.primaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 1:
                return Double.valueOf(colorSpec2025.secondaryFixed().getTone(dynamicScheme));
            case 2:
                return new ToneDeltaPair(colorSpec2025.secondaryFixedDim(), colorSpec2025.secondaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 3:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 4:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2025.secondaryContainer(), colorSpec2025.secondaryDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 5:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 6:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2025.errorContainer(), colorSpec2025.errorDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 7:
                DynamicScheme dynamicSchemeFrom = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom.specVersion).getTone(dynamicSchemeFrom, colorSpec2025.primaryContainer()));
            case 8:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 9:
                Variant variant = dynamicScheme.variant;
                boolean z = dynamicScheme.isDark;
                DynamicScheme.Platform platform4 = dynamicScheme.f131platform;
                if (variant == Variant.VIBRANT) {
                    return Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.neutralPalette, 0.0d, 100.0d, 1.1d));
                }
                if (platform4 != platform3) {
                    colorSpec2025.surfaceContainerHigh();
                } else if (z) {
                    colorSpec2025.surfaceBright();
                } else {
                    colorSpec2025.surfaceDim();
                }
                return Double.valueOf((platform4 == platform3 ? z ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh()).getTone(dynamicScheme));
            case 10:
                return dynamicScheme.f131platform == platform3 ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            default:
                return Double.valueOf(dynamicScheme.f131platform == platform2 ? 100.0d : ColorSpecs.get(dynamicScheme.specVersion).getTone(dynamicScheme, colorSpec2025.onSurface()));
        }
    }
}
