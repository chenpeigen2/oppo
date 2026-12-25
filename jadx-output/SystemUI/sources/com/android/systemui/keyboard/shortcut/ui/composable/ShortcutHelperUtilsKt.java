package com.android.systemui.keyboard.shortcut.ui.composable;

import android.content.res.Configuration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.oplus.zoom.common.ZoomParameterHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutHelperUtilsKt {
    public static final float getWidth(Composer composer, int i) {
        float fM5917getDefaultWidthD9Ej5fM;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1768541496, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.getWidth (ShortcutHelperUtils.kt:38)");
        }
        if (hasCompactWindowSize(composer, 0)) {
            composer.startReplaceGroup(-255814204);
            composer.endReplaceGroup();
            fM5917getDefaultWidthD9Ej5fM = ShortcutHelperBottomSheet.INSTANCE.m5917getDefaultWidthD9Ej5fM();
        } else {
            composer.startReplaceGroup(-255740765);
            float fM5918getLargeScreenWidthLandscapeD9Ej5fM = ((Configuration) composer.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).orientation == 2 ? ShortcutHelperBottomSheet.INSTANCE.m5918getLargeScreenWidthLandscapeD9Ej5fM() : ShortcutHelperBottomSheet.INSTANCE.m5919getLargeScreenWidthPortraitD9Ej5fM();
            composer.endReplaceGroup();
            fM5917getDefaultWidthD9Ej5fM = fM5918getLargeScreenWidthLandscapeD9Ej5fM;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fM5917getDefaultWidthD9Ej5fM;
    }

    public static final boolean hasCompactWindowSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(392261908, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.hasCompactWindowSize (ShortcutHelperUtils.kt:32)");
        }
        boolean z = !((WindowSizeClass) composer.consume(WindowSizeClassKt.getLocalWindowSizeClass())).isAtLeastBreakpoint(600, ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return z;
    }

    public static final boolean hasExpandedWindowHeight(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-593465752, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.hasExpandedWindowHeight (ShortcutHelperUtils.kt:51)");
        }
        boolean zIsHeightAtLeastBreakpoint = ((WindowSizeClass) composer.consume(WindowSizeClassKt.getLocalWindowSizeClass())).isHeightAtLeastBreakpoint(900);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zIsHeightAtLeastBreakpoint;
    }
}
