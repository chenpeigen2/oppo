package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.ColorSpec2026;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import com.google.ux.material.libmonet.dynamiccolor.TonePolarity;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda30 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomDynamicColors f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ColorSpec2026 colorSpec2026 = MaterialDynamicColors.colorSpec;
        switch (i) {
            case 0:
                return CustomDynamicColors.widgetBackground();
            case 1:
                return CustomDynamicColors.underSurface();
            case 2:
                CustomDynamicColors customDynamicColors = this.f$0;
                return new ToneDeltaPair(customDynamicColors.shadeInactive(), customDynamicColors.shadeDisabled(), 15.0d, TonePolarity.LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 3:
                return CustomDynamicColors.widgetBackground();
            case 4:
                return CustomDynamicColors.widgetBackground();
            case 5:
                return this.f$0.shadeActive();
            case 6:
                CustomDynamicColors customDynamicColors2 = this.f$0;
                return new ToneDeltaPair(customDynamicColors2.onShadeActive(), customDynamicColors2.onShadeActiveVariant(), 20.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 7:
                CustomDynamicColors customDynamicColors3 = this.f$0;
                return new ToneDeltaPair(customDynamicColors3.clockHour(), customDynamicColors3.clockMinute(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 8:
                return this.f$0.themeAppRing();
            case 9:
                CustomDynamicColors customDynamicColors4 = this.f$0;
                return new ToneDeltaPair(customDynamicColors4.themeNotif(), customDynamicColors4.themeAppRing(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 10:
                this.f$0.mMdc.getClass();
                return colorSpec2026.surfaceContainerHigh();
            case 11:
                this.f$0.mMdc.getClass();
                return colorSpec2026.surfaceContainerLow();
            case 12:
                return CustomDynamicColors.widgetBackground();
            case 13:
                this.f$0.mMdc.getClass();
                return colorSpec2026.surfaceContainerLow();
            case 14:
                return CustomDynamicColors.underSurface();
            case 15:
                CustomDynamicColors customDynamicColors5 = this.f$0;
                return new ToneDeltaPair(customDynamicColors5.shadeActive(), customDynamicColors5.shadeInactive(), 30.0d, TonePolarity.LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 16:
                return this.f$0.shadeActive();
            case 17:
                this.f$0.mMdc.getClass();
                return colorSpec2026.surfaceContainerLow();
            case 18:
                this.f$0.mMdc.getClass();
                return colorSpec2026.surfaceContainerLow();
            case 19:
                return this.f$0.shadeInactive();
            case 20:
                CustomDynamicColors customDynamicColors6 = this.f$0;
                return new ToneDeltaPair(customDynamicColors6.onShadeInactive(), customDynamicColors6.onShadeInactiveVariant(), 10.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 21:
                return CustomDynamicColors.underSurface();
            case 22:
                return CustomDynamicColors.themeApp();
            default:
                return this.f$0.shadeInactive();
        }
    }
}
