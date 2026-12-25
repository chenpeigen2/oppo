package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeSliderColors {
    public static final VolumeSliderColors INSTANCE = new VolumeSliderColors();

    public final SliderColors getDefaults(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1050875527, i, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSliderColors.<get-Defaults> (VolumeSlider.kt:255)");
        }
        SliderColors sliderColorsColors = SliderDefaults.INSTANCE.colors(composer, 6);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        SliderColors sliderColorsM1598copyK518z4 = sliderColorsColors.m1598copyK518z4(sliderColorsColors.thumbColor, sliderColorsColors.activeTrackColor, materialTheme.getColorScheme(composer, 0).m1192getSurfaceContainerHigh0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1192getSurfaceContainerHigh0d7_KjU(), (627 & 16) != 0 ? sliderColorsColors.inactiveTickColor : 0L, sliderColorsColors.disabledThumbColor, sliderColorsColors.disabledActiveTrackColor, (627 & 128) != 0 ? sliderColorsColors.disabledActiveTickColor : materialTheme.getColorScheme(composer, 0).m1192getSurfaceContainerHigh0d7_KjU(), (627 & 256) != 0 ? sliderColorsColors.disabledInactiveTrackColor : materialTheme.getColorScheme(composer, 0).m1192getSurfaceContainerHigh0d7_KjU(), sliderColorsColors.disabledInactiveTickColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sliderColorsM1598copyK518z4;
    }
}
