package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomDynamicColors {
    public List allColors;
    public MaterialDynamicColors mMdc;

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

    public static double tMaxC(com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette, double d, double d2) {
        return MathUtils.clampDouble(d, d2, findBestToneForChroma(tonalPalette.getHue(), tonalPalette.getChroma() * 1.0d, 100.0d, true));
    }

    public static DynamicColor themeApp() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("theme_app").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(12)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(13)).setIsBackground(true).build();
    }

    public static DynamicColor underSurface() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("under_surface").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(10)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(11)).setIsBackground(true).build();
    }

    public static DynamicColor widgetBackground() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("widget_background").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(24)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(25)).setIsBackground(true).build();
    }

    public final DynamicColor clockHour() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("clock_hour").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(0)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(22)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(0);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda28(23));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(7);
        customDynamicColors$$ExternalSyntheticLambda302.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(customDynamicColors$$ExternalSyntheticLambda302).build();
    }

    public final DynamicColor clockMinute() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("clock_minute").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(12)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(13)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(12);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        return isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(14)).build();
    }

    public final DynamicColor onShadeActive() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_shade_active").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(19)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(20)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(5);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda28(21));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(6);
        customDynamicColors$$ExternalSyntheticLambda302.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(customDynamicColors$$ExternalSyntheticLambda302).build();
    }

    public final DynamicColor onShadeActiveVariant() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_shade_active_variant").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(21)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(22)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(16);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        return isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(23)).build();
    }

    public final DynamicColor onShadeInactive() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_shade_inactive").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda79(2)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(19)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(19);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda79(3));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(20);
        customDynamicColors$$ExternalSyntheticLambda302.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(customDynamicColors$$ExternalSyntheticLambda302).build();
    }

    public final DynamicColor onShadeInactiveVariant() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_shade_inactive_variant").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda79(12)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda79(13)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(23);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        return isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda79(14)).build();
    }

    public final DynamicColor shadeActive() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("shade_active").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(18)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(19)).setIsBackground(true);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(14);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(20));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(15);
        customDynamicColors$$ExternalSyntheticLambda302.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(customDynamicColors$$ExternalSyntheticLambda302).build();
    }

    public final DynamicColor shadeDisabled() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("shade_disabled").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda79(6)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda79(7)).setIsBackground(false);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(21);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        return isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda79(8)).build();
    }

    public final DynamicColor shadeInactive() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("shade_inactive").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(1)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(2)).setIsBackground(true);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(1);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda28(3));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(2);
        customDynamicColors$$ExternalSyntheticLambda302.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(customDynamicColors$$ExternalSyntheticLambda302).build();
    }

    public final DynamicColor themeAppRing() {
        DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("theme_app_ring").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(3)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(4)).setIsBackground(true);
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(10);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        return isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(5)).build();
    }

    public final DynamicColor themeNotif() {
        DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("theme_notif").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(24)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(25));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(8);
        customDynamicColors$$ExternalSyntheticLambda30.f$0 = this;
        VarHandle.storeStoreFence();
        DynamicColor.Builder contrastCurve = tone.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda28(26));
        CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(9);
        customDynamicColors$$ExternalSyntheticLambda302.f$0 = this;
        VarHandle.storeStoreFence();
        return contrastCurve.setToneDeltaPair(customDynamicColors$$ExternalSyntheticLambda302).build();
    }
}
