package com.android.compose.theme;

import android.R;
import android.content.Context;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidColorScheme {
    public static final Companion Companion = new Companion();
    public long brandA;
    public long brandB;
    public long brandC;
    public long brandD;
    public long clockHour;
    public long clockMinute;
    public long clockSecond;
    public long onPrimaryFixed;
    public long onPrimaryFixedVariant;
    public long onSecondaryFixed;
    public long onSecondaryFixedVariant;
    public long onShadeActive;
    public long onShadeActiveVariant;
    public long onShadeInactive;
    public long onShadeInactiveVariant;
    public long onTertiaryFixed;
    public long onTertiaryFixedVariant;
    public long onThemeApp;
    public long overviewBackground;
    public long primaryFixed;
    public long primaryFixedDim;
    public long secondaryFixed;
    public long secondaryFixedDim;
    public long shadeActive;
    public long shadeDisabled;
    public long shadeInactive;
    public long surfaceEffect0;
    public long surfaceEffect0Fallback;
    public long surfaceEffect1;
    public long surfaceEffect2;
    public long surfaceEffect3;
    public long tertiaryFixed;
    public long tertiaryFixedDim;
    public long themeApp;
    public long themeAppRing;
    public long themeNotif;
    public long underSurface;
    public long weatherTemp;
    public long widgetBackground;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: color-WaAFU9c$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore, reason: not valid java name */
        public final long m5017x55688a97(Context context, int i) {
            return androidx.compose.ui.graphics.ColorKt.Color(context.getResources().getColor(i, context.getTheme()));
        }

        public final AndroidColorScheme invoke(Context context) {
            long jM5017x55688a97 = m5017x55688a97(context, R.color.system_primary_fixed);
            long jM5017x55688a972 = m5017x55688a97(context, R.color.system_primary_fixed_dim);
            long jM5017x55688a973 = m5017x55688a97(context, R.color.system_on_primary_fixed);
            long jM5017x55688a974 = m5017x55688a97(context, R.color.system_on_primary_fixed_variant);
            long jM5017x55688a975 = m5017x55688a97(context, R.color.system_secondary_fixed);
            long jM5017x55688a976 = m5017x55688a97(context, R.color.system_secondary_fixed_dim);
            long jM5017x55688a977 = m5017x55688a97(context, R.color.system_on_secondary_fixed);
            long jM5017x55688a978 = m5017x55688a97(context, R.color.system_on_secondary_fixed_variant);
            long jM5017x55688a979 = m5017x55688a97(context, R.color.system_tertiary_fixed);
            long jM5017x55688a9710 = m5017x55688a97(context, R.color.system_tertiary_fixed_dim);
            long jM5017x55688a9711 = m5017x55688a97(context, R.color.system_on_tertiary_fixed);
            long jM5017x55688a9712 = m5017x55688a97(context, R.color.system_on_tertiary_fixed_variant);
            long jM5017x55688a9713 = m5017x55688a97(context, R.color.dim_foreground_dark);
            long jM5017x55688a9714 = m5017x55688a97(context, R.color.dim_foreground_dark_disabled);
            long jM5017x55688a9715 = m5017x55688a97(context, R.color.dim_foreground_dark_inverse);
            long jM5017x55688a9716 = m5017x55688a97(context, R.color.dim_foreground_dark_inverse_disabled);
            long jM5017x55688a9717 = m5017x55688a97(context, R.color.dim_foreground_disabled_holo_dark);
            long jM5017x55688a9718 = m5017x55688a97(context, R.color.dim_foreground_disabled_holo_light);
            long jM5017x55688a9719 = m5017x55688a97(context, R.color.dim_foreground_holo_dark);
            long jM5017x55688a9720 = m5017x55688a97(context, R.color.dim_foreground_holo_light);
            long jM5017x55688a9721 = m5017x55688a97(context, R.color.dim_foreground_inverse_disabled_holo_dark);
            long jM5017x55688a9722 = m5017x55688a97(context, R.color.dim_foreground_inverse_disabled_holo_light);
            long jM5017x55688a9723 = m5017x55688a97(context, R.color.dim_foreground_inverse_holo_dark);
            long jM5017x55688a9724 = m5017x55688a97(context, R.color.dim_foreground_inverse_holo_light);
            long jM5017x55688a9725 = m5017x55688a97(context, R.color.dim_foreground_light);
            long jM5017x55688a9726 = m5017x55688a97(context, R.color.dim_foreground_light_disabled);
            long jM5017x55688a9727 = m5017x55688a97(context, R.color.dim_foreground_light_inverse);
            long jM5017x55688a9728 = m5017x55688a97(context, R.color.dim_foreground_light_inverse_disabled);
            long jM5017x55688a9729 = m5017x55688a97(context, R.color.error_color_material_light);
            long jM5017x55688a9730 = m5017x55688a97(context, R.color.facelock_spotlight_mask);
            long jM5017x55688a9731 = m5017x55688a97(context, R.color.floating_popup_divider_dark);
            long jM5017x55688a9732 = m5017x55688a97(context, R.color.floating_popup_divider_light);
            long jM5017x55688a9733 = m5017x55688a97(context, R.color.foreground_device_default_dark);
            long jM5017x55688a9734 = m5017x55688a97(context, R.color.foreground_device_default_light);
            long jM5017x55688a9735 = m5017x55688a97(context, R.color.edge_effect_device_default_dark);
            long jM5017x55688a9736 = m5017x55688a97(context, R.color.error_color_device_default_dark);
            long jM5017x55688a9737 = m5017x55688a97(context, R.color.error_color_device_default_light);
            long jM5017x55688a9738 = m5017x55688a97(context, R.color.error_color_material_dark);
            long jM5017x55688a9739 = m5017x55688a97(context, R.color.edge_effect_device_default_light);
            AndroidColorScheme androidColorScheme = new AndroidColorScheme();
            androidColorScheme.primaryFixed = jM5017x55688a97;
            androidColorScheme.primaryFixedDim = jM5017x55688a972;
            androidColorScheme.onPrimaryFixed = jM5017x55688a973;
            androidColorScheme.onPrimaryFixedVariant = jM5017x55688a974;
            androidColorScheme.secondaryFixed = jM5017x55688a975;
            androidColorScheme.secondaryFixedDim = jM5017x55688a976;
            androidColorScheme.onSecondaryFixed = jM5017x55688a977;
            androidColorScheme.onSecondaryFixedVariant = jM5017x55688a978;
            androidColorScheme.tertiaryFixed = jM5017x55688a979;
            androidColorScheme.tertiaryFixedDim = jM5017x55688a9710;
            androidColorScheme.onTertiaryFixed = jM5017x55688a9711;
            androidColorScheme.onTertiaryFixedVariant = jM5017x55688a9712;
            androidColorScheme.brandA = jM5017x55688a9713;
            androidColorScheme.brandB = jM5017x55688a9714;
            androidColorScheme.brandC = jM5017x55688a9715;
            androidColorScheme.brandD = jM5017x55688a9716;
            androidColorScheme.clockHour = jM5017x55688a9717;
            androidColorScheme.clockMinute = jM5017x55688a9718;
            androidColorScheme.clockSecond = jM5017x55688a9719;
            androidColorScheme.onShadeActive = jM5017x55688a9720;
            androidColorScheme.onShadeActiveVariant = jM5017x55688a9721;
            androidColorScheme.onShadeInactive = jM5017x55688a9722;
            androidColorScheme.onShadeInactiveVariant = jM5017x55688a9723;
            androidColorScheme.onThemeApp = jM5017x55688a9724;
            androidColorScheme.overviewBackground = jM5017x55688a9725;
            androidColorScheme.shadeActive = jM5017x55688a9726;
            androidColorScheme.shadeDisabled = jM5017x55688a9727;
            androidColorScheme.shadeInactive = jM5017x55688a9728;
            androidColorScheme.themeApp = jM5017x55688a9729;
            androidColorScheme.themeAppRing = jM5017x55688a9730;
            androidColorScheme.themeNotif = jM5017x55688a9731;
            androidColorScheme.underSurface = jM5017x55688a9732;
            androidColorScheme.weatherTemp = jM5017x55688a9733;
            androidColorScheme.widgetBackground = jM5017x55688a9734;
            androidColorScheme.surfaceEffect0 = jM5017x55688a9735;
            androidColorScheme.surfaceEffect1 = jM5017x55688a9736;
            androidColorScheme.surfaceEffect2 = jM5017x55688a9737;
            androidColorScheme.surfaceEffect3 = jM5017x55688a9738;
            androidColorScheme.surfaceEffect0Fallback = jM5017x55688a9739;
            VarHandle.storeStoreFence();
            return androidColorScheme;
        }
    }

    /* renamed from: getBrandA-0d7_KjU, reason: not valid java name */
    public final long m4978getBrandA0d7_KjU() {
        return this.brandA;
    }

    /* renamed from: getBrandB-0d7_KjU, reason: not valid java name */
    public final long m4979getBrandB0d7_KjU() {
        return this.brandB;
    }

    /* renamed from: getBrandC-0d7_KjU, reason: not valid java name */
    public final long m4980getBrandC0d7_KjU() {
        return this.brandC;
    }

    /* renamed from: getBrandD-0d7_KjU, reason: not valid java name */
    public final long m4981getBrandD0d7_KjU() {
        return this.brandD;
    }

    /* renamed from: getClockHour-0d7_KjU, reason: not valid java name */
    public final long m4982getClockHour0d7_KjU() {
        return this.clockHour;
    }

    /* renamed from: getClockMinute-0d7_KjU, reason: not valid java name */
    public final long m4983getClockMinute0d7_KjU() {
        return this.clockMinute;
    }

    /* renamed from: getClockSecond-0d7_KjU, reason: not valid java name */
    public final long m4984getClockSecond0d7_KjU() {
        return this.clockSecond;
    }

    /* renamed from: getOnPrimaryFixed-0d7_KjU, reason: not valid java name */
    public final long m4985getOnPrimaryFixed0d7_KjU() {
        return this.onPrimaryFixed;
    }

    /* renamed from: getOnPrimaryFixedVariant-0d7_KjU, reason: not valid java name */
    public final long m4986getOnPrimaryFixedVariant0d7_KjU() {
        return this.onPrimaryFixedVariant;
    }

    /* renamed from: getOnSecondaryFixed-0d7_KjU, reason: not valid java name */
    public final long m4987getOnSecondaryFixed0d7_KjU() {
        return this.onSecondaryFixed;
    }

    /* renamed from: getOnSecondaryFixedVariant-0d7_KjU, reason: not valid java name */
    public final long m4988getOnSecondaryFixedVariant0d7_KjU() {
        return this.onSecondaryFixedVariant;
    }

    /* renamed from: getOnShadeActive-0d7_KjU, reason: not valid java name */
    public final long m4989getOnShadeActive0d7_KjU() {
        return this.onShadeActive;
    }

    /* renamed from: getOnShadeActiveVariant-0d7_KjU, reason: not valid java name */
    public final long m4990getOnShadeActiveVariant0d7_KjU() {
        return this.onShadeActiveVariant;
    }

    /* renamed from: getOnShadeInactive-0d7_KjU, reason: not valid java name */
    public final long m4991getOnShadeInactive0d7_KjU() {
        return this.onShadeInactive;
    }

    /* renamed from: getOnShadeInactiveVariant-0d7_KjU, reason: not valid java name */
    public final long m4992getOnShadeInactiveVariant0d7_KjU() {
        return this.onShadeInactiveVariant;
    }

    /* renamed from: getOnTertiaryFixed-0d7_KjU, reason: not valid java name */
    public final long m4993getOnTertiaryFixed0d7_KjU() {
        return this.onTertiaryFixed;
    }

    /* renamed from: getOnTertiaryFixedVariant-0d7_KjU, reason: not valid java name */
    public final long m4994getOnTertiaryFixedVariant0d7_KjU() {
        return this.onTertiaryFixedVariant;
    }

    /* renamed from: getOnThemeApp-0d7_KjU, reason: not valid java name */
    public final long m4995getOnThemeApp0d7_KjU() {
        return this.onThemeApp;
    }

    /* renamed from: getOverviewBackground-0d7_KjU, reason: not valid java name */
    public final long m4996getOverviewBackground0d7_KjU() {
        return this.overviewBackground;
    }

    /* renamed from: getPrimaryFixed-0d7_KjU, reason: not valid java name */
    public final long m4997getPrimaryFixed0d7_KjU() {
        return this.primaryFixed;
    }

    /* renamed from: getPrimaryFixedDim-0d7_KjU, reason: not valid java name */
    public final long m4998getPrimaryFixedDim0d7_KjU() {
        return this.primaryFixedDim;
    }

    /* renamed from: getSecondaryFixed-0d7_KjU, reason: not valid java name */
    public final long m4999getSecondaryFixed0d7_KjU() {
        return this.secondaryFixed;
    }

    /* renamed from: getSecondaryFixedDim-0d7_KjU, reason: not valid java name */
    public final long m5000getSecondaryFixedDim0d7_KjU() {
        return this.secondaryFixedDim;
    }

    /* renamed from: getShadeActive-0d7_KjU, reason: not valid java name */
    public final long m5001getShadeActive0d7_KjU() {
        return this.shadeActive;
    }

    /* renamed from: getShadeDisabled-0d7_KjU, reason: not valid java name */
    public final long m5002getShadeDisabled0d7_KjU() {
        return this.shadeDisabled;
    }

    /* renamed from: getShadeInactive-0d7_KjU, reason: not valid java name */
    public final long m5003getShadeInactive0d7_KjU() {
        return this.shadeInactive;
    }

    /* renamed from: getSurfaceEffect0-0d7_KjU, reason: not valid java name */
    public final long m5004getSurfaceEffect00d7_KjU() {
        return this.surfaceEffect0;
    }

    /* renamed from: getSurfaceEffect0Fallback-0d7_KjU, reason: not valid java name */
    public final long m5005getSurfaceEffect0Fallback0d7_KjU() {
        return this.surfaceEffect0Fallback;
    }

    /* renamed from: getSurfaceEffect1-0d7_KjU, reason: not valid java name */
    public final long m5006getSurfaceEffect10d7_KjU() {
        return this.surfaceEffect1;
    }

    /* renamed from: getSurfaceEffect2-0d7_KjU, reason: not valid java name */
    public final long m5007getSurfaceEffect20d7_KjU() {
        return this.surfaceEffect2;
    }

    /* renamed from: getSurfaceEffect3-0d7_KjU, reason: not valid java name */
    public final long m5008getSurfaceEffect30d7_KjU() {
        return this.surfaceEffect3;
    }

    /* renamed from: getTertiaryFixed-0d7_KjU, reason: not valid java name */
    public final long m5009getTertiaryFixed0d7_KjU() {
        return this.tertiaryFixed;
    }

    /* renamed from: getTertiaryFixedDim-0d7_KjU, reason: not valid java name */
    public final long m5010getTertiaryFixedDim0d7_KjU() {
        return this.tertiaryFixedDim;
    }

    /* renamed from: getThemeApp-0d7_KjU, reason: not valid java name */
    public final long m5011getThemeApp0d7_KjU() {
        return this.themeApp;
    }

    /* renamed from: getThemeAppRing-0d7_KjU, reason: not valid java name */
    public final long m5012getThemeAppRing0d7_KjU() {
        return this.themeAppRing;
    }

    /* renamed from: getThemeNotif-0d7_KjU, reason: not valid java name */
    public final long m5013getThemeNotif0d7_KjU() {
        return this.themeNotif;
    }

    /* renamed from: getUnderSurface-0d7_KjU, reason: not valid java name */
    public final long m5014getUnderSurface0d7_KjU() {
        return this.underSurface;
    }

    /* renamed from: getWeatherTemp-0d7_KjU, reason: not valid java name */
    public final long m5015getWeatherTemp0d7_KjU() {
        return this.weatherTemp;
    }

    /* renamed from: getWidgetBackground-0d7_KjU, reason: not valid java name */
    public final long m5016getWidgetBackground0d7_KjU() {
        return this.widgetBackground;
    }
}
