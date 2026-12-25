package com.android.systemui.qs.ui.composable;

import androidx.compose.foundation.SystemGestureExclusionKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.R;
import com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions;
import com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSliderDimensions;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsShade {
    public static final QuickSettingsShade INSTANCE = new QuickSettingsShade();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dimensions {
        public static final Dimensions INSTANCE = new Dimensions();
        public static final float ShortPadding = Dp.m4514constructorimpl(8.0f);

        public static float getSliderIconSize(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(233348678, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-sliderIconSize> (QuickSettingsShadeOverlay.kt:613)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_icon_size, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        public final BrightnessSliderDimensions getBrightnessSliderDimensions(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1121135867, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessSliderDimensions> (QuickSettingsShadeOverlay.kt:524)");
            }
            int i2 = i & 14;
            long jM4523DpSizeYgX7TsA = DpKt.m4523DpSizeYgX7TsA(getSliderIconSize(composer, i2), getSliderIconSize(composer, i2));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1342444138, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessThumbHeight> (QuickSettingsShadeOverlay.kt:578)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_thumb_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-193582318, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessThumbWidth> (QuickSettingsShadeOverlay.kt:583)");
            }
            float fDimensionResource2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_thumb_width, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1296603574, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessTrackHeight> (QuickSettingsShadeOverlay.kt:588)");
            }
            float fDimensionResource3 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_track_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701805866, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessVerticalPadding> (QuickSettingsShadeOverlay.kt:593)");
            }
            float fDimensionResource4 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_vertical_padding, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1641859786, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessRoundedCorner> (QuickSettingsShadeOverlay.kt:598)");
            }
            float fDimensionResource5 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_rounded_corner, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6624484, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessFrameWidth> (QuickSettingsShadeOverlay.kt:603)");
            }
            float fDimensionResource6 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_frame_width, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(991052554, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-brightnessFrameHeight> (QuickSettingsShadeOverlay.kt:608)");
            }
            float fDimensionResource7 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_frame_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            BrightnessSliderDimensions brightnessSliderDimensions = new BrightnessSliderDimensions(jM4523DpSizeYgX7TsA, fDimensionResource, fDimensionResource2, fDimensionResource3, fDimensionResource4, fDimensionResource5, fDimensionResource6, fDimensionResource7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return brightnessSliderDimensions;
        }

        public final float getHorizontalPadding(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-186768438, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-HorizontalPadding> (QuickSettingsShadeOverlay.kt:538)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_horizontal_padding, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        /* renamed from: getShortPadding-D9Ej5fM, reason: not valid java name */
        public final float m6548getShortPaddingD9Ej5fM() {
            return ShortPadding;
        }

        public final float getToolbarBottomPadding(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1454123098, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-ToolbarBottomPadding> (QuickSettingsShadeOverlay.kt:560)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.toolbar_bottom_padding, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        public final float getToolbarHeight(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1747163222, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-ToolbarHeight> (QuickSettingsShadeOverlay.kt:570)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_toolbar_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        public final float getVerticalPadding(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1447504630, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-VerticalPadding> (QuickSettingsShadeOverlay.kt:543)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_vertical_padding, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }

        public final VolumeSliderDimensions getVolumeSliderDimensions(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-794043100, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-VolumeSliderDimensions> (QuickSettingsShadeOverlay.kt:549)");
            }
            int i2 = i & 14;
            float sliderIconSize = getSliderIconSize(composer, i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1667058422, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-volumeThumbHeight> (QuickSettingsShadeOverlay.kt:623)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_volume_thumb_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-109962780, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-volumeThumbWidth> (QuickSettingsShadeOverlay.kt:628)");
            }
            float fDimensionResource2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_volume_thumb_width, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(932296298, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-volumeTrackHeight> (QuickSettingsShadeOverlay.kt:633)");
            }
            float fDimensionResource3 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_volume_track_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1250302390, i2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-volumeVerticalPadding> (QuickSettingsShadeOverlay.kt:618)");
            }
            float fDimensionResource4 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_volume_vertical_padding, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            VolumeSliderDimensions volumeSliderDimensions = new VolumeSliderDimensions(sliderIconSize, fDimensionResource, fDimensionResource2, fDimensionResource3, fDimensionResource4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return volumeSliderDimensions;
        }

        public final float getVolumeSliderExtraPadding(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(614145608, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.Dimensions.<get-VolumeSliderExtraPadding> (QuickSettingsShadeOverlay.kt:565)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_volume_extra_padding, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return fDimensionResource;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Elements {
        public static final Elements INSTANCE = new Elements();
        private static final ElementKey StatusBar = new ElementKey("QuickSettingsShadeOverlayStatusBar", null, null, false, 14, null);
        private static final ElementKey Panel = new ElementKey("QuickSettingsShadeOverlayPanel", null, null, false, 14, null);
        private static final ElementKey Header = new ElementKey("QuickSettingsShadeOverlayHeader", null, null, false, 14, null);

        public final ElementKey getHeader() {
            return Header;
        }

        public final ElementKey getPanel() {
            return Panel;
        }

        public final ElementKey getStatusBar() {
            return StatusBar;
        }
    }

    public final Modifier systemGestureExclusionInShade(Modifier modifier, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-139706516, i, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShade.systemGestureExclusionInShade (QuickSettingsShadeOverlay.kt:641)");
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        float horizontalPadding = Dimensions.INSTANCE.getHorizontalPadding(composer, 6);
        if (((Boolean) function0.invoke()).booleanValue()) {
            Modifier.Companion companion = Modifier.Companion;
            QuickSettingsShade$systemGestureExclusionInShade$1$1 quickSettingsShade$systemGestureExclusionInShade$1$1 = new QuickSettingsShade$systemGestureExclusionInShade$1$1();
            quickSettingsShade$systemGestureExclusionInShade$1$1.$density = density;
            quickSettingsShade$systemGestureExclusionInShade$1$1.$padding = horizontalPadding;
            VarHandle.storeStoreFence();
            modifier = modifier.then(SystemGestureExclusionKt.systemGestureExclusion(companion, quickSettingsShade$systemGestureExclusionInShade$1$1));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifier;
    }
}
