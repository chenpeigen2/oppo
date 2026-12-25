package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelRadioButtonBarDefaults {
    public static final VolumePanelRadioButtonBarDefaults INSTANCE = new VolumePanelRadioButtonBarDefaults();
    public static final float DefaultIndicatorBackgroundPadding = Dp.m4514constructorimpl(8.0f);
    public static final float DefaultSpacing = Dp.m4514constructorimpl(24.0f);
    public static final float DefaultLabelIndicatorBackgroundSpacing = Dp.m4514constructorimpl(12.0f);
    public static final float DefaultIndicatorCornerRadius = Dp.m4514constructorimpl(20.0f);
    public static final float DefaultIndicatorBackgroundCornerRadius = Dp.m4514constructorimpl(28.0f);

    /* renamed from: defaultColors-5tl4gsc, reason: not valid java name */
    public final VolumePanelRadioButtonBarColors m6941defaultColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM1199getTertiary0d7_KjU = (i2 & 1) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1199getTertiary0d7_KjU() : j;
        long jM1189getSurface0d7_KjU = (i2 & 2) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1189getSurface0d7_KjU() : j2;
        long jM1173getOnSurfaceVariant0d7_KjU = (i2 & 4) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU() : j3;
        long jM1174getOnTertiary0d7_KjU = (i2 & 8) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1174getOnTertiary0d7_KjU() : j4;
        long jM1173getOnSurfaceVariant0d7_KjU2 = (i2 & 16) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU() : j5;
        long jM1172getOnSurface0d7_KjU = (i2 & 32) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(738317083, i, -1, "com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarDefaults.defaultColors (VolumePanelRadioButtons.kt:313)");
        }
        VolumePanelRadioButtonBarColors volumePanelRadioButtonBarColors = new VolumePanelRadioButtonBarColors(jM1199getTertiary0d7_KjU, jM1189getSurface0d7_KjU, jM1173getOnSurfaceVariant0d7_KjU, jM1174getOnTertiary0d7_KjU, jM1173getOnSurfaceVariant0d7_KjU2, jM1172getOnSurface0d7_KjU);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return volumePanelRadioButtonBarColors;
    }

    /* renamed from: getDefaultIndicatorBackgroundCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m6942getDefaultIndicatorBackgroundCornerRadiusD9Ej5fM() {
        return DefaultIndicatorBackgroundCornerRadius;
    }

    /* renamed from: getDefaultIndicatorBackgroundPadding-D9Ej5fM, reason: not valid java name */
    public final float m6943getDefaultIndicatorBackgroundPaddingD9Ej5fM() {
        return DefaultIndicatorBackgroundPadding;
    }

    /* renamed from: getDefaultIndicatorCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m6944getDefaultIndicatorCornerRadiusD9Ej5fM() {
        return DefaultIndicatorCornerRadius;
    }

    /* renamed from: getDefaultLabelIndicatorBackgroundSpacing-D9Ej5fM, reason: not valid java name */
    public final float m6945getDefaultLabelIndicatorBackgroundSpacingD9Ej5fM() {
        return DefaultLabelIndicatorBackgroundSpacing;
    }

    /* renamed from: getDefaultSpacing-D9Ej5fM, reason: not valid java name */
    public final float m6946getDefaultSpacingD9Ej5fM() {
        return DefaultSpacing;
    }
}
