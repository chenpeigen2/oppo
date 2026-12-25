package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2025 f$0;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda1(int i) {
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
                return Double.valueOf(colorSpec2025.tertiaryFixed().getTone(dynamicScheme));
            case 1:
                return dynamicScheme.f131platform == platform3 ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 2:
                return dynamicScheme.f131platform == platform3 ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 3:
                if (dynamicScheme.f131platform == platform3) {
                    return new ToneDeltaPair(colorSpec2025.tertiaryContainer(), colorSpec2025.tertiary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 4:
                return dynamicScheme.f131platform == platform3 ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 5:
                if (dynamicScheme.f131platform == platform3) {
                    return new ToneDeltaPair(colorSpec2025.secondaryContainer(), colorSpec2025.secondary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 6:
                return dynamicScheme.f131platform == platform3 ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 7:
                if (dynamicScheme.f131platform == platform3) {
                    return new ToneDeltaPair(colorSpec2025.errorContainer(), colorSpec2025.error(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 8:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 9:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2025.primaryContainer(), colorSpec2025.primaryDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 10:
                DynamicScheme dynamicSchemeFrom = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom.specVersion).getTone(dynamicSchemeFrom, colorSpec2025.secondaryContainer()));
            case 11:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 12:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 13:
                if (dynamicScheme.f131platform == platform2) {
                    return new ToneDeltaPair(colorSpec2025.tertiaryContainer(), colorSpec2025.tertiaryDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 14:
                DynamicScheme dynamicSchemeFrom2 = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom2.specVersion).getTone(dynamicSchemeFrom2, colorSpec2025.tertiaryContainer()));
            case 15:
                return colorSpec2025.surfaceContainerHigh();
            case 16:
                return new ToneDeltaPair(colorSpec2025.errorDim(), colorSpec2025.error(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 17:
                return colorSpec2025.surfaceContainerHigh();
            case 18:
                if (dynamicScheme.f131platform == platform3) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 19:
                return new ToneDeltaPair(colorSpec2025.tertiaryDim(), colorSpec2025.tertiary(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 20:
                return colorSpec2025.surfaceContainerHigh();
            case 21:
                return new ToneDeltaPair(colorSpec2025.secondaryDim(), colorSpec2025.secondary(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 22:
                return colorSpec2025.surfaceContainerHigh();
            case 23:
                return new ToneDeltaPair(colorSpec2025.primaryDim(), colorSpec2025.primary(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 24:
                return dynamicScheme.f131platform == platform3 ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 25:
                return new ToneDeltaPair(colorSpec2025.tertiaryFixedDim(), colorSpec2025.tertiaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 26:
                if (dynamicScheme.f131platform == platform3) {
                    return new ToneDeltaPair(colorSpec2025.primaryContainer(), colorSpec2025.primary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 27:
                return colorSpec2025.inverseSurface();
            case 28:
                return colorSpec2025.inverseSurface();
            default:
                return Double.valueOf(colorSpec2025.primaryFixed().getTone(dynamicScheme));
        }
    }
}
