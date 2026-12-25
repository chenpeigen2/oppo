package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommonTileDefaults {
    public static final CommonTileDefaults INSTANCE = new CommonTileDefaults();
    public static final float SideIconWidth = Dp.m4514constructorimpl(32.0f);
    public static final float SideIconHeight = Dp.m4514constructorimpl(20.0f);
    public static final float ChevronSize = Dp.m4514constructorimpl(14.0f);
    public static final float TileEndPadding = Dp.m4514constructorimpl(12.0f);
    public static final float TileArrangementPadding = Dp.m4514constructorimpl(6.0f);
    public static final float TileLabelBlurWidth = Dp.m4514constructorimpl(32.0f);

    public final float getActiveIconCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1639918017, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-ActiveIconCornerRadius> (CommonTile.kt:415)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_active_icon_corner_radius, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getActiveTileCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(927629207, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-ActiveTileCornerRadius> (CommonTile.kt:420)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_active_tile_corner_radius, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    /* renamed from: getChevronSize-D9Ej5fM, reason: not valid java name */
    public final float m6442getChevronSizeD9Ej5fM() {
        return ChevronSize;
    }

    public final float getDualTargetEndPadding(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(194073223, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-DualTargetEndPadding> (CommonTile.kt:425)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_dual_target_end_padding, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getInactiveIconCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1140722743, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-InactiveIconCornerRadius> (CommonTile.kt:430)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_inactive_icon_corner_radius, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getInactiveTileCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1409383603, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-InactiveTileCornerRadius> (CommonTile.kt:435)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_inactive_tile_corner_radius, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getLargeTileIconSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-543381037, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-LargeTileIconSize> (CommonTile.kt:454)");
        }
        composer.startReplaceGroup(-132586430);
        int i2 = i & 14;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(517081875, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-largeIconSize> (CommonTile.kt:505)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_large_tile_icon_size, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    /* renamed from: getSideIconHeight-D9Ej5fM, reason: not valid java name */
    public final float m6443getSideIconHeightD9Ej5fM() {
        return SideIconHeight;
    }

    /* renamed from: getSideIconWidth-D9Ej5fM, reason: not valid java name */
    public final float m6444getSideIconWidthD9Ej5fM() {
        return SideIconWidth;
    }

    public final float getSmallTileIconSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(472666963, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-SmallTileIconSize> (CommonTile.kt:465)");
        }
        composer.startReplaceGroup(-1976120638);
        int i2 = i & 14;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(665631379, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-smallIconSize> (CommonTile.kt:510)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_icon_size, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getStartPadding(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1240433519, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-StartPadding> (CommonTile.kt:474)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_start_padding, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    /* renamed from: getTileArrangementPadding-D9Ej5fM, reason: not valid java name */
    public final float m6445getTileArrangementPaddingD9Ej5fM() {
        return TileArrangementPadding;
    }

    public final float getTileDetailsEntryTightCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1583374931, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-TileDetailsEntryTightCornerRadius> (CommonTile.kt:447)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.focus_ring_tight_corner_radius, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getTileDetailsEntryWideCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2061536669, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-TileDetailsEntryWideCornerRadius> (CommonTile.kt:441)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.focus_ring_wide_corner_radius, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    /* renamed from: getTileEndPadding-D9Ej5fM, reason: not valid java name */
    public final float m6446getTileEndPaddingD9Ej5fM() {
        return TileEndPadding;
    }

    public final float getTileHeight(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(354374819, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-TileHeight> (CommonTile.kt:479)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_tile_height, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    /* renamed from: getTileLabelBlurWidth-D9Ej5fM, reason: not valid java name */
    public final float m6447getTileLabelBlurWidthD9Ej5fM() {
        return TileLabelBlurWidth;
    }

    public final float getToggleTargetSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2101919935, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.<get-ToggleTargetSize> (CommonTile.kt:484)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_toggle_target_size, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final String longPressLabelMoreDetails(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1757116665, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.longPressLabelMoreDetails (CommonTile.kt:500)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.accessibility_long_click_tile_details, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }

    public final String longPressLabelSettings(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(540152877, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults.longPressLabelSettings (CommonTile.kt:496)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.accessibility_long_click_tile, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }
}
