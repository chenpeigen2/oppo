package com.android.systemui.accessibility.qs;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.colorcorrection.domain.interactor.ColorCorrectionTileDataInteractor;
import com.android.systemui.qs.tiles.impl.colorcorrection.domain.interactor.ColorCorrectionUserActionInteractor;
import com.android.systemui.qs.tiles.impl.colorcorrection.ui.mapper.ColorCorrectionTileMapper;
import com.android.systemui.qs.tiles.impl.fontscaling.domain.interactor.FontScalingTileDataInteractor;
import com.android.systemui.qs.tiles.impl.fontscaling.domain.interactor.FontScalingTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.fontscaling.ui.mapper.FontScalingTileMapper;
import com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor.HearingDevicesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor.HearingDevicesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.hearingdevices.ui.mapper.HearingDevicesTileMapper;
import com.android.systemui.qs.tiles.impl.inversion.domain.interactor.ColorInversionTileDataInteractor;
import com.android.systemui.qs.tiles.impl.inversion.domain.interactor.ColorInversionUserActionInteractor;
import com.android.systemui.qs.tiles.impl.inversion.ui.mapper.ColorInversionTileMapper;
import com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor;
import com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.night.ui.mapper.NightDisplayTileMapper;
import com.android.systemui.qs.tiles.impl.onehanded.domain.OneHandedModeTileDataInteractor;
import com.android.systemui.qs.tiles.impl.onehanded.domain.OneHandedModeTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.onehanded.ui.mapper.OneHandedModeTileMapper;
import com.android.systemui.qs.tiles.impl.reducebrightness.domain.interactor.ReduceBrightColorsTileDataInteractor;
import com.android.systemui.qs.tiles.impl.reducebrightness.domain.interactor.ReduceBrightColorsTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.reducebrightness.ui.mapper.ReduceBrightColorsTileMapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSAccessibilityModule {
    public static final String COLOR_CORRECTION_TILE_SPEC = "color_correction";
    public static final String COLOR_INVERSION_TILE_SPEC = "inversion";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String FONT_SCALING_TILE_SPEC = "font_scaling";
    public static final String HEARING_DEVICES_TILE_SPEC = "hearing_devices";
    public static final String NIGHT_DISPLAY_TILE_SPEC = "night";
    public static final String ONE_HANDED_TILE_SPEC = "onehanded";
    public static final String REDUCE_BRIGHTNESS_TILE_SPEC = "reduce_brightness";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COLOR_CORRECTION_TILE_SPEC = "color_correction";
        public static final String COLOR_INVERSION_TILE_SPEC = "inversion";
        public static final String FONT_SCALING_TILE_SPEC = "font_scaling";
        public static final String HEARING_DEVICES_TILE_SPEC = "hearing_devices";
        public static final String NIGHT_DISPLAY_TILE_SPEC = "night";
        public static final String ONE_HANDED_TILE_SPEC = "onehanded";
        public static final String REDUCE_BRIGHTNESS_TILE_SPEC = "reduce_brightness";

        public final QSTileConfig provideColorCorrectionTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("color_correction"), new QSTileUIConfig.Resource(R.drawable.ic_qs_color_correction, R.string.quick_settings_color_correction_label), qsEventLogger.getNewInstanceId(), TileCategory.ACCESSIBILITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideColorCorrectionTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ColorCorrectionTileMapper colorCorrectionTileMapper, ColorCorrectionTileDataInteractor colorCorrectionTileDataInteractor, ColorCorrectionUserActionInteractor colorCorrectionUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("color_correction"), colorCorrectionUserActionInteractor, colorCorrectionTileDataInteractor, colorCorrectionTileMapper, null);
        }

        public final QSTileConfig provideColorInversionTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("inversion"), new QSTileUIConfig.Resource(R.drawable.qs_invert_colors_icon_off, R.string.quick_settings_inversion_label), qsEventLogger.getNewInstanceId(), TileCategory.ACCESSIBILITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideColorInversionTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ColorInversionTileMapper colorInversionTileMapper, ColorInversionTileDataInteractor colorInversionTileDataInteractor, ColorInversionUserActionInteractor colorInversionUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("inversion"), colorInversionUserActionInteractor, colorInversionTileDataInteractor, colorInversionTileMapper, null);
        }

        public final QSTileConfig provideFontScalingTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("font_scaling"), new QSTileUIConfig.Resource(R.drawable.ic_qs_font_scaling, R.string.quick_settings_font_scaling_label), qsEventLogger.getNewInstanceId(), TileCategory.DISPLAY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideFontScalingTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, FontScalingTileMapper fontScalingTileMapper, FontScalingTileDataInteractor fontScalingTileDataInteractor, FontScalingTileUserActionInteractor fontScalingTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("font_scaling"), fontScalingTileUserActionInteractor, fontScalingTileDataInteractor, fontScalingTileMapper, null);
        }

        public final QSTileConfig provideHearingDevicesTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("hearing_devices"), new QSTileUIConfig.Resource(R.drawable.qs_hearing_devices_icon, R.string.quick_settings_hearing_devices_label), qsEventLogger.getNewInstanceId(), TileCategory.ACCESSIBILITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideHearingDevicesTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, HearingDevicesTileMapper hearingDevicesTileMapper, HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor, HearingDevicesTileUserActionInteractor hearingDevicesTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("hearing_devices"), hearingDevicesTileUserActionInteractor, hearingDevicesTileDataInteractor, hearingDevicesTileMapper, null);
        }

        public final QSTileConfig provideNightDisplayTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("night"), new QSTileUIConfig.Resource(R.drawable.qs_nightlight_icon_off, R.string.quick_settings_night_display_label), qsEventLogger.getNewInstanceId(), TileCategory.DISPLAY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideNightDisplayTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, NightDisplayTileMapper nightDisplayTileMapper, NightDisplayTileDataInteractor nightDisplayTileDataInteractor, NightDisplayTileUserActionInteractor nightDisplayTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("night"), nightDisplayTileUserActionInteractor, nightDisplayTileDataInteractor, nightDisplayTileMapper, null);
        }

        public final QSTileViewModel provideOneHandedModeTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, OneHandedModeTileMapper oneHandedModeTileMapper, OneHandedModeTileDataInteractor oneHandedModeTileDataInteractor, OneHandedModeTileUserActionInteractor oneHandedModeTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("onehanded"), oneHandedModeTileUserActionInteractor, oneHandedModeTileDataInteractor, oneHandedModeTileMapper, null);
        }

        public final QSTileConfig provideOneHandedTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("onehanded"), new QSTileUIConfig.Resource(android.R.drawable.item_background_activated_holo_dark, R.string.quick_settings_onehanded_label), qsEventLogger.getNewInstanceId(), TileCategory.ACCESSIBILITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileConfig provideReduceBrightColorsTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("reduce_brightness"), new QSTileUIConfig.Resource(R.drawable.qs_extra_dim_icon_on, android.R.string.usb_unsupported_audio_accessory_title), qsEventLogger.getNewInstanceId(), TileCategory.DISPLAY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideReduceBrightColorsTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ReduceBrightColorsTileMapper reduceBrightColorsTileMapper, ReduceBrightColorsTileDataInteractor reduceBrightColorsTileDataInteractor, ReduceBrightColorsTileUserActionInteractor reduceBrightColorsTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("reduce_brightness"), reduceBrightColorsTileUserActionInteractor, reduceBrightColorsTileDataInteractor, reduceBrightColorsTileMapper, null);
        }
    }
}
