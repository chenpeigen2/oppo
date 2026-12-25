package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomDynamicColors f$0;

    public /* synthetic */ CustomDynamicColors$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return CustomDynamicColors.widgetBackground();
            case 1:
                return this.f$0.onShadeInactive();
            case 2:
                return this.f$0.onShadeInactiveVariant();
            case 3:
                return this.f$0.clockHour();
            case 4:
                return this.f$0.shadeDisabled();
            case 5:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("overview_background").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(14)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(15)).setIsBackground(true).build();
            case 6:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_effect_0").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(9)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(10)).setIsBackground(true).setOpacity(new CustomDynamicColors$$ExternalSyntheticLambda41(11)).build();
            case 7:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_effect_1").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(0)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(1)).setIsBackground(true).setOpacity(new CustomDynamicColors$$ExternalSyntheticLambda41(2)).build();
            case 8:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_effect_2").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(27)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(28)).setIsBackground(true).setOpacity(new CustomDynamicColors$$ExternalSyntheticLambda28(29)).build();
            case 9:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_effect_3").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(4)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(5)).setIsBackground(true).setOpacity(new CustomDynamicColors$$ExternalSyntheticLambda28(6)).build();
            case 10:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("surface_effect_0_fallback").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda79(4)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda79(5)).setIsBackground(true).build();
            case 11:
                return this.f$0.clockMinute();
            case 12:
                CustomDynamicColors customDynamicColors = this.f$0;
                DynamicColor.Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m("clock_second").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(7)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(8)).setIsBackground(false);
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda30 = new CustomDynamicColors$$ExternalSyntheticLambda30(3);
                customDynamicColors$$ExternalSyntheticLambda30.f$0 = customDynamicColors;
                VarHandle.storeStoreFence();
                return isBackground.setBackground(customDynamicColors$$ExternalSyntheticLambda30).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda28(9)).build();
            case 13:
                CustomDynamicColors customDynamicColors2 = this.f$0;
                DynamicColor.Builder isBackground2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("weather_temp").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda28(16)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(17)).setIsBackground(false);
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda302 = new CustomDynamicColors$$ExternalSyntheticLambda30(4);
                customDynamicColors$$ExternalSyntheticLambda302.f$0 = customDynamicColors2;
                VarHandle.storeStoreFence();
                return isBackground2.setBackground(customDynamicColors$$ExternalSyntheticLambda302).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda28(18)).build();
            case 14:
                return CustomDynamicColors.themeApp();
            case 15:
                CustomDynamicColors customDynamicColors3 = this.f$0;
                DynamicColor.Builder isBackground3 = CustomDynamicColors$$ExternalSyntheticOutline0.m("on_theme_app").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda79(9)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda79(10)).setIsBackground(false);
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda303 = new CustomDynamicColors$$ExternalSyntheticLambda30(22);
                customDynamicColors$$ExternalSyntheticLambda303.f$0 = customDynamicColors3;
                VarHandle.storeStoreFence();
                return isBackground3.setBackground(customDynamicColors$$ExternalSyntheticLambda303).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda79(11)).build();
            case 16:
                return this.f$0.themeAppRing();
            case 17:
                return this.f$0.themeNotif();
            case 18:
                CustomDynamicColors customDynamicColors4 = this.f$0;
                DynamicColor.Builder tone = CustomDynamicColors$$ExternalSyntheticOutline0.m("brand_a").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(29)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda79(0));
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda304 = new CustomDynamicColors$$ExternalSyntheticLambda30(18);
                customDynamicColors$$ExternalSyntheticLambda304.f$0 = customDynamicColors4;
                VarHandle.storeStoreFence();
                return tone.setBackground(customDynamicColors$$ExternalSyntheticLambda304).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda79(1)).build();
            case 19:
                CustomDynamicColors customDynamicColors5 = this.f$0;
                DynamicColor.Builder tone2 = CustomDynamicColors$$ExternalSyntheticOutline0.m("brand_b").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(26)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(27));
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda305 = new CustomDynamicColors$$ExternalSyntheticLambda30(17);
                customDynamicColors$$ExternalSyntheticLambda305.f$0 = customDynamicColors5;
                VarHandle.storeStoreFence();
                return tone2.setBackground(customDynamicColors$$ExternalSyntheticLambda305).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(28)).build();
            case 20:
                CustomDynamicColors customDynamicColors6 = this.f$0;
                DynamicColor.Builder tone3 = CustomDynamicColors$$ExternalSyntheticOutline0.m("brand_c").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(6)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(7));
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda306 = new CustomDynamicColors$$ExternalSyntheticLambda30(11);
                customDynamicColors$$ExternalSyntheticLambda306.f$0 = customDynamicColors6;
                VarHandle.storeStoreFence();
                return tone3.setBackground(customDynamicColors$$ExternalSyntheticLambda306).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(8)).build();
            case 21:
                CustomDynamicColors customDynamicColors7 = this.f$0;
                DynamicColor.Builder tone4 = CustomDynamicColors$$ExternalSyntheticOutline0.m("brand_d").setPalette(new CustomDynamicColors$$ExternalSyntheticLambda41(15)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda41(16));
                CustomDynamicColors$$ExternalSyntheticLambda30 customDynamicColors$$ExternalSyntheticLambda307 = new CustomDynamicColors$$ExternalSyntheticLambda30(13);
                customDynamicColors$$ExternalSyntheticLambda307.f$0 = customDynamicColors7;
                VarHandle.storeStoreFence();
                return tone4.setBackground(customDynamicColors$$ExternalSyntheticLambda307).setContrastCurve(new CustomDynamicColors$$ExternalSyntheticLambda41(17)).build();
            case 22:
                return CustomDynamicColors.underSurface();
            case 23:
                return this.f$0.shadeActive();
            case 24:
                return this.f$0.onShadeActive();
            case 25:
                return this.f$0.onShadeActiveVariant();
            default:
                return this.f$0.shadeInactive();
        }
    }
}
