package com.android.compose;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PlatformSliderDefaults {
    public static final PlatformSliderDefaults INSTANCE = new PlatformSliderDefaults();
    public static final float DefaultPlatformSliderDraggingCornerRadius = Dp.m4514constructorimpl(8.0f);

    public final PlatformSliderColors defaultPlatformSliderColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(481782045, i, -1, "com.android.compose.PlatformSliderDefaults.defaultPlatformSliderColors (PlatformSlider.kt:458)");
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        PlatformSliderColors platformSliderColors = new PlatformSliderColors(materialTheme.getColorScheme(composer, 0).m1186getSecondaryContainer0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1180getPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1169getOnSecondaryContainer0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1193getSurfaceContainerHighest0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1193getSurfaceContainerHighest0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1178getOutline0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return platformSliderColors;
    }

    /* renamed from: getDefaultPlatformSliderDraggingCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m4844getDefaultPlatformSliderDraggingCornerRadiusD9Ej5fM() {
        return DefaultPlatformSliderDraggingCornerRadius;
    }
}
