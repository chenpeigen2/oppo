package com.oplus.materialsdk.uxcolor.m3color.m3.utils;

import android.app.UiModeManager;
import android.content.Context;
import android.util.Size;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.materialsdk.uxcolor.m3color.DynamicColorsOptions;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.DislikeAnalyzer;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.DynamicScheme;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Hct;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.MathUtils;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeContent;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeExpressive;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeFidelity;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeFruitSalad;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeMonochrome;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeNeutral;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeRainbow;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeTonalSpot;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.SchemeVibrant;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.TemperatureCache;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.TonalPalette;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;
import java.util.ArrayList;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class M3ColorUtil {
    public static final M3ColorUtil INSTANCE = new M3ColorUtil();

    public static final Size calculateOptimalSize(int i, int i2) {
        int i3 = i * i2;
        double dSqrt = i3 > 12544 ? Math.sqrt(12544.0d / i3) : 1.0d;
        int i4 = (int) (i * dSqrt);
        int i5 = (int) (i2 * dSqrt);
        if (i4 == 0) {
            i4 = 1;
        }
        if (i5 == 0) {
            i5 = 1;
        }
        return new Size(i4, i5);
    }

    public static final DynamicScheme getDynamicSchemeStyle(MaterialStyle materialStyle, boolean z, Context context, DynamicColorsOptions dynamicColorsOptions) {
        switch (materialStyle.ordinal()) {
            case 0:
                Integer contentBasedSeedColor = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct = contentBasedSeedColor != null ? new Hct(contentBasedSeedColor.intValue()) : null;
                double systemContrast = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma = TonalPalette.fromHueAndChroma(hct.getHue(), hct.getChroma());
                TonalPalette tonalPaletteFromHueAndChroma2 = TonalPalette.fromHueAndChroma(hct.getHue(), Math.max(hct.getChroma() - 32.0d, hct.getChroma() * 0.5d));
                Hct hctFixIfDisliked = DislikeAnalyzer.fixIfDisliked((Hct) ((ArrayList) new TemperatureCache(hct).getAnalogousColors(3, 6)).get(2));
                TonalPalette tonalPalette = new TonalPalette(hctFixIfDisliked.getHue(), hctFixIfDisliked.getChroma(), hctFixIfDisliked);
                TonalPalette tonalPaletteFromHueAndChroma3 = TonalPalette.fromHueAndChroma(hct.getHue(), hct.getChroma() / 8.0d);
                TonalPalette.fromHueAndChroma(hct.getHue(), (hct.getChroma() / 8.0d) + 4.0d);
                return new SchemeContent(hct, Variant.CONTENT, z, systemContrast, tonalPaletteFromHueAndChroma, tonalPaletteFromHueAndChroma2, tonalPalette, tonalPaletteFromHueAndChroma3);
            case 1:
                Integer contentBasedSeedColor2 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct2 = contentBasedSeedColor2 != null ? new Hct(contentBasedSeedColor2.intValue()) : null;
                double systemContrast2 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma4 = TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct2.getHue() + 240.0d), 40.0d);
                double[] dArr = SchemeExpressive.SECONDARY_ROTATIONS;
                double[] dArr2 = SchemeExpressive.HUES;
                TonalPalette tonalPaletteFromHueAndChroma5 = TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct2, dArr2, dArr), 24.0d);
                TonalPalette tonalPaletteFromHueAndChroma6 = TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct2, dArr2, SchemeExpressive.TERTIARY_ROTATIONS), 32.0d);
                TonalPalette tonalPaletteFromHueAndChroma7 = TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct2.getHue() + 15.0d), 8.0d);
                TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct2.getHue() + 15.0d), 12.0d);
                return new SchemeExpressive(hct2, Variant.EXPRESSIVE, z, systemContrast2, tonalPaletteFromHueAndChroma4, tonalPaletteFromHueAndChroma5, tonalPaletteFromHueAndChroma6, tonalPaletteFromHueAndChroma7);
            case 2:
                Integer contentBasedSeedColor3 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct3 = contentBasedSeedColor3 != null ? new Hct(contentBasedSeedColor3.intValue()) : null;
                double systemContrast3 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma8 = TonalPalette.fromHueAndChroma(hct3.getHue(), hct3.getChroma());
                TonalPalette tonalPaletteFromHueAndChroma9 = TonalPalette.fromHueAndChroma(hct3.getHue(), Math.max(hct3.getChroma() - 32.0d, hct3.getChroma() * 0.5d));
                Hct hctFixIfDisliked2 = DislikeAnalyzer.fixIfDisliked(new TemperatureCache(hct3).getComplement());
                TonalPalette tonalPalette2 = new TonalPalette(hctFixIfDisliked2.getHue(), hctFixIfDisliked2.getChroma(), hctFixIfDisliked2);
                TonalPalette tonalPaletteFromHueAndChroma10 = TonalPalette.fromHueAndChroma(hct3.getHue(), hct3.getChroma() / 8.0d);
                TonalPalette.fromHueAndChroma(hct3.getHue(), (hct3.getChroma() / 8.0d) + 4.0d);
                return new SchemeFidelity(hct3, Variant.FIDELITY, z, systemContrast3, tonalPaletteFromHueAndChroma8, tonalPaletteFromHueAndChroma9, tonalPalette2, tonalPaletteFromHueAndChroma10);
            case 3:
                Integer contentBasedSeedColor4 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct4 = contentBasedSeedColor4 != null ? new Hct(contentBasedSeedColor4.intValue()) : null;
                double systemContrast4 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma11 = TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct4.getHue() - 50.0d), 48.0d);
                TonalPalette tonalPaletteFromHueAndChroma12 = TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct4.getHue() - 50.0d), 36.0d);
                TonalPalette tonalPaletteFromHueAndChroma13 = TonalPalette.fromHueAndChroma(hct4.getHue(), 36.0d);
                TonalPalette tonalPaletteFromHueAndChroma14 = TonalPalette.fromHueAndChroma(hct4.getHue(), 10.0d);
                TonalPalette.fromHueAndChroma(hct4.getHue(), 16.0d);
                return new SchemeFruitSalad(hct4, Variant.FRUIT_SALAD, z, systemContrast4, tonalPaletteFromHueAndChroma11, tonalPaletteFromHueAndChroma12, tonalPaletteFromHueAndChroma13, tonalPaletteFromHueAndChroma14);
            case 4:
                Integer contentBasedSeedColor5 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct5 = contentBasedSeedColor5 != null ? new Hct(contentBasedSeedColor5.intValue()) : null;
                double systemContrast5 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma15 = TonalPalette.fromHueAndChroma(hct5.getHue(), 0.0d);
                TonalPalette tonalPaletteFromHueAndChroma16 = TonalPalette.fromHueAndChroma(hct5.getHue(), 0.0d);
                TonalPalette tonalPaletteFromHueAndChroma17 = TonalPalette.fromHueAndChroma(hct5.getHue(), 0.0d);
                TonalPalette tonalPaletteFromHueAndChroma18 = TonalPalette.fromHueAndChroma(hct5.getHue(), 0.0d);
                TonalPalette.fromHueAndChroma(hct5.getHue(), 0.0d);
                return new SchemeMonochrome(hct5, Variant.MONOCHROME, z, systemContrast5, tonalPaletteFromHueAndChroma15, tonalPaletteFromHueAndChroma16, tonalPaletteFromHueAndChroma17, tonalPaletteFromHueAndChroma18);
            case 5:
                Integer contentBasedSeedColor6 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct6 = contentBasedSeedColor6 != null ? new Hct(contentBasedSeedColor6.intValue()) : null;
                double systemContrast6 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma19 = TonalPalette.fromHueAndChroma(hct6.getHue(), 12.0d);
                TonalPalette tonalPaletteFromHueAndChroma20 = TonalPalette.fromHueAndChroma(hct6.getHue(), 8.0d);
                TonalPalette tonalPaletteFromHueAndChroma21 = TonalPalette.fromHueAndChroma(hct6.getHue(), 16.0d);
                TonalPalette tonalPaletteFromHueAndChroma22 = TonalPalette.fromHueAndChroma(hct6.getHue(), 2.0d);
                TonalPalette.fromHueAndChroma(hct6.getHue(), 2.0d);
                return new SchemeNeutral(hct6, Variant.NEUTRAL, z, systemContrast6, tonalPaletteFromHueAndChroma19, tonalPaletteFromHueAndChroma20, tonalPaletteFromHueAndChroma21, tonalPaletteFromHueAndChroma22);
            case 6:
                Integer contentBasedSeedColor7 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct7 = contentBasedSeedColor7 != null ? new Hct(contentBasedSeedColor7.intValue()) : null;
                double systemContrast7 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma23 = TonalPalette.fromHueAndChroma(hct7.getHue(), 48.0d);
                TonalPalette tonalPaletteFromHueAndChroma24 = TonalPalette.fromHueAndChroma(hct7.getHue(), 16.0d);
                TonalPalette tonalPaletteFromHueAndChroma25 = TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct7.getHue() + 60.0d), 24.0d);
                TonalPalette tonalPaletteFromHueAndChroma26 = TonalPalette.fromHueAndChroma(hct7.getHue(), 0.0d);
                TonalPalette.fromHueAndChroma(hct7.getHue(), 0.0d);
                return new SchemeRainbow(hct7, Variant.RAINBOW, z, systemContrast7, tonalPaletteFromHueAndChroma23, tonalPaletteFromHueAndChroma24, tonalPaletteFromHueAndChroma25, tonalPaletteFromHueAndChroma26);
            case 7:
                Integer contentBasedSeedColor8 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct8 = contentBasedSeedColor8 != null ? new Hct(contentBasedSeedColor8.intValue()) : null;
                double systemContrast8 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma27 = TonalPalette.fromHueAndChroma(hct8.getHue(), 36.0d);
                TonalPalette tonalPaletteFromHueAndChroma28 = TonalPalette.fromHueAndChroma(hct8.getHue(), 16.0d);
                TonalPalette tonalPaletteFromHueAndChroma29 = TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct8.getHue() + 60.0d), 24.0d);
                TonalPalette tonalPaletteFromHueAndChroma30 = TonalPalette.fromHueAndChroma(hct8.getHue(), 6.0d);
                TonalPalette.fromHueAndChroma(hct8.getHue(), 8.0d);
                return new SchemeTonalSpot(hct8, Variant.TONAL_SPOT, z, systemContrast8, tonalPaletteFromHueAndChroma27, tonalPaletteFromHueAndChroma28, tonalPaletteFromHueAndChroma29, tonalPaletteFromHueAndChroma30);
            case 8:
                Integer contentBasedSeedColor9 = dynamicColorsOptions.getContentBasedSeedColor();
                Hct hct9 = contentBasedSeedColor9 != null ? new Hct(contentBasedSeedColor9.intValue()) : null;
                double systemContrast9 = getSystemContrast(context);
                TonalPalette tonalPaletteFromHueAndChroma31 = TonalPalette.fromHueAndChroma(hct9.getHue(), 200.0d);
                double[] dArr3 = SchemeVibrant.SECONDARY_ROTATIONS;
                double[] dArr4 = SchemeVibrant.HUES;
                TonalPalette tonalPaletteFromHueAndChroma32 = TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct9, dArr4, dArr3), 24.0d);
                TonalPalette tonalPaletteFromHueAndChroma33 = TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct9, dArr4, SchemeVibrant.TERTIARY_ROTATIONS), 32.0d);
                TonalPalette tonalPaletteFromHueAndChroma34 = TonalPalette.fromHueAndChroma(hct9.getHue(), 10.0d);
                TonalPalette.fromHueAndChroma(hct9.getHue(), 12.0d);
                return new SchemeVibrant(hct9, Variant.VIBRANT, z, systemContrast9, tonalPaletteFromHueAndChroma31, tonalPaletteFromHueAndChroma32, tonalPaletteFromHueAndChroma33, tonalPaletteFromHueAndChroma34);
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public static final float getSystemContrast(Context context) {
        Object systemService = context.getSystemService("uimode");
        if (systemService != null) {
            return ((UiModeManager) systemService).getContrast();
        }
        ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.app.UiModeManager");
        return 0.0f;
    }

    public static final int setAlpha(float f, int i) {
        return ColorUtils.setAlphaComponent(i, (int) (f * 255.0f));
    }
}
