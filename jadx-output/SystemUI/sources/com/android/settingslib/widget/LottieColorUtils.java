package com.android.settingslib.widget;

import android.content.Context;
import android.graphics.ColorFilter;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.android.systemui.R;
import com.android.systemui.log.table.TableChange;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LottieColorUtils {
    public static final Map DARK_TO_LIGHT_THEME_COLOR_MAP;
    public static final Map MATERIAL_COLOR_MAP;

    static {
        Integer numValueOf = Integer.valueOf(R.color.settingslib_color_red500);
        Integer numValueOf2 = Integer.valueOf(R.color.settingslib_color_green500);
        DARK_TO_LIGHT_THEME_COLOR_MAP = Map.ofEntries(Map.entry(".grey200", Integer.valueOf(R.color.settingslib_color_grey800)), Map.entry(".grey600", Integer.valueOf(R.color.settingslib_color_grey400)), Map.entry(".grey800", Integer.valueOf(R.color.settingslib_color_grey300)), Map.entry(".grey900", Integer.valueOf(R.color.settingslib_color_grey50)), Map.entry(".red100", numValueOf), Map.entry(".red200", numValueOf), Map.entry(".red400", Integer.valueOf(R.color.settingslib_color_red600)), Map.entry(".black", Integer.valueOf(android.R.color.white)), Map.entry(".blue200", Integer.valueOf(R.color.settingslib_color_blue700)), Map.entry(".blue400", Integer.valueOf(R.color.settingslib_color_blue600)), Map.entry(".green100", numValueOf2), Map.entry(".green200", numValueOf2), Map.entry(".green400", Integer.valueOf(R.color.settingslib_color_green600)), Map.entry(".cream", Integer.valueOf(R.color.settingslib_color_charcoal)));
        Integer numValueOf3 = Integer.valueOf(R.color.settingslib_materialColorPrimary);
        Integer numValueOf4 = Integer.valueOf(R.color.settingslib_materialColorOnPrimary);
        Integer numValueOf5 = Integer.valueOf(R.color.settingslib_materialColorPrimaryContainer);
        Integer numValueOf6 = Integer.valueOf(R.color.settingslib_materialColorOnPrimaryContainer);
        Integer numValueOf7 = Integer.valueOf(R.color.settingslib_materialColorPrimaryInverse);
        Integer numValueOf8 = Integer.valueOf(R.color.settingslib_materialColorPrimaryFixed);
        Integer numValueOf9 = Integer.valueOf(R.color.settingslib_materialColorSecondary);
        Integer numValueOf10 = Integer.valueOf(R.color.settingslib_materialColorOnSecondary);
        Integer numValueOf11 = Integer.valueOf(R.color.settingslib_materialColorSecondaryContainer);
        Integer numValueOf12 = Integer.valueOf(R.color.settingslib_materialColorOnSecondaryContainer);
        Integer numValueOf13 = Integer.valueOf(R.color.settingslib_materialColorTertiary);
        Integer numValueOf14 = Integer.valueOf(R.color.settingslib_materialColorOnTertiary);
        Integer numValueOf15 = Integer.valueOf(R.color.settingslib_materialColorTertiaryContainer);
        Integer numValueOf16 = Integer.valueOf(R.color.settingslib_materialColorOnTertiaryContainer);
        Integer numValueOf17 = Integer.valueOf(R.color.settingslib_materialColorTertiaryFixedDim);
        Integer numValueOf18 = Integer.valueOf(R.color.settingslib_materialColorOnTertiaryFixed);
        MATERIAL_COLOR_MAP = Map.ofEntries(Map.entry(".primary", numValueOf3), Map.entry(".onPrimary", numValueOf4), Map.entry(".primaryContainer", numValueOf5), Map.entry(".onPrimaryContainer", numValueOf6), Map.entry(".primaryInverse", numValueOf7), Map.entry(".primaryFixed", numValueOf8), Map.entry(".primaryFixedDim", Integer.valueOf(R.color.settingslib_materialColorPrimaryFixedDim)), Map.entry(".onPrimaryFixed", Integer.valueOf(R.color.settingslib_materialColorOnPrimaryFixed)), Map.entry(".onPrimaryFixedVariant", Integer.valueOf(R.color.settingslib_materialColorOnPrimaryFixedVariant)), Map.entry(".secondary", numValueOf9), Map.entry(".onSecondary", numValueOf10), Map.entry(".secondaryContainer", numValueOf11), Map.entry(".onSecondaryContainer", numValueOf12), Map.entry(".secondaryFixed", Integer.valueOf(R.color.settingslib_materialColorSecondaryFixed)), Map.entry(".secondaryFixedDim", Integer.valueOf(R.color.settingslib_materialColorSecondaryFixedDim)), Map.entry(".onSecondaryFixed", Integer.valueOf(R.color.settingslib_materialColorOnSecondaryFixed)), Map.entry(".onSecondaryFixedVariant", Integer.valueOf(R.color.settingslib_materialColorOnSecondaryFixedVariant)), Map.entry(".tertiary", numValueOf13), Map.entry(".onTertiary", numValueOf14), Map.entry(".tertiaryContainer", numValueOf15), Map.entry(".onTertiaryContainer", numValueOf16), Map.entry(".tertiaryFixed", Integer.valueOf(R.color.settingslib_materialColorTertiaryFixed)), Map.entry(".tertiaryFixedDim", numValueOf17), Map.entry(".onTertiaryFixed", numValueOf18), Map.entry(".onTertiaryFixedVariant", Integer.valueOf(R.color.settingslib_materialColorOnTertiaryFixedVariant)), Map.entry(".error", Integer.valueOf(R.color.settingslib_materialColorError)), Map.entry(".onError", Integer.valueOf(R.color.settingslib_materialColorOnError)), Map.entry(".errorContainer", Integer.valueOf(R.color.settingslib_materialColorErrorContainer)), Map.entry(".onErrorContainer", Integer.valueOf(R.color.settingslib_materialColorOnErrorContainer)), Map.entry(".outline", Integer.valueOf(R.color.settingslib_materialColorOutline)), Map.entry(".outlineVariant", Integer.valueOf(R.color.settingslib_materialColorOutlineVariant)), Map.entry(".background", Integer.valueOf(R.color.settingslib_materialColorBackground)), Map.entry(".onBackground", Integer.valueOf(R.color.settingslib_materialColorOnBackground)), Map.entry(".surface", Integer.valueOf(R.color.settingslib_materialColorSurface)), Map.entry(".onSurface", Integer.valueOf(R.color.settingslib_materialColorOnSurface)), Map.entry(".surfaceVariant", Integer.valueOf(R.color.settingslib_materialColorSurfaceVariant)), Map.entry(".onSurfaceVariant", Integer.valueOf(R.color.settingslib_materialColorOnSurfaceVariant)), Map.entry(".surfaceInverse", Integer.valueOf(R.color.settingslib_materialColorSurfaceInverse)), Map.entry(".onSurfaceInverse", Integer.valueOf(R.color.settingslib_materialColorOnSurfaceInverse)), Map.entry(".inverseSurface", Integer.valueOf(R.color.settingslib_materialColorSurfaceInverse)), Map.entry(".inverseOnSurface", Integer.valueOf(R.color.settingslib_materialColorOnSurfaceInverse)), Map.entry(".surfaceBright", Integer.valueOf(R.color.settingslib_materialColorSurfaceBright)), Map.entry(".surfaceDim", Integer.valueOf(R.color.settingslib_materialColorSurfaceDim)), Map.entry(".surfaceContainer", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainer)), Map.entry(".surfaceContainerLow", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerLow)), Map.entry(".surfaceContainerLowest", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerLowest)), Map.entry(".surfaceContainerHigh", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerHigh)), Map.entry(".surfaceContainerHighest", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerHighest)));
        Map.ofEntries(Map.entry(".illoBg1", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerLowest)), Map.entry(".illoBg2", Integer.valueOf(R.color.settingslib_materialColorSurface)), Map.entry(".illoBg3", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainer)), Map.entry(".illoBg4", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerHigh)), Map.entry(".illoAccentSubtle1", Integer.valueOf(R.color.settingslib_materialColorSurfaceBright)), Map.entry(".illoAccentSubtle2", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerHighest)), Map.entry(".illoAccentSubtle3", Integer.valueOf(R.color.settingslib_materialColorSurfaceContainerLow)), Map.entry(".illoAccentSubtle4", Integer.valueOf(R.color.settingslib_materialColorSurfaceDim)), Map.entry(".illoAccentDynamic1", Integer.valueOf(R.color.settingslib_materialColorOutlineVariant)), Map.entry(".illoAccentDynamic2", Integer.valueOf(R.color.settingslib_materialColorOutline)), Map.entry(".illoAccentDynamic3", Integer.valueOf(R.color.settingslib_materialColorOnSurfaceVariant)), Map.entry(".illoCoreTheme0", numValueOf4), Map.entry(".illoCoreTheme1", numValueOf6), Map.entry(".illoCoreTheme2", numValueOf5), Map.entry(".illoCoreTheme3", numValueOf3), Map.entry(".illoCoreSecondary0", numValueOf10), Map.entry(".illoCoreSecondary1", numValueOf12), Map.entry(".illoCoreSecondary2", numValueOf11), Map.entry(".illoCoreSecondary3", numValueOf9), Map.entry(".illoCoreTertiary0", numValueOf14), Map.entry(".illoCoreTertiary1", numValueOf16), Map.entry(".illoCoreTertiary2", numValueOf15), Map.entry(".illoCoreTertiary3", numValueOf13), Map.entry(".illoInverse1", numValueOf7), Map.entry(".illoFixed1", numValueOf8), Map.entry(".illoFixed2", numValueOf17), Map.entry(".illoFixed3", numValueOf18), Map.entry(".illoSkinTone1", Integer.valueOf(R.color.illo_skin_tone_1)), Map.entry(".illoSkinTone2", Integer.valueOf(R.color.illo_skin_tone_2)), Map.entry(".illoSkinTone3", Integer.valueOf(R.color.illo_skin_tone_3)), Map.entry(".illoSkinTone4", Integer.valueOf(R.color.illo_skin_tone_4)), Map.entry(".illoSkinTone5", Integer.valueOf(R.color.illo_skin_tone_5)), Map.entry(".illoSkinTone6", Integer.valueOf(R.color.illo_skin_tone_6)), Map.entry(".illoFixedBlack", Integer.valueOf(R.color.illo_fixed_black)), Map.entry(".illoFixedWhite", Integer.valueOf(R.color.illo_fixed_white)), Map.entry(".illoInverseBlack", Integer.valueOf(R.color.illo_inverse_black)), Map.entry(".illoInverseWhite", Integer.valueOf(R.color.illo_inverse_white)), Map.entry(".illoError1", Integer.valueOf(R.color.illo_error_1)), Map.entry(".illoError2", Integer.valueOf(R.color.illo_error_2)), Map.entry(".illoError3", Integer.valueOf(R.color.illo_error_3)), Map.entry(".illoWarning1", Integer.valueOf(R.color.illo_warning_1)), Map.entry(".illoWarning2", Integer.valueOf(R.color.illo_warning_2)), Map.entry(".illoWarning3", Integer.valueOf(R.color.illo_warning_3)), Map.entry(".illoPositive1", Integer.valueOf(R.color.illo_positive_1)), Map.entry(".illoPositive2", Integer.valueOf(R.color.illo_positive_2)), Map.entry(".illoPositive3", Integer.valueOf(R.color.illo_positive_3)));
    }

    public static void applyDynamicColors(Context context, LottieAnimationView lottieAnimationView) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return;
        }
        for (String str : DARK_TO_LIGHT_THEME_COLOR_MAP.keySet()) {
            int color = context.getColor(((Integer) DARK_TO_LIGHT_THEME_COLOR_MAP.get(str)).intValue());
            KeyPath keyPath = new KeyPath(TableChange.IS_INITIAL_PREFIX, str, TableChange.IS_INITIAL_PREFIX);
            ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
            LottieColorUtils$$ExternalSyntheticLambda0 lottieColorUtils$$ExternalSyntheticLambda0 = new LottieColorUtils$$ExternalSyntheticLambda0(1);
            lottieColorUtils$$ExternalSyntheticLambda0.f$0 = color;
            VarHandle.storeStoreFence();
            lottieAnimationView.addValueCallback(keyPath, (KeyPath) colorFilter, (SimpleLottieValueCallback) lottieColorUtils$$ExternalSyntheticLambda0);
        }
    }

    public static void applyMaterialColor(Context context, LottieAnimationView lottieAnimationView) {
        for (String str : MATERIAL_COLOR_MAP.keySet()) {
            int color = context.getColor(((Integer) MATERIAL_COLOR_MAP.get(str)).intValue());
            KeyPath keyPath = new KeyPath(TableChange.IS_INITIAL_PREFIX, str, TableChange.IS_INITIAL_PREFIX);
            ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
            LottieColorUtils$$ExternalSyntheticLambda0 lottieColorUtils$$ExternalSyntheticLambda0 = new LottieColorUtils$$ExternalSyntheticLambda0(0);
            lottieColorUtils$$ExternalSyntheticLambda0.f$0 = color;
            VarHandle.storeStoreFence();
            lottieAnimationView.addValueCallback(keyPath, (KeyPath) colorFilter, (SimpleLottieValueCallback) lottieColorUtils$$ExternalSyntheticLambda0);
        }
    }
}
