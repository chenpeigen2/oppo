package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.layout.ContainerLayout;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.oplus.zoom.common.ZoomParameterHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BouncerOverlayLayoutKt {
    public static final ContainerLayout calculateContainerLayout(Composer composer, int i) {
        composer.startReplaceGroup(-560227992);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-560227992, i, -1, "com.android.systemui.bouncer.ui.composable.calculateContainerLayout (BouncerOverlayLayout.kt:41)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return null;
    }

    public static final ContainerLayout calculateContainerLayoutInternal(WindowSizeClass windowSizeClass) {
        if (windowSizeClass.isAtLeastBreakpoint(1600, 900)) {
            return ContainerLayout.HORIZONTAL;
        }
        if (windowSizeClass.isAtLeastBreakpoint(ZoomParameterHelper.MIDDLE_SCREEN_WIDTH_THRESHOLD_DP, 1600)) {
            return ContainerLayout.VERTICAL;
        }
        return null;
    }

    public static final BouncerOverlayLayout calculateLayout(boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1507521960, i, -1, "com.android.systemui.bouncer.ui.composable.calculateLayout (BouncerOverlayLayout.kt:32)");
        }
        BouncerOverlayLayout bouncerOverlayLayoutCalculateLayoutInternal = calculateLayoutInternal((WindowSizeClass) composer.consume(WindowSizeClassKt.getLocalWindowSizeClass()), z);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return bouncerOverlayLayoutCalculateLayoutInternal;
    }

    public static final BouncerOverlayLayout calculateLayoutInternal(WindowSizeClass windowSizeClass, boolean z) {
        BouncerOverlayLayout bouncerOverlayLayout = windowSizeClass.isAtLeastBreakpoint(1600, 1600) ? BouncerOverlayLayout.BESIDE_USER_SWITCHER : windowSizeClass.isAtLeastBreakpoint(ZoomParameterHelper.MIDDLE_SCREEN_WIDTH_THRESHOLD_DP, 1600) ? BouncerOverlayLayout.BELOW_USER_SWITCHER : windowSizeClass.isAtLeastBreakpoint(ZoomParameterHelper.MIDDLE_SCREEN_WIDTH_THRESHOLD_DP, ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP) ? BouncerOverlayLayout.BESIDE_USER_SWITCHER : windowSizeClass.isAtLeastBreakpoint(600, 900) ? BouncerOverlayLayout.BELOW_USER_SWITCHER : windowSizeClass.isHeightAtLeastBreakpoint(ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP) ? BouncerOverlayLayout.STANDARD_BOUNCER : BouncerOverlayLayout.SPLIT_BOUNCER;
        if (bouncerOverlayLayout == BouncerOverlayLayout.BESIDE_USER_SWITCHER && !z) {
            bouncerOverlayLayout = null;
        }
        return bouncerOverlayLayout == null ? BouncerOverlayLayout.STANDARD_BOUNCER : bouncerOverlayLayout;
    }
}
