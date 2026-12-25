package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeader$Colors {
    public static final ShadeHeader$Colors INSTANCE = new ShadeHeader$Colors();

    public final long getInverseTextColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2124971285, i, -1, "com.android.systemui.shade.ui.composable.ShadeHeader.Colors.<get-inverseTextColor> (ShadeHeader.kt:171)");
        }
        long jM3018getBlack0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? Color.Companion.m3018getBlack0d7_KjU() : Color.Companion.m3029getWhite0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM3018getBlack0d7_KjU;
    }

    public final long getTextColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-382197419, i, -1, "com.android.systemui.shade.ui.composable.ShadeHeader.Colors.<get-textColor> (ShadeHeader.kt:166)");
        }
        long jM3029getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? Color.Companion.m3029getWhite0d7_KjU() : Color.Companion.m3018getBlack0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM3029getWhite0d7_KjU;
    }
}
