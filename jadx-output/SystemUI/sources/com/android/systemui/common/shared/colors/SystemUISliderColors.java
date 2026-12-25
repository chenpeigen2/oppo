package com.android.systemui.common.shared.colors;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemUISliderColors {
    public static final SystemUISliderColors INSTANCE = new SystemUISliderColors();

    public final SliderColors getDefaults(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1489758221, i, -1, "com.android.systemui.common.shared.colors.SystemUISliderColors.<get-Defaults> (SystemUISliderColors.kt:28)");
        }
        SliderColors sliderColorsColors = SliderDefaults.INSTANCE.colors(composer, 6);
        long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        SliderColors sliderColorsM1598copyK518z4 = sliderColorsColors.m1598copyK518z4(sliderColorsColors.thumbColor, sliderColorsColors.activeTrackColor, materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU(), jM5006getSurfaceEffect10d7_KjU, (627 & 16) != 0 ? sliderColorsColors.inactiveTickColor : materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), sliderColorsColors.disabledThumbColor, sliderColorsColors.disabledActiveTrackColor, (627 & 128) != 0 ? sliderColorsColors.disabledActiveTickColor : 0L, (627 & 256) != 0 ? sliderColorsColors.disabledInactiveTrackColor : 0L, sliderColorsColors.disabledInactiveTickColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sliderColorsM1598copyK518z4;
    }
}
