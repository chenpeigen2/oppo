package com.google.ux.material.libmonet.dynamiccolor;

import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticLambda28;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.hct.Hct;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ColorSpec2026 extends ColorSpec2025 {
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

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor error() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m(LockScreenStatisticUtil.REPORT_ERROR).setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(7)).setTone(new ColorSpec2026$$ExternalSyntheticLambda4(8)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(28);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(9));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(29);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return super.error().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, contrastCurve.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda112).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor errorContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("error_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(7)).setTone(new ColorSpec2026$$ExternalSyntheticLambda0(8)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(3);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return super.errorContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(10)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor errorDim() {
        return super.errorDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, error().toBuilder().setName("error_dim").build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor inverseOnSurface() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_on_surface").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(18));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(21);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return super.inverseOnSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(20)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor inverseSurface() {
        return super.inverseSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("inverse_surface").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(23)).setTone(new ColorSpec2026$$ExternalSyntheticLambda4(24)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda4(25)).setIsBackground(true).build()).build();
    }

    public final DynamicColor onError() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_error").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(28));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(12);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(29)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_error").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(19));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(3);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(20)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_error").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(13)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(14));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(16);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(15)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onErrorContainer() {
        int i = 29;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_error_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(i));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(26);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(1)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_error_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(12));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(9);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(13)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_error_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(29)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(1));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda2(2)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onPrimary() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(11));
        int i = 4;
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(12)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(23));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(0);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(24)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(28)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(1));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(i);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda6(2)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onPrimaryContainer() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(15));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(6);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(16)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(21));
        int i = 4;
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(i);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(22)).build();
        DynamicColor.Builder palette3 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(3));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(12);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder tone = palette3.setTone(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(13);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(i)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onPrimaryFixed() {
        int i = 24;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_fixed").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(i));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(10);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(25)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_fixed").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(28));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(11);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(29)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_fixed").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(7)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(8));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(23);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return background.setSecondBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda1(9)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onPrimaryFixedVariant() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_fixed_variant").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(1));
        int i = 14;
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(2)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_fixed_variant").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(19));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(i);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(20)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_primary_fixed_variant").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(21)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(22));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(8);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(9);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return background.setSecondBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(24)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onSecondary() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary").setPalette(new ColorSpec2026$$ExternalSyntheticLambda8(2));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(11);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        int i = 3;
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda8(i)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(27));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(6);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(28)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(18)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(20));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(i);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda2(21)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onSecondaryContainer() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(29));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(10);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda8(1)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(17));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(13);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(18)).build();
        DynamicColor.Builder palette3 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(26));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(19);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder tone = palette3.setTone(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(20);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(28)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onSecondaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_fixed").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(5));
        int i = 2;
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 6;
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(i2)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_fixed").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(i2));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(i);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(7)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_fixed").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(2)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(20));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(1);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return background.setSecondBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(3)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onSecondaryFixedVariant() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_fixed_variant").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(21));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(8);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(22)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_fixed_variant").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(4));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(1);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda0(5)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_secondary_fixed_variant").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(9)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(10));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(14);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = tone.setBackground(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(15);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return background.setSecondBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(12)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor onSurface() {
        DynamicColor.Builder chromaMultiplier = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_surface").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(17)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda4(19));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(7);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        return super.onSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, chromaMultiplier.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(20)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor onSurfaceVariant() {
        int i = 0;
        DynamicColor.Builder chromaMultiplier = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_surface_variant").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(27)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda4(i));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(i);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        return super.onSurfaceVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, chromaMultiplier.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(18)).build()).build();
    }

    public final DynamicColor onTertiary() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(26));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(9);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(28)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(5));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(8);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(6)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(22)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(23));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(11);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda6(24)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onTertiaryContainer() {
        int i = 26;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(i));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(11);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(27)).build();
        int i2 = 25;
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda13(i2));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(5);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda13(i)).build();
        DynamicColor.Builder palette3 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(10));
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda11 = new ColorSpec2021$$ExternalSyntheticLambda11(i2);
        colorSpec2021$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder tone = palette3.setTone(colorSpec2021$$ExternalSyntheticLambda11);
        ColorSpec2021$$ExternalSyntheticLambda11 colorSpec2021$$ExternalSyntheticLambda112 = new ColorSpec2021$$ExternalSyntheticLambda11(i);
        colorSpec2021$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda1(11)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onTertiaryFixed() {
        int i = 5;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_fixed").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(i));
        int i2 = 27;
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i2);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        int i3 = 6;
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(i3)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_fixed").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(26));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(10);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(i2)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_fixed").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(3)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(4));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(i);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(i3);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        return background.setSecondBackground(colorSpec2021$$ExternalSyntheticLambda82).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda6(5)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor onTertiaryFixedVariant() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_fixed_variant").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(23));
        int i = 24;
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = palette.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(i)).build();
        DynamicColor.Builder palette2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_fixed_variant").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(3));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(7);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = palette2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda3(4)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_tertiary_fixed_variant").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(9)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(10));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(8);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8);
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda82 = new ColorSpec2021$$ExternalSyntheticLambda8(9);
        colorSpec2021$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        return background.setSecondBackground(colorSpec2021$$ExternalSyntheticLambda82).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda6(11)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor outline() {
        int i = 25;
        DynamicColor.Builder chromaMultiplier = CustomDynamicColors$$ExternalSyntheticOutline0.m("outline").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(i)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda1(26));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = chromaMultiplier.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(28)).build();
        DynamicColor.Builder chromaMultiplier2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("outline").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(21)).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda6(22));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(15);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = chromaMultiplier2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(23)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("outline").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(23)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(0));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda13(11)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    public final DynamicColor outlineVariant() {
        int i = 6;
        DynamicColor.Builder chromaMultiplier = CustomDynamicColors$$ExternalSyntheticOutline0.m("outline_variant").setPalette(new ColorSpec2026$$ExternalSyntheticLambda8(i)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda8(7));
        int i2 = 12;
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(i2);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild = chromaMultiplier.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda8(8)).build();
        DynamicColor.Builder chromaMultiplier2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("outline_variant").setPalette(new ColorSpec2025$$ExternalSyntheticLambda6(4)).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda6(5));
        ColorSpec2025$$ExternalSyntheticLambda18 colorSpec2025$$ExternalSyntheticLambda18 = new ColorSpec2025$$ExternalSyntheticLambda18(i2);
        colorSpec2025$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor dynamicColorBuild2 = chromaMultiplier2.setBackground(colorSpec2025$$ExternalSyntheticLambda18).setContrastCurve(new ColorSpec2025$$ExternalSyntheticLambda6(i)).build();
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("outline_variant").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(25)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(26));
        ColorSpec2021$$ExternalSyntheticLambda8 colorSpec2021$$ExternalSyntheticLambda8 = new ColorSpec2021$$ExternalSyntheticLambda8(13);
        colorSpec2021$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        return tone.setBackground(colorSpec2021$$ExternalSyntheticLambda8).setContrastCurve(new ColorSpec2021$$ExternalSyntheticLambda0(27)).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, dynamicColorBuild2).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, dynamicColorBuild).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(12)).setTone(new ColorSpec2026$$ExternalSyntheticLambda1(13)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(18);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(14));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(19);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, contrastCurve.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda112).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primaryContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(15)).setTone(new ColorSpec2026$$ExternalSyntheticLambda1(16)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(20);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(17)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor primaryDim() {
        return super.primaryDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, primary().toBuilder().setName("primary_dim").build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_fixed").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(19));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(5);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2026$$ExternalSyntheticLambda11).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(6);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(20)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primaryFixedDim() {
        int i = 9;
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_fixed_dim").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(i));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(0);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2026$$ExternalSyntheticLambda11).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda112);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda113 = new ColorSpec2026$$ExternalSyntheticLambda11(13);
        colorSpec2026$$ExternalSyntheticLambda113.f$0 = this;
        VarHandle.storeStoreFence();
        return super.primaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, background.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda113).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(i)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(21)).setTone(new ColorSpec2026$$ExternalSyntheticLambda0(22)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(7);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(23));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(8);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, contrastCurve.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda112).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondaryContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(3)).setTone(new ColorSpec2026$$ExternalSyntheticLambda1(4)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(15);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(5)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor secondaryDim() {
        return super.secondaryDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, secondary().toBuilder().setName("secondary_dim").build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_fixed").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(10));
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(16);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2026$$ExternalSyntheticLambda11).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(17);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(11)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondaryFixedDim() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_fixed_dim").setPalette(new ColorSpec2026$$ExternalSyntheticLambda8(9));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(13);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2026$$ExternalSyntheticLambda5).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda52 = new ColorSpec2026$$ExternalSyntheticLambda5(14);
        colorSpec2026$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda52);
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda53 = new ColorSpec2026$$ExternalSyntheticLambda5(15);
        colorSpec2026$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        return super.secondaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, background.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda53).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda8(10)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor surface() {
        return super.surface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface").setPalette(new ColorSpec2026$$ExternalSyntheticLambda8(4)).setTone(new ColorSpec2026$$ExternalSyntheticLambda8(5)).setIsBackground(true).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceBright() {
        return super.surfaceBright().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_bright").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(16)).setTone(new ColorSpec2026$$ExternalSyntheticLambda0(17)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda0(18)).setIsBackground(true).build()).build();
    }

    public final DynamicColor surfaceContainer() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(12)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(13)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container").setPalette(new ColorSpec2025$$ExternalSyntheticLambda0(8)).setTone(new ColorSpec2025$$ExternalSyntheticLambda0(17)).setIsBackground(true).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda0(24)).build()).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(2)).setTone(new ColorSpec2026$$ExternalSyntheticLambda4(3)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda4(4)).setIsBackground(true).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor surfaceContainerHigh() {
        return super.surfaceContainerHigh().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_high").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(27)).setTone(new ColorSpec2026$$ExternalSyntheticLambda8(0)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda8(12)).setIsBackground(true).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor surfaceContainerHighest() {
        return super.surfaceContainerHighest().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_highest").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(6)).setTone(new ColorSpec2026$$ExternalSyntheticLambda1(7)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda1(8)).setIsBackground(true).build()).build();
    }

    public final DynamicColor surfaceContainerLow() {
        int i = 0;
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_low").setPalette(new ColorSpec2021$$ExternalSyntheticLambda13(7)).setTone(new ColorSpec2021$$ExternalSyntheticLambda13(8)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_low").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(9)).setTone(new ColorSpec2025$$ExternalSyntheticLambda3(10)).setIsBackground(true).setChromaMultiplier(new ColorSpec2025$$ExternalSyntheticLambda3(11)).build()).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_low").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(i)).setTone(new ColorSpec2026$$ExternalSyntheticLambda1(i)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda1(19)).setIsBackground(true).build()).build();
    }

    public final DynamicColor surfaceContainerLowest() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_lowest").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(9)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(11)).setIsBackground(true).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_lowest").setPalette(new ColorSpec2025$$ExternalSyntheticLambda3(17)).setTone(new ColorSpec2025$$ExternalSyntheticLambda3(18)).setIsBackground(true).build()).build().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_container_lowest").setPalette(new ColorSpec2026$$ExternalSyntheticLambda8(11)).setTone(new ColorSpec2026$$ExternalSyntheticLambda0(1)).setIsBackground(true).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceDim() {
        return super.surfaceDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_dim").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(13)).setTone(new ColorSpec2026$$ExternalSyntheticLambda0(14)).setChromaMultiplier(new ColorSpec2026$$ExternalSyntheticLambda0(15)).setIsBackground(true).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiary() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(12)).setTone(new ColorSpec2026$$ExternalSyntheticLambda4(13)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(4);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda5).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(14));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda52 = new ColorSpec2026$$ExternalSyntheticLambda5(5);
        colorSpec2026$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, contrastCurve.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda52).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiaryContainer() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_container").setPalette(new ColorSpec2026$$ExternalSyntheticLambda0(2)).setTone(new ColorSpec2026$$ExternalSyntheticLambda0(3)).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(1);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda11).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda0(4)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025
    public final DynamicColor tertiaryDim() {
        return super.tertiaryDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, tertiary().toBuilder().setName("tertiary_dim").build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiaryFixed() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_fixed").setPalette(new ColorSpec2026$$ExternalSyntheticLambda1(21));
        int i = 22;
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda11 = new ColorSpec2026$$ExternalSyntheticLambda11(i);
        colorSpec2026$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2026$$ExternalSyntheticLambda11).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda11 colorSpec2026$$ExternalSyntheticLambda112 = new ColorSpec2026$$ExternalSyntheticLambda11(23);
        colorSpec2026$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda112).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda1(i)).build()).build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025, com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiaryFixedDim() {
        DynamicColor.Builder palette = CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_fixed_dim").setPalette(new ColorSpec2026$$ExternalSyntheticLambda4(10));
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda5 = new ColorSpec2026$$ExternalSyntheticLambda5(1);
        colorSpec2026$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder isBackground = palette.setTone(colorSpec2026$$ExternalSyntheticLambda5).setIsBackground(true);
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda52 = new ColorSpec2026$$ExternalSyntheticLambda5(2);
        colorSpec2026$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder background = isBackground.setBackground(colorSpec2026$$ExternalSyntheticLambda52);
        ColorSpec2026$$ExternalSyntheticLambda5 colorSpec2026$$ExternalSyntheticLambda53 = new ColorSpec2026$$ExternalSyntheticLambda5(3);
        colorSpec2026$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        return super.tertiaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2026, background.setToneDeltaPair(colorSpec2026$$ExternalSyntheticLambda53).setContrastCurve(new ColorSpec2026$$ExternalSyntheticLambda4(11)).build()).build();
    }
}
