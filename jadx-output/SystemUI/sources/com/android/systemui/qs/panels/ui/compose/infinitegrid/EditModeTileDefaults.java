package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeTileDefaults {
    public static final EditModeTileDefaults INSTANCE = new EditModeTileDefaults();
    public static final float CurrentTilesGridPadding = Dp.m4514constructorimpl(10.0f);
    public static final float AvailableTilesGridMinHeight = Dp.m4514constructorimpl(200.0f);
    public static final float GridBackgroundCornerRadius = Dp.m4514constructorimpl(28.0f);
    private static final SpringSpec TilePlacementSpec = AnimationSpecKt.spring(0.75f, 400.0f, IntOffset.m4547boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)));

    public final TileColors editTileColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(967424235, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTileDefaults.editTileColors (EditTile.kt:1415)");
        }
        long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
        long jM5007getSurfaceEffect20d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5007getSurfaceEffect20d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TileColors tileColors = new TileColors(jM5006getSurfaceEffect10d7_KjU, jM5007getSurfaceEffect20d7_KjU, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }

    /* renamed from: getAvailableTilesGridMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m6453getAvailableTilesGridMinHeightD9Ej5fM() {
        return AvailableTilesGridMinHeight;
    }

    /* renamed from: getCurrentTilesGridPadding-D9Ej5fM, reason: not valid java name */
    public final float m6454getCurrentTilesGridPaddingD9Ej5fM() {
        return CurrentTilesGridPadding;
    }

    /* renamed from: getGridBackgroundCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m6455getGridBackgroundCornerRadiusD9Ej5fM() {
        return GridBackgroundCornerRadius;
    }

    public final SpringSpec getTilePlacementSpec() {
        return TilePlacementSpec;
    }
}
