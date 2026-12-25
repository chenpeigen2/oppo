package com.google.ux.material.libmonet.dynamiccolor;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.dislike.DislikeAnalyzer;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.temperature.TemperatureCache;
import com.google.ux.material.libmonet.utils.MathUtils;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ColorSpec2021 implements ColorSpec {
    public static boolean isFidelity(DynamicScheme dynamicScheme) {
        Variant variant = dynamicScheme.variant;
        return variant == Variant.FIDELITY || variant == Variant.CONTENT;
    }

    public static boolean isMonochrome(DynamicScheme dynamicScheme) {
        return dynamicScheme.variant == Variant.MONOCHROME;
    }

    public DynamicColor background() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("background").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(10)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(19)).setIsBackground(true).build();
    }

    public DynamicColor error() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m(LockScreenStatisticUtil.REPORT_ERROR).setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(13)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(14)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(15));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(4);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor errorContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("error_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(29)).setTone(new ColorSpec2021$$ExternalSyntheticLambda96(0)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda96(1));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(12);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda82).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public Optional getErrorPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return Optional.empty();
            default:
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) variant, (Object) " variant is not supported in current spec.");
                return null;
        }
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public Hct getHct(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        double tone = getTone(dynamicScheme, dynamicColor);
        TonalPalette tonalPalette = (TonalPalette) dynamicColor.palette.apply(dynamicScheme);
        return Hct.from(tonalPalette.hue, tonalPalette.chroma, tone);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public TonalPalette getNeutralPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 2.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 6.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 10.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.getHue() + 15.0d), 8.0d);
            case 5:
            case 6:
                return TonalPalette.fromHueAndChroma(hct.getHue(), hct.getChroma() / 8.0d);
            case 7:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 10.0d);
            default:
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) variant, (Object) " variant is not supported in current spec.");
                return null;
        }
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public TonalPalette getNeutralVariantPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 2.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 8.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 12.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.getHue() + 15.0d), 12.0d);
            case 5:
                return TonalPalette.fromHueAndChroma(hct.getHue(), (hct.getChroma() / 8.0d) + 4.0d);
            case 6:
                return TonalPalette.fromHueAndChroma(hct.getHue(), (hct.getChroma() / 8.0d) + 4.0d);
            case 7:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 16.0d);
            default:
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) variant, (Object) " variant is not supported in current spec.");
                return null;
        }
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public TonalPalette getPrimaryPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 12.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 36.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 200.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.getHue() + 240.0d), 40.0d);
            case 5:
            case 6:
                return TonalPalette.fromHueAndChroma(hct.getHue(), hct.getChroma());
            case 7:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 48.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.getHue() - 50.0d), 48.0d);
            default:
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) variant, (Object) " variant is not supported in current spec.");
                return null;
        }
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public TonalPalette getSecondaryPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 8.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 16.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d}), 24.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d}), 24.0d);
            case 5:
            case 6:
                return TonalPalette.fromHueAndChroma(hct.getHue(), Math.max(hct.getChroma() - 32.0d, hct.getChroma() * 0.5d));
            case 7:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 16.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.getHue() - 50.0d), 36.0d);
            default:
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) variant, (Object) " variant is not supported in current spec.");
                return null;
        }
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    public TonalPalette getTertiaryPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 16.0d);
            case 2:
            case 7:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.getHue() + 60.0d), 24.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d}), 32.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d}), 32.0d);
            case 5:
                Hct hctFixIfDisliked = DislikeAnalyzer.fixIfDisliked(new TemperatureCache(hct).getComplement());
                return new TonalPalette(hctFixIfDisliked.getHue(), hctFixIfDisliked.getChroma(), hctFixIfDisliked);
            case 6:
                Hct hctFixIfDisliked2 = DislikeAnalyzer.fixIfDisliked((Hct) ((ArrayList) new TemperatureCache(hct).getAnalogousColors(3, 6)).get(2));
                return new TonalPalette(hctFixIfDisliked2.getHue(), hctFixIfDisliked2.getChroma(), hctFixIfDisliked2);
            case 8:
                return TonalPalette.fromHueAndChroma(hct.getHue(), 36.0d);
            default:
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) variant, (Object) " variant is not supported in current spec.");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double getTone(com.google.ux.material.libmonet.dynamiccolor.DynamicScheme r36, com.google.ux.material.libmonet.dynamiccolor.DynamicColor r37) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021.getTone(com.google.ux.material.libmonet.dynamiccolor.DynamicScheme, com.google.ux.material.libmonet.dynamiccolor.DynamicColor):double");
    }

    public final DynamicColor highestSurface(DynamicScheme dynamicScheme) {
        return dynamicScheme.isDark ? surfaceBright() : surfaceDim();
    }

    public DynamicColor inverseSurface() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_surface").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(26)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(27)).setIsBackground(true).build();
    }

    public DynamicColor primary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(23)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(24)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(25));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(18);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor primaryContainer() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(28));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(10);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2021$$ExternalSyntheticLambda11).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(29));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(11);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda112).build();
    }

    public DynamicColor primaryFixed() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_fixed").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(29)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(1)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda1(2));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(21);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor primaryFixedDim() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_fixed_dim").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(18)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(19)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(20));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(7);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor secondary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(19)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(20)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda6(21));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(10);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda82).build();
    }

    public DynamicColor secondaryContainer() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(16));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(5);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2021$$ExternalSyntheticLambda11).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(17));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(6);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda112).build();
    }

    public DynamicColor secondaryFixed() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_fixed").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(20)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(21)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(22));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(17);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor secondaryFixedDim() {
        int i = 27;
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_fixed_dim").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(19)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(i)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda1(6));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor surfaceBright() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_bright").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(5)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(6)).setIsBackground(true).build();
    }

    public DynamicColor surfaceDim() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_dim").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(3)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(4)).setIsBackground(true).build();
    }

    public DynamicColor tertiary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(6)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(7)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda6(8));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(7);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda82).build();
    }

    public DynamicColor tertiaryContainer() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(15));
        int i = 0;
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(i);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2021$$ExternalSyntheticLambda8).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda82).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(9));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }

    public DynamicColor tertiaryFixed() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_fixed").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(15)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(16)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda2(17));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(2);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda82).build();
    }

    public DynamicColor tertiaryFixedDim() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_fixed_dim").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(10)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(11)).setIsBackground(true);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(12));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(3);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(colorSpec2021$$ExternalSyntheticLambda11).build();
    }
}
