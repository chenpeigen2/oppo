package com.android.compose.windowsizeclass;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.window.core.layout.WindowSizeClass;
import androidx.window.core.layout.WindowSizeClassGridCreator;
import androidx.window.core.layout.WindowSizeClassSelectors;
import androidx.window.layout.WindowMetricsCalculator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class WindowSizeClassKt {
    private static final Set<WindowSizeClass> BREAKPOINTS = WindowSizeClassGridCreator.addHeightDpBreakpoints(WindowSizeClass.BREAKPOINTS_V2, SetsKt__SetsKt.setOf((Object[]) new Integer[]{1200, 1600}));
    private static final ProvidableCompositionLocal<WindowSizeClass> LocalWindowSizeClass = CompositionLocalKt.staticCompositionLocalOf(new WindowSizeClassKt$$ExternalSyntheticLambda0());

    public static final WindowSizeClass calculateWindowSizeClass(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-702298760, i, -1, "com.android.compose.windowsizeclass.calculateWindowSizeClass (WindowSizeClass.kt:54)");
        }
        composer.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        long jMo237toDpSizekrfVVM = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo237toDpSizekrfVVM(RectHelper_androidKt.toComposeRect(WindowMetricsCalculator.Companion.getOrCreate().computeCurrentWindowMetrics((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getBounds()).m2854getSizeNHjbRc());
        WindowSizeClass windowSizeClassComputeWindowSizeClass = WindowSizeClassSelectors.computeWindowSizeClass(BREAKPOINTS, DpSize.m4542getWidthD9Ej5fM(jMo237toDpSizekrfVVM), DpSize.m4540getHeightD9Ej5fM(jMo237toDpSizekrfVVM));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return windowSizeClassComputeWindowSizeClass;
    }

    public static final ProvidableCompositionLocal<WindowSizeClass> getLocalWindowSizeClass() {
        return LocalWindowSizeClass;
    }
}
