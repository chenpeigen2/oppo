package com.google.ux.material.libmonet.dynamiccolor;

import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.contrast.Contrast;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ColorSpec2025 extends ColorSpec2021 {
    public static double findBestToneForChroma(double d, double d2, double d3, boolean z) {
        Hct hctFrom = Hct.from(d, d2, d3);
        double d4 = d3;
        while (hctFrom.getChroma() < d2 && d3 >= 0.0d && d3 <= 100.0d) {
            d3 += z ? -1.0d : 1.0d;
            Hct hctFrom2 = Hct.from(d, d2, d3);
            if (hctFrom.getChroma() < hctFrom2.getChroma()) {
                d4 = d3;
                hctFrom = hctFrom2;
            }
        }
        return d4;
    }

    public static ContrastCurve getContrastCurve(double d) {
        return d == 1.5d ? new ContrastCurve(1.5d, 1.5d, 3.0d, 5.5d) : d == 3.0d ? new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d) : d == 4.5d ? new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d) : d == 6.0d ? new ContrastCurve(6.0d, 6.0d, 7.0d, 11.0d) : d == 7.0d ? new ContrastCurve(7.0d, 7.0d, 11.0d, 21.0d) : d == 9.0d ? new ContrastCurve(9.0d, 9.0d, 11.0d, 21.0d) : d == 11.0d ? new ContrastCurve(11.0d, 11.0d, 21.0d, 21.0d) : d == 21.0d ? new ContrastCurve(21.0d, 21.0d, 21.0d, 21.0d) : new ContrastCurve(d, d, 7.0d, 21.0d);
    }

    public static double getExpressiveNeutralHue(Hct hct) {
        return DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 71.0d, 124.0d, 253.0d, 278.0d, 300.0d, 360.0d}, new double[]{10.0d, 0.0d, 10.0d, 0.0d, 10.0d, 0.0d});
    }

    public static double getVibrantNeutralHue(Hct hct) {
        return DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d});
    }

    public static double tMaxC(TonalPalette tonalPalette, double d, double d2, double d3) {
        return MathUtils.clampDouble(d, d2, findBestToneForChroma(tonalPalette.getHue(), tonalPalette.getChroma() * d3, 100.0d, true));
    }

    public static double tMinC(TonalPalette tonalPalette, double d, double d2) {
        return MathUtils.clampDouble(d, d2, findBestToneForChroma(tonalPalette.getHue(), tonalPalette.getChroma(), 0.0d, false));
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor background() {
        return super.background().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, surface().toBuilder().setName("background").build()).build();
    }

    public final DynamicColor controlActivated() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("control_activated").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(24)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(25)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, primaryContainer().toBuilder().setName("control_activated").build()).build();
    }

    public final DynamicColor controlNormal() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("control_normal").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(20)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(21)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, onSurfaceVariant().toBuilder().setName("control_normal").build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor error() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m(LockScreenStatisticUtil.REPORT_ERROR).setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(23)).setTone(new ColorSpec2025$$ExternalSyntheticLambda0(25)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(6);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(26));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(7);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.error().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor errorContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("error_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(7)).setTone(new ColorSpec2025$$ExternalSyntheticLambda6(8)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(5);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda5);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda52 = new ColorSpec2025$$ExternalSyntheticLambda5(6);
        colorSpec2025$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        return super.errorContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, background.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda52).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(10)).build()).build();
    }

    public DynamicColor errorDim() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("error_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(10)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(11)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(15);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(12));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(16);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final Optional getErrorPalette(Variant variant, Hct hct, boolean z, double d) {
        double piecewiseValue = DynamicScheme.getPiecewiseValue(hct, new double[]{0.0d, 3.0d, 13.0d, 23.0d, 33.0d, 43.0d, 153.0d, 273.0d, 360.0d}, new double[]{12.0d, 22.0d, 32.0d, 12.0d, 22.0d, 32.0d, 22.0d, 12.0d});
        int iOrdinal = variant.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? super.getErrorPalette(variant, hct, z, d) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 64.0d)) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 80.0d)) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 60.0d)) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 50.0d));
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final Hct getHct(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        TonalPalette tonalPalette = (TonalPalette) dynamicColor.palette.apply(dynamicScheme);
        double tone = getTone(dynamicScheme, dynamicColor);
        double hue = tonalPalette.getHue();
        Function function = dynamicColor.chromaMultiplier;
        return Hct.from(hue, tonalPalette.getChroma() * (function == null ? 1.0d : ((Double) function.apply(dynamicScheme)).doubleValue()), tone);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final TonalPalette getNeutralPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), 1.4d);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), 5.0d);
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                return super.getNeutralPalette(variant, hct, z, d);
            }
            return TonalPalette.fromHueAndChroma(getExpressiveNeutralHue(hct), z ? Hct.isYellow(getExpressiveNeutralHue(hct)) ? 6 : 14 : 18);
        }
        double vibrantNeutralHue = getVibrantNeutralHue(hct);
        getVibrantNeutralHue(hct);
        return TonalPalette.fromHueAndChroma(vibrantNeutralHue, 28.0d);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final TonalPalette getNeutralVariantPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), 1.4d * 2.2d);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), 5 * 1.7d);
        }
        if (iOrdinal == 3) {
            double vibrantNeutralHue = getVibrantNeutralHue(hct);
            getVibrantNeutralHue(hct);
            return TonalPalette.fromHueAndChroma(vibrantNeutralHue, 36.120000000000005d);
        }
        if (iOrdinal != 4) {
            return super.getNeutralVariantPalette(variant, hct, z, d);
        }
        double expressiveNeutralHue = getExpressiveNeutralHue(hct);
        return TonalPalette.fromHueAndChroma(expressiveNeutralHue, (z ? Hct.isYellow(getExpressiveNeutralHue(hct)) ? 6 : 14 : 18) * ((expressiveNeutralHue < 105.0d || expressiveNeutralHue >= 125.0d) ? 2.3d : 1.6d));
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final TonalPalette getPrimaryPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), Hct.isBlue(hct.getHue()) ? 12 : 8);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), z ? 26.0d : 32.0d);
        }
        if (iOrdinal == 3) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), 74.0d);
        }
        if (iOrdinal != 4) {
            return super.getPrimaryPalette(variant, hct, z, d);
        }
        return TonalPalette.fromHueAndChroma(hct.getHue(), z ? 36 : 48);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final TonalPalette getSecondaryPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), Hct.isBlue(hct.getHue()) ? 6 : 4);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.getHue(), 16.0d);
        }
        if (iOrdinal == 3) {
            return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d}), 56.0d);
        }
        if (iOrdinal != 4) {
            return super.getSecondaryPalette(variant, hct, z, d);
        }
        return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-160.0d, 155.0d, -100.0d, 96.0d, -96.0d, -156.0d, -165.0d, -160.0d}), z ? 16 : 24);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final TonalPalette getTertiaryPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? super.getTertiaryPalette(variant, hct, z, d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-165.0d, 160.0d, -105.0d, 101.0d, -101.0d, -160.0d, -170.0d, -165.0d}), 48.0d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 71.0d, 105.0d, 140.0d, 161.0d, 253.0d, 333.0d, 360.0d}, new double[]{-72.0d, 35.0d, 24.0d, -24.0d, 62.0d, 50.0d, 62.0d, -72.0d}), 56.0d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 20.0d, 71.0d, 161.0d, 333.0d, 360.0d}, new double[]{-40.0d, 48.0d, -32.0d, 40.0d, -32.0d}), 28.0d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 105.0d, 161.0d, 204.0d, 278.0d, 333.0d, 360.0d}, new double[]{-32.0d, 26.0d, 10.0d, -39.0d, 24.0d, -15.0d, -32.0d}), 20.0d);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021, com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public final double getTone(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        Function function;
        double d;
        double delta;
        Function function2 = dynamicColor.toneDeltaPair;
        boolean z = dynamicColor.isBackground;
        String str = dynamicColor.name;
        ToneDeltaPair toneDeltaPair = function2 == null ? null : (ToneDeltaPair) function2.apply(dynamicScheme);
        if (toneDeltaPair != null) {
            DynamicColor roleA = toneDeltaPair.getRoleA();
            DynamicColor roleB = toneDeltaPair.getRoleB();
            TonePolarity polarity = toneDeltaPair.getPolarity();
            ToneDeltaPair.DeltaConstraint constraint = toneDeltaPair.getConstraint();
            if (polarity == TonePolarity.DARKER || ((polarity == TonePolarity.RELATIVE_LIGHTER && dynamicScheme.isDark) || (polarity == TonePolarity.RELATIVE_DARKER && !dynamicScheme.isDark))) {
                d = 57.0d;
                delta = -toneDeltaPair.getDelta();
            } else {
                delta = toneDeltaPair.getDelta();
                d = 57.0d;
            }
            boolean zEquals = str.equals(roleA.name);
            DynamicColor dynamicColor2 = zEquals ? roleA : roleB;
            if (zEquals) {
                roleA = roleB;
            }
            double dDoubleValue = ((Double) dynamicColor2.tone.apply(dynamicScheme)).doubleValue();
            double tone = roleA.getTone(dynamicScheme);
            double d2 = dynamicScheme.contrastLevel;
            double d3 = delta * (zEquals ? 1 : -1);
            int iOrdinal = constraint.ordinal();
            if (iOrdinal == 0) {
                dDoubleValue = MathUtils.clampDouble(0.0d, 100.0d, tone + d3);
            } else if (iOrdinal == 1) {
                dDoubleValue = d3 > 0.0d ? MathUtils.clampDouble(0.0d, 100.0d, MathUtils.clampDouble(tone, tone + d3, dDoubleValue)) : MathUtils.clampDouble(0.0d, 100.0d, MathUtils.clampDouble(tone + d3, tone, dDoubleValue));
            } else if (iOrdinal == 2) {
                dDoubleValue = d3 > 0.0d ? MathUtils.clampDouble(tone + d3, 100.0d, dDoubleValue) : MathUtils.clampDouble(0.0d, tone + d3, dDoubleValue);
            }
            double dForegroundTone = dDoubleValue;
            Function function3 = dynamicColor.background;
            if (function3 != null && dynamicColor.contrastCurve != null) {
                DynamicColor dynamicColor3 = (DynamicColor) function3.apply(dynamicScheme);
                ContrastCurve contrastCurve = (ContrastCurve) dynamicColor.contrastCurve.apply(dynamicScheme);
                if (dynamicColor3 != null && contrastCurve != null) {
                    double tone2 = ColorSpecs.get(dynamicScheme.specVersion).getTone(dynamicScheme, dynamicColor3);
                    double d4 = contrastCurve.get(d2);
                    if (Contrast.ratioOfTones(tone2, dForegroundTone) < d4 || d2 < 0.0d) {
                        dForegroundTone = DynamicColor.foregroundTone(tone2, d4);
                    }
                }
            }
            double d5 = dForegroundTone;
            return (!z || str.endsWith("_fixed_dim")) ? d5 : d5 >= d ? MathUtils.clampDouble(65.0d, 100.0d, d5) : MathUtils.clampDouble(0.0d, 49.0d, d5);
        }
        double dDoubleValue2 = ((Double) dynamicColor.tone.apply(dynamicScheme)).doubleValue();
        Function function4 = dynamicColor.background;
        if (function4 == null || function4.apply(dynamicScheme) == null || (function = dynamicColor.contrastCurve) == null || function.apply(dynamicScheme) == null) {
            return dDoubleValue2;
        }
        double tone3 = ((DynamicColor) dynamicColor.background.apply(dynamicScheme)).getTone(dynamicScheme);
        ColorSpec.SpecVersion specVersion = dynamicScheme.specVersion;
        double d6 = dynamicScheme.contrastLevel;
        double d7 = ((ContrastCurve) dynamicColor.contrastCurve.apply(dynamicScheme)).get(d6);
        if (Contrast.ratioOfTones(tone3, dDoubleValue2) < d7 || d6 < 0.0d) {
            dDoubleValue2 = DynamicColor.foregroundTone(tone3, d7);
        }
        double dClampDouble = dDoubleValue2;
        if (z && !str.endsWith("_fixed_dim")) {
            dClampDouble = dClampDouble >= 57.0d ? MathUtils.clampDouble(65.0d, 100.0d, dClampDouble) : MathUtils.clampDouble(0.0d, 49.0d, dClampDouble);
        }
        double d8 = dClampDouble;
        Function function5 = dynamicColor.secondBackground;
        if (function5 != null && function5.apply(dynamicScheme) != null) {
            DynamicColor dynamicColor4 = (DynamicColor) dynamicColor.background.apply(dynamicScheme);
            dynamicColor4.getClass();
            double tone4 = ColorSpecs.get(specVersion).getTone(dynamicScheme, dynamicColor4);
            DynamicColor dynamicColor5 = (DynamicColor) dynamicColor.secondBackground.apply(dynamicScheme);
            dynamicColor5.getClass();
            double tone5 = ColorSpecs.get(specVersion).getTone(dynamicScheme, dynamicColor5);
            double dMax = Math.max(tone4, tone5);
            double dMin = Math.min(tone4, tone5);
            if (Contrast.ratioOfTones(dMax, d8) < d7 || Contrast.ratioOfTones(dMin, d8) < d7) {
                double dLighter = Contrast.lighter(dMax, d7);
                double dDarker = Contrast.darker(dMin, d7);
                ArrayList arrayList = new ArrayList();
                if (dLighter != -1.0d) {
                    arrayList.add(Double.valueOf(dLighter));
                }
                if (dDarker != -1.0d) {
                    arrayList.add(Double.valueOf(dDarker));
                }
                if (DynamicColor.tonePrefersLightForeground(tone4) || DynamicColor.tonePrefersLightForeground(tone5)) {
                    if (dLighter < 0.0d) {
                        return 100.0d;
                    }
                    return dLighter;
                }
                if (arrayList.size() == 1) {
                    return ((Double) arrayList.get(0)).doubleValue();
                }
                if (dDarker < 0.0d) {
                    return 0.0d;
                }
                return dDarker;
            }
        }
        return d8;
    }

    public DynamicColor inverseOnSurface() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_on_surface").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(7));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(27);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(8)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_on_surface").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(3)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(4));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(22);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda1(5)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild).build();
    }

    public final DynamicColor inversePrimary() {
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_primary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(14)).setTone(new ColorSpec2025$$ExternalSyntheticLambda3(15));
        int i = 28;
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = tone.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(16)).build();
        DynamicColor.Builder tone2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_primary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(22)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(23));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return tone2.setBackground(colorSpec2021$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda1(24)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor inverseSurface() {
        return super.inverseSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_surface").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(8)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(9)).setIsBackground(true).build()).build();
    }

    public final DynamicColor onBackground() {
        DynamicColor.Builder name = onSurface().toBuilder().setName("on_background");
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(11);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        name.setTone(colorSpec2025$$ExternalSyntheticLambda5);
        DynamicColor.Builder tone = new DynamicColor.Builder().setName("on_background").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(12)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(13));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(1);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda2(14)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, name.build()).build();
    }

    public DynamicColor onSurface() {
        int i = 13;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_surface").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(i));
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(9);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder chromaMultiplier = palette.setTone(colorSpec2025$$ExternalSyntheticLambda5).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda6(14));
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda52 = new ColorSpec2025$$ExternalSyntheticLambda5(10);
        colorSpec2025$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = chromaMultiplier.setBackground(colorSpec2025$$ExternalSyntheticLambda52).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(15)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_surface").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(16)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(17));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(i);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(18)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild).build();
    }

    public DynamicColor onSurfaceVariant() {
        int i = 1;
        DynamicColor.Builder chromaMultiplier = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_surface_variant").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(i)).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda0(2));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = chromaMultiplier.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(3)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_surface_variant").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(4)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(5));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(6)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor primary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(29)).setTone(new ColorSpec2025$$ExternalSyntheticLambda3(1)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(24);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(2));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(26);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor primaryContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(27)).setTone(new ColorSpec2025$$ExternalSyntheticLambda0(28)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(8);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(9);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, background.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(29)).build()).build();
    }

    public DynamicColor primaryDim() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(19)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(20)).setIsBackground(true);
        int i = 22;
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(i));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(23);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor primaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_fixed").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(11));
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(7);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2025$$ExternalSyntheticLambda5).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda52 = new ColorSpec2025$$ExternalSyntheticLambda5(8);
        colorSpec2025$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda52).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(12)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor primaryFixedDim() {
        int i = 0;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_fixed_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(i));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(29);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2025$$ExternalSyntheticLambda1).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(i);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, isBackground.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda5).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor secondary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(15)).setTone(new ColorSpec2025$$ExternalSyntheticLambda0(16)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(4);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(18));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(5);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor secondaryContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(23)).setTone(new ColorSpec2025$$ExternalSyntheticLambda3(24)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(3);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda5);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda52 = new ColorSpec2025$$ExternalSyntheticLambda5(4);
        colorSpec2025$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, background.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda52).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(25)).build()).build();
    }

    public DynamicColor secondaryDim() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(16)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(17)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(20);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(18));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(21);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor secondaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_fixed").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(1));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(10);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2025$$ExternalSyntheticLambda1).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(11);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda12).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(2)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor secondaryFixedDim() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_fixed_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(22));
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda5 = new ColorSpec2025$$ExternalSyntheticLambda5(1);
        colorSpec2025$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2025$$ExternalSyntheticLambda5).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda5 colorSpec2025$$ExternalSyntheticLambda52 = new ColorSpec2025$$ExternalSyntheticLambda5(2);
        colorSpec2025$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, isBackground.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda52).build()).build();
    }

    public DynamicColor surface() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(1)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(2)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(6)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(7)).setIsBackground(true).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor surfaceBright() {
        return super.surfaceBright().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_bright").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(1)).setTone(new ColorSpec2025$$ExternalSyntheticLambda6(2)).setIsBackground(true).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda6(3)).build()).build();
    }

    public DynamicColor surfaceContainerHigh() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_high").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(0)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(0)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_high").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(9)).setTone(new ColorSpec2025$$ExternalSyntheticLambda0(10)).setIsBackground(true).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda0(11)).build()).build();
    }

    public DynamicColor surfaceContainerHighest() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_highest").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(16)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(17)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_highest").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(19)).setTone(new ColorSpec2025$$ExternalSyntheticLambda3(20)).setIsBackground(true).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda3(21)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor surfaceDim() {
        return super.surfaceDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(0)).setTone(new ColorSpec2025$$ExternalSyntheticLambda6(9)).setIsBackground(true).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda6(16)).build()).build();
    }

    public final DynamicColor surfaceTint() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_tint").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(27)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(28)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, primary().toBuilder().setName("surface_tint").build()).build();
    }

    public final DynamicColor surfaceVariant() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_variant").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(25)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(26)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, surfaceContainerHighest().toBuilder().setName("surface_variant").build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor tertiary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(12)).setTone(new ColorSpec2025$$ExternalSyntheticLambda0(13)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(2);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(14));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(3);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor tertiaryContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(3)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(4)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(12);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(13);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, background.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(5)).build()).build();
    }

    public DynamicColor tertiaryDim() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(13)).setTone(new ColorSpec2025$$ExternalSyntheticLambda13(14)).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(17);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda1).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(15));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(19);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor tertiaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_fixed").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(0));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(14);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2025$$ExternalSyntheticLambda1).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(18);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, isBackground.setBackground(colorSpec2025$$ExternalSyntheticLambda12).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(21)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public DynamicColor tertiaryFixedDim() {
        int i = 0;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_fixed_dim").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(i));
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda1 = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        colorSpec2025$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2025$$ExternalSyntheticLambda1).setIsBackground(true);
        ColorSpec2025$$ExternalSyntheticLambda1 colorSpec2025$$ExternalSyntheticLambda12 = new ColorSpec2025$$ExternalSyntheticLambda1(25);
        colorSpec2025$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, isBackground.setToneDeltaPair(colorSpec2025$$ExternalSyntheticLambda12).build()).build();
    }

    public final DynamicColor textPrimaryInverse() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_primary_inverse").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(22)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(23)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, inverseOnSurface().toBuilder().setName("text_primary_inverse").build()).build();
    }

    public static double tMaxC(TonalPalette tonalPalette) {
        return tMaxC(tonalPalette, 0.0d, 100.0d, 1.0d);
    }
}
