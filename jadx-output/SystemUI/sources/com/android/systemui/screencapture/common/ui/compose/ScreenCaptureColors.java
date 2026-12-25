package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureColors {
    public static final ScreenCaptureColors INSTANCE = new ScreenCaptureColors();

    public final long getScrimColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(255954232, i, -1, "com.android.systemui.screencapture.common.ui.compose.ScreenCaptureColors.<get-scrimColor> (ScreenCaptureColors.kt:27)");
        }
        long jM1189getSurface0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1189getSurface0d7_KjU();
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jM1189getSurface0d7_KjU), Color.m3001getGreenimpl(jM1189getSurface0d7_KjU), Color.m2999getBlueimpl(jM1189getSurface0d7_KjU), 0.54f, Color.m3000getColorSpaceimpl(jM1189getSurface0d7_KjU));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColor;
    }
}
