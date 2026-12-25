package com.android.compose.theme;

import android.R;
import android.content.Context;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.material3.MotionScheme;
import com.android.compose.theme.AndroidColorScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PlatformThemeKt {
    private static final MotionScheme ExpressiveMotionScheme = MotionScheme.Companion.expressive();

    /* JADX WARN: Removed duplicated region for block: B:100:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0127 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PlatformTheme(boolean r16, kotlin.jvm.functions.Function2 r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.theme.PlatformThemeKt.PlatformTheme(boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final ColorScheme access$platformColorScheme(Context context, boolean z) {
        if (z) {
            ColorScheme colorSchemeDynamicDarkColorScheme = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
            AndroidColorScheme.Companion companion = AndroidColorScheme.Companion;
            return colorSchemeDynamicDarkColorScheme.m1154copy_VG5OTI(colorSchemeDynamicDarkColorScheme.primary, colorSchemeDynamicDarkColorScheme.onPrimary, colorSchemeDynamicDarkColorScheme.primaryContainer, colorSchemeDynamicDarkColorScheme.onPrimaryContainer, companion.m5017x55688a97(context, R.color.SIM_dark_mode_color_blue), colorSchemeDynamicDarkColorScheme.secondary, colorSchemeDynamicDarkColorScheme.onSecondary, colorSchemeDynamicDarkColorScheme.secondaryContainer, colorSchemeDynamicDarkColorScheme.onSecondaryContainer, colorSchemeDynamicDarkColorScheme.tertiary, colorSchemeDynamicDarkColorScheme.onTertiary, colorSchemeDynamicDarkColorScheme.tertiaryContainer, colorSchemeDynamicDarkColorScheme.onTertiaryContainer, colorSchemeDynamicDarkColorScheme.background, colorSchemeDynamicDarkColorScheme.onBackground, colorSchemeDynamicDarkColorScheme.surface, colorSchemeDynamicDarkColorScheme.onSurface, colorSchemeDynamicDarkColorScheme.surfaceVariant, colorSchemeDynamicDarkColorScheme.onSurfaceVariant, colorSchemeDynamicDarkColorScheme.surfaceTint, companion.m5017x55688a97(context, R.color.SIM_dark_mode_color_cyan), companion.m5017x55688a97(context, R.color.SIM_color_purple), companion.m5017x55688a97(context, R.color.system_error_dark), companion.m5017x55688a97(context, R.color.system_on_error_dark), companion.m5017x55688a97(context, R.color.system_error_container_dark), companion.m5017x55688a97(context, R.color.system_on_error_container_dark), colorSchemeDynamicDarkColorScheme.outline, colorSchemeDynamicDarkColorScheme.outlineVariant, colorSchemeDynamicDarkColorScheme.scrim, colorSchemeDynamicDarkColorScheme.surfaceBright, colorSchemeDynamicDarkColorScheme.surfaceDim, colorSchemeDynamicDarkColorScheme.surfaceContainer, colorSchemeDynamicDarkColorScheme.surfaceContainerHigh, colorSchemeDynamicDarkColorScheme.surfaceContainerHighest, colorSchemeDynamicDarkColorScheme.surfaceContainerLow, colorSchemeDynamicDarkColorScheme.surfaceContainerLowest, colorSchemeDynamicDarkColorScheme.primaryFixed, colorSchemeDynamicDarkColorScheme.primaryFixedDim, colorSchemeDynamicDarkColorScheme.onPrimaryFixed, colorSchemeDynamicDarkColorScheme.onPrimaryFixedVariant, colorSchemeDynamicDarkColorScheme.secondaryFixed, colorSchemeDynamicDarkColorScheme.secondaryFixedDim, colorSchemeDynamicDarkColorScheme.onSecondaryFixed, colorSchemeDynamicDarkColorScheme.onSecondaryFixedVariant, colorSchemeDynamicDarkColorScheme.tertiaryFixed, colorSchemeDynamicDarkColorScheme.tertiaryFixedDim, colorSchemeDynamicDarkColorScheme.onTertiaryFixed, colorSchemeDynamicDarkColorScheme.onTertiaryFixedVariant);
        }
        ColorScheme colorSchemeDynamicLightColorScheme = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        AndroidColorScheme.Companion companion2 = AndroidColorScheme.Companion;
        return colorSchemeDynamicLightColorScheme.m1154copy_VG5OTI(colorSchemeDynamicLightColorScheme.primary, colorSchemeDynamicLightColorScheme.onPrimary, colorSchemeDynamicLightColorScheme.primaryContainer, colorSchemeDynamicLightColorScheme.onPrimaryContainer, companion2.m5017x55688a97(context, R.color.SIM_color_blue), colorSchemeDynamicLightColorScheme.secondary, colorSchemeDynamicLightColorScheme.onSecondary, colorSchemeDynamicLightColorScheme.secondaryContainer, colorSchemeDynamicLightColorScheme.onSecondaryContainer, colorSchemeDynamicLightColorScheme.tertiary, colorSchemeDynamicLightColorScheme.onTertiary, colorSchemeDynamicLightColorScheme.tertiaryContainer, colorSchemeDynamicLightColorScheme.onTertiaryContainer, colorSchemeDynamicLightColorScheme.background, colorSchemeDynamicLightColorScheme.onBackground, colorSchemeDynamicLightColorScheme.surface, colorSchemeDynamicLightColorScheme.onSurface, colorSchemeDynamicLightColorScheme.surfaceVariant, colorSchemeDynamicLightColorScheme.onSurfaceVariant, colorSchemeDynamicLightColorScheme.surfaceTint, companion2.m5017x55688a97(context, R.color.SIM_color_cyan), companion2.m5017x55688a97(context, R.color.GM2_grey_800), companion2.m5017x55688a97(context, R.color.system_error_light), companion2.m5017x55688a97(context, R.color.system_on_error_light), companion2.m5017x55688a97(context, R.color.system_error_container_light), companion2.m5017x55688a97(context, R.color.system_on_error_container_light), colorSchemeDynamicLightColorScheme.outline, colorSchemeDynamicLightColorScheme.outlineVariant, colorSchemeDynamicLightColorScheme.scrim, colorSchemeDynamicLightColorScheme.surfaceBright, colorSchemeDynamicLightColorScheme.surfaceDim, colorSchemeDynamicLightColorScheme.surfaceContainer, colorSchemeDynamicLightColorScheme.surfaceContainerHigh, colorSchemeDynamicLightColorScheme.surfaceContainerHighest, colorSchemeDynamicLightColorScheme.surfaceContainerLow, colorSchemeDynamicLightColorScheme.surfaceContainerLowest, colorSchemeDynamicLightColorScheme.primaryFixed, colorSchemeDynamicLightColorScheme.primaryFixedDim, colorSchemeDynamicLightColorScheme.onPrimaryFixed, colorSchemeDynamicLightColorScheme.onPrimaryFixedVariant, colorSchemeDynamicLightColorScheme.secondaryFixed, colorSchemeDynamicLightColorScheme.secondaryFixedDim, colorSchemeDynamicLightColorScheme.onSecondaryFixed, colorSchemeDynamicLightColorScheme.onSecondaryFixedVariant, colorSchemeDynamicLightColorScheme.tertiaryFixed, colorSchemeDynamicLightColorScheme.tertiaryFixedDim, colorSchemeDynamicLightColorScheme.onTertiaryFixed, colorSchemeDynamicLightColorScheme.onTertiaryFixedVariant);
    }
}
