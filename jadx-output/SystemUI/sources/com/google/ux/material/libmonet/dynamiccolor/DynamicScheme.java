package com.google.ux.material.libmonet.dynamiccolor;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticLambda28;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DynamicScheme {
    public final double contrastLevel;
    public final TonalPalette errorPalette;
    public final boolean isDark;
    public final TonalPalette neutralPalette;
    public final TonalPalette neutralVariantPalette;

    /* renamed from: platform, reason: collision with root package name */
    public final Platform f131platform;
    public final TonalPalette primaryPalette;
    public final TonalPalette secondaryPalette;
    public final Hct sourceColorHct;
    public final List sourceColorHctList;
    public final ColorSpec.SpecVersion specVersion;
    public final TonalPalette tertiaryPalette;
    public final Variant variant;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Platform {
        public static final /* synthetic */ Platform[] $VALUES;
        public static final Platform PHONE;
        public static final Platform WATCH;

        static {
            Platform platform2 = new Platform("PHONE", 0);
            PHONE = platform2;
            Platform platform3 = new Platform("WATCH", 1);
            WATCH = platform3;
            $VALUES = new Platform[]{platform2, platform3};
        }

        public static Platform valueOf(String str) {
            return (Platform) Enum.valueOf(Platform.class, str);
        }

        public static Platform[] values() {
            return (Platform[]) $VALUES.clone();
        }
    }

    public DynamicScheme(List list, Variant variant, boolean z, double d, Platform platform2, ColorSpec.SpecVersion specVersion, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5, Optional optional) {
        if (list == null || list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("sourceColorHctList cannot be empty");
            throw null;
        }
        Hct hct = (Hct) list.get(0);
        this.sourceColorHct = hct;
        hct.getClass();
        this.variant = variant;
        this.isDark = z;
        this.contrastLevel = d;
        this.f131platform = platform2;
        if (variant != Variant.CMF) {
            if (variant != Variant.EXPRESSIVE && variant != Variant.VIBRANT && variant != Variant.TONAL_SPOT && variant != Variant.NEUTRAL) {
                specVersion = ColorSpec.SpecVersion.SPEC_2021;
            } else if (specVersion == ColorSpec.SpecVersion.SPEC_2026) {
                specVersion = ColorSpec.SpecVersion.SPEC_2025;
            }
        }
        this.specVersion = specVersion;
        this.sourceColorHctList = list;
        this.primaryPalette = tonalPalette;
        this.secondaryPalette = tonalPalette2;
        this.tertiaryPalette = tonalPalette3;
        this.neutralPalette = tonalPalette4;
        this.neutralVariantPalette = tonalPalette5;
        this.errorPalette = (TonalPalette) optional.orElse(TonalPalette.fromHueAndChroma(25.0d, 84.0d));
    }

    public static DynamicScheme from(DynamicScheme dynamicScheme) {
        return new DynamicScheme(dynamicScheme.sourceColorHctList, dynamicScheme.variant, false, 0.0d, dynamicScheme.f131platform, dynamicScheme.specVersion, dynamicScheme.primaryPalette, dynamicScheme.secondaryPalette, dynamicScheme.tertiaryPalette, dynamicScheme.neutralPalette, dynamicScheme.neutralVariantPalette, Optional.of(dynamicScheme.errorPalette));
    }

    public static double getPiecewiseValue(Hct hct, double[] dArr, double[] dArr2) {
        int iMin = Math.min(dArr.length - 1, dArr2.length);
        double hue = hct.getHue();
        for (int i = 0; i < iMin; i++) {
            if (hue >= dArr[i] && hue < dArr[i + 1]) {
                return MathUtils.sanitizeDegreesDouble(dArr2[i]);
            }
        }
        return hue;
    }

    public static double getRotatedHue(Hct hct, double[] dArr, double[] dArr2) {
        double piecewiseValue = getPiecewiseValue(hct, dArr, dArr2);
        if (Math.min(dArr.length - 1, dArr2.length) <= 0) {
            piecewiseValue = 0.0d;
        }
        return MathUtils.sanitizeDegreesDouble(hct.getHue() + piecewiseValue);
    }

    public int getBackground() {
        return MaterialDynamicColors.colorSpec.background().getArgb(this);
    }

    public int getControlActivated() {
        return MaterialDynamicColors.colorSpec.controlActivated().getArgb(this);
    }

    public int getControlHighlight() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("control_highlight").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(26)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(27)).setOpacity(new ColorSpec2021$$ExternalSyntheticLambda1(28)).build().getArgb(this);
    }

    public int getControlNormal() {
        return MaterialDynamicColors.colorSpec.controlNormal().getArgb(this);
    }

    public int getError() {
        return MaterialDynamicColors.colorSpec.error().getArgb(this);
    }

    public int getErrorContainer() {
        return MaterialDynamicColors.colorSpec.errorContainer().getArgb(this);
    }

    public int getInverseOnSurface() {
        return MaterialDynamicColors.colorSpec.inverseOnSurface().getArgb(this);
    }

    public int getInversePrimary() {
        return MaterialDynamicColors.colorSpec.inversePrimary().getArgb(this);
    }

    public int getInverseSurface() {
        return MaterialDynamicColors.colorSpec.inverseSurface().getArgb(this);
    }

    public int getNeutralPaletteKeyColor() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("neutral_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(14)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(15)).build().getArgb(this);
    }

    public int getNeutralVariantPaletteKeyColor() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("neutral_variant_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda96(2)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(1)).build().getArgb(this);
    }

    public int getOnBackground() {
        return MaterialDynamicColors.colorSpec.onBackground().getArgb(this);
    }

    public int getOnError() {
        return MaterialDynamicColors.colorSpec.onError().getArgb(this);
    }

    public int getOnErrorContainer() {
        return MaterialDynamicColors.colorSpec.onErrorContainer().getArgb(this);
    }

    public int getOnPrimary() {
        return MaterialDynamicColors.colorSpec.onPrimary().getArgb(this);
    }

    public int getOnPrimaryContainer() {
        return MaterialDynamicColors.colorSpec.onPrimaryContainer().getArgb(this);
    }

    public int getOnPrimaryFixed() {
        return MaterialDynamicColors.colorSpec.onPrimaryFixed().getArgb(this);
    }

    public int getOnPrimaryFixedVariant() {
        return MaterialDynamicColors.colorSpec.onPrimaryFixedVariant().getArgb(this);
    }

    public int getOnSecondary() {
        return MaterialDynamicColors.colorSpec.onSecondary().getArgb(this);
    }

    public int getOnSecondaryContainer() {
        return MaterialDynamicColors.colorSpec.onSecondaryContainer().getArgb(this);
    }

    public int getOnSecondaryFixed() {
        return MaterialDynamicColors.colorSpec.onSecondaryFixed().getArgb(this);
    }

    public int getOnSecondaryFixedVariant() {
        return MaterialDynamicColors.colorSpec.onSecondaryFixedVariant().getArgb(this);
    }

    public int getOnSurface() {
        return MaterialDynamicColors.colorSpec.onSurface().getArgb(this);
    }

    public int getOnSurfaceVariant() {
        return MaterialDynamicColors.colorSpec.onSurfaceVariant().getArgb(this);
    }

    public int getOnTertiary() {
        return MaterialDynamicColors.colorSpec.onTertiary().getArgb(this);
    }

    public int getOnTertiaryContainer() {
        return MaterialDynamicColors.colorSpec.onTertiaryContainer().getArgb(this);
    }

    public int getOnTertiaryFixed() {
        return MaterialDynamicColors.colorSpec.onTertiaryFixed().getArgb(this);
    }

    public int getOnTertiaryFixedVariant() {
        return MaterialDynamicColors.colorSpec.onTertiaryFixedVariant().getArgb(this);
    }

    public int getOutline() {
        return MaterialDynamicColors.colorSpec.outline().getArgb(this);
    }

    public int getOutlineVariant() {
        return MaterialDynamicColors.colorSpec.outlineVariant().getArgb(this);
    }

    public int getPrimary() {
        return MaterialDynamicColors.colorSpec.primary().getArgb(this);
    }

    public int getPrimaryContainer() {
        return MaterialDynamicColors.colorSpec.primaryContainer().getArgb(this);
    }

    public int getPrimaryFixed() {
        return MaterialDynamicColors.colorSpec.primaryFixed().getArgb(this);
    }

    public int getPrimaryFixedDim() {
        return MaterialDynamicColors.colorSpec.primaryFixedDim().getArgb(this);
    }

    public int getPrimaryPaletteKeyColor() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(12)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(13)).build().getArgb(this);
    }

    public int getScrim() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("scrim").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(25)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(11)).build().getArgb(this);
    }

    public int getSecondary() {
        return MaterialDynamicColors.colorSpec.secondary().getArgb(this);
    }

    public int getSecondaryContainer() {
        return MaterialDynamicColors.colorSpec.secondaryContainer().getArgb(this);
    }

    public int getSecondaryFixed() {
        return MaterialDynamicColors.colorSpec.secondaryFixed().getArgb(this);
    }

    public int getSecondaryFixedDim() {
        return MaterialDynamicColors.colorSpec.secondaryFixedDim().getArgb(this);
    }

    public int getSecondaryPaletteKeyColor() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(14)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(16)).build().getArgb(this);
    }

    public int getShadow() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("shadow").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(0)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(11)).build().getArgb(this);
    }

    public int getSurface() {
        return MaterialDynamicColors.colorSpec.surface().getArgb(this);
    }

    public int getSurfaceBright() {
        return MaterialDynamicColors.colorSpec.surfaceBright().getArgb(this);
    }

    public int getSurfaceContainer() {
        return MaterialDynamicColors.colorSpec.surfaceContainer().getArgb(this);
    }

    public int getSurfaceContainerHigh() {
        return MaterialDynamicColors.colorSpec.surfaceContainerHigh().getArgb(this);
    }

    public int getSurfaceContainerHighest() {
        return MaterialDynamicColors.colorSpec.surfaceContainerHighest().getArgb(this);
    }

    public int getSurfaceContainerLow() {
        return MaterialDynamicColors.colorSpec.surfaceContainerLow().getArgb(this);
    }

    public int getSurfaceContainerLowest() {
        return MaterialDynamicColors.colorSpec.surfaceContainerLowest().getArgb(this);
    }

    public int getSurfaceDim() {
        return MaterialDynamicColors.colorSpec.surfaceDim().getArgb(this);
    }

    public int getSurfaceTint() {
        return MaterialDynamicColors.colorSpec.surfaceTint().getArgb(this);
    }

    public int getSurfaceVariant() {
        return MaterialDynamicColors.colorSpec.surfaceVariant().getArgb(this);
    }

    public int getTertiary() {
        return MaterialDynamicColors.colorSpec.tertiary().getArgb(this);
    }

    public int getTertiaryContainer() {
        return MaterialDynamicColors.colorSpec.tertiaryContainer().getArgb(this);
    }

    public int getTertiaryFixed() {
        return MaterialDynamicColors.colorSpec.tertiaryFixed().getArgb(this);
    }

    public int getTertiaryFixedDim() {
        return MaterialDynamicColors.colorSpec.tertiaryFixedDim().getArgb(this);
    }

    public int getTertiaryPaletteKeyColor() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(29)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(0)).build().getArgb(this);
    }

    public int getTextHintInverse() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_hint_inverse").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(7)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(8)).build().getArgb(this);
    }

    public int getTextPrimaryInverse() {
        return MaterialDynamicColors.colorSpec.textPrimaryInverse().getArgb(this);
    }

    public int getTextPrimaryInverseDisableOnly() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_primary_inverse_disable_only").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(7)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(8)).build().getArgb(this);
    }

    public int getTextSecondaryAndTertiaryInverse() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_secondary_and_tertiary_inverse").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(5)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(6)).build().getArgb(this);
    }

    public int getTextSecondaryAndTertiaryInverseDisabled() {
        return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_secondary_and_tertiary_inverse_disabled").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(17)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(18)).build().getArgb(this);
    }

    public final String toString() {
        String strName = this.variant.name();
        String str = this.isDark ? "dark" : "light";
        String lowerCase = this.f131platform.name().toLowerCase(Locale.ENGLISH);
        String str2 = new DecimalFormat("0.0").format(this.contrastLevel);
        String strM = this.sourceColorHctList.size() <= 1 ? "" : DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("sourceColorHctList=["), (String) this.sourceColorHctList.stream().map(new DynamicScheme$$ExternalSyntheticLambda0()).collect(Collectors.joining(", ")), "], ");
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Scheme: variant=", strName, ", mode=", str, ", platform=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, lowerCase, ", contrastLevel=", str2, ", seed=");
        sbM.append(this.sourceColorHct);
        sbM.append(", ");
        sbM.append(strM);
        sbM.append("specVersion=");
        sbM.append(this.specVersion);
        return sbM.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicScheme(Hct hct, boolean z, double d, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5) {
        Optional optionalEmpty = Optional.empty();
        this(Collections.singletonList(hct), Variant.MONOCHROME, z, d, Platform.PHONE, ColorSpec.SpecVersion.SPEC_2021, tonalPalette, tonalPalette2, tonalPalette3, tonalPalette4, tonalPalette5, optionalEmpty);
    }
}
