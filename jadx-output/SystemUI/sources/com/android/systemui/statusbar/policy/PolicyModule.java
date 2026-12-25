package com.android.systemui.statusbar.policy;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.ModesDndTile;
import com.android.systemui.qs.tiles.ModesTile;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.alarm.domain.interactor.AlarmTileDataInteractor;
import com.android.systemui.qs.tiles.impl.alarm.domain.interactor.AlarmTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.alarm.ui.mapper.AlarmTileMapper;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileDataInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.ui.mapper.FlashlightTileMapper;
import com.android.systemui.qs.tiles.impl.location.domain.interactor.LocationTileDataInteractor;
import com.android.systemui.qs.tiles.impl.location.domain.interactor.LocationTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.location.ui.mapper.LocationTileMapper;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.ui.ModesDndTileMapper;
import com.android.systemui.qs.tiles.impl.modes.ui.mapper.ModesTileMapper;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.sensorprivacy.ui.mapper.SensorPrivacyToggleTileMapper;
import com.android.systemui.qs.tiles.impl.sensorprivacy.ui.model.SensorPrivacyTileResources;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.UiModeNightTileDataInteractor;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.UiModeNightTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.uimodenight.ui.mapper.UiModeNightTileMapper;
import com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor;
import com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.work.ui.mapper.WorkModeTileMapper;
import com.heytap.accessory.constant.AFConstants;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PolicyModule {
    public static final String ALARM_TILE_SPEC = "alarm";
    public static final String CAMERA_TOGGLE_TILE_SPEC = "cameratoggle";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String FLASHLIGHT_TILE_SPEC = "flashlight";
    public static final String LOCATION_TILE_SPEC = "location";
    public static final String MIC_TOGGLE_TILE_SPEC = "mictoggle";
    public static final String MODES_DND_TILE_SPEC = "modes_dnd";
    public static final String MODES_TILE_SPEC = "dnd";
    public static final String UIMODENIGHT_TILE_SPEC = "dark";
    public static final String WORK_MODE_TILE_SPEC = "work";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ALARM_TILE_SPEC = "alarm";
        public static final String CAMERA_TOGGLE_TILE_SPEC = "cameratoggle";
        public static final String FLASHLIGHT_TILE_SPEC = "flashlight";
        public static final String LOCATION_TILE_SPEC = "location";
        public static final String MIC_TOGGLE_TILE_SPEC = "mictoggle";
        public static final String MODES_DND_TILE_SPEC = "modes_dnd";
        public static final String MODES_TILE_SPEC = "dnd";
        public static final String UIMODENIGHT_TILE_SPEC = "dark";
        public static final String WORK_MODE_TILE_SPEC = "work";

        public final QSTileImpl bindDndModeTile(ModesDndTile modesDndTile) {
            return modesDndTile;
        }

        public final QSTileImpl bindModesTile(ModesTile modesTile) {
            return modesTile;
        }

        public final QSTileConfig provideAlarmTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("alarm"), new QSTileUIConfig.Resource(R.drawable.ic_alarm, R.string.status_bar_alarm), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideAlarmTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, AlarmTileMapper alarmTileMapper, AlarmTileDataInteractor alarmTileDataInteractor, AlarmTileUserActionInteractor alarmTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("alarm"), alarmTileUserActionInteractor, alarmTileDataInteractor, alarmTileMapper, null);
        }

        public final QSTileImpl provideBinaryOrLevelOldFlashlightTile(Provider provider, Provider provider2) {
            return (QSTileImpl) provider2.get();
        }

        public final QSTileAvailabilityInteractor provideCameraToggleAvailabilityInteractor(SensorPrivacyToggleTileDataInteractor.Factory factory) {
            return factory.create(2);
        }

        public final QSTileConfig provideCameraToggleTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("cameratoggle"), new QSTileUIConfig.Resource(R.drawable.qs_camera_access_icon_off, R.string.quick_settings_camera_label), qsEventLogger.getNewInstanceId(), TileCategory.PRIVACY, (String) null, new QSTilePolicy.Restricted(CollectionsKt__CollectionsJVMKt.listOf("disallow_camera_toggle")), 80);
        }

        public final QSTileViewModel provideCameraToggleTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, SensorPrivacyToggleTileMapper.Factory factory, SensorPrivacyToggleTileDataInteractor.Factory factory2, SensorPrivacyToggleTileUserActionInteractor.Factory factory3) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("cameratoggle"), factory3.create(2), factory2.create(2), factory.create(SensorPrivacyTileResources.CameraPrivacyTileResources.INSTANCE), null);
        }

        public final QSTileConfig provideDndModeTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("modes_dnd"), new QSTileUIConfig.Resource(R.drawable.qs_dnd_icon_off, R.string.quick_settings_dnd_label), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideDndModeTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ModesDndTileMapper modesDndTileMapper, ModesDndTileDataInteractor modesDndTileDataInteractor, ModesDndTileUserActionInteractor modesDndTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("modes_dnd"), modesDndTileUserActionInteractor, modesDndTileDataInteractor, modesDndTileMapper, null);
        }

        public final QSTileConfig provideFlashlightTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("flashlight"), new QSTileUIConfig.Resource(R.drawable.qs_flashlight_icon_off, R.string.quick_settings_flashlight_label), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideFlashlightTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, FlashlightTileMapper flashlightTileMapper, FlashlightTileDataInteractor flashlightTileDataInteractor, FlashlightTileUserActionInteractor flashlightTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("flashlight"), flashlightTileUserActionInteractor, flashlightTileDataInteractor, flashlightTileMapper, null);
        }

        public final QSTileConfig provideLocationTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("location"), new QSTileUIConfig.Resource(R.drawable.qs_location_icon_off, R.string.quick_settings_location_label), qsEventLogger.getNewInstanceId(), TileCategory.PRIVACY, (String) null, new QSTilePolicy.Restricted(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"no_share_location", "no_config_location"})), 80);
        }

        public final QSTileViewModel provideLocationTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, LocationTileMapper locationTileMapper, LocationTileDataInteractor locationTileDataInteractor, LocationTileUserActionInteractor locationTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("location"), locationTileUserActionInteractor, locationTileDataInteractor, locationTileMapper, null);
        }

        public final QSTileAvailabilityInteractor provideMicToggleModeAvailabilityInteractor(SensorPrivacyToggleTileDataInteractor.Factory factory) {
            return factory.create(1);
        }

        public final QSTileConfig provideMicrophoneToggleTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("mictoggle"), new QSTileUIConfig.Resource(R.drawable.qs_mic_access_off, R.string.quick_settings_mic_label), qsEventLogger.getNewInstanceId(), TileCategory.PRIVACY, (String) null, new QSTilePolicy.Restricted(CollectionsKt__CollectionsJVMKt.listOf("disallow_microphone_toggle")), 80);
        }

        public final QSTileViewModel provideMicrophoneToggleTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, SensorPrivacyToggleTileMapper.Factory factory, SensorPrivacyToggleTileDataInteractor.Factory factory2, SensorPrivacyToggleTileUserActionInteractor.Factory factory3) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("mictoggle"), factory3.create(1), factory2.create(1), factory.create(SensorPrivacyTileResources.MicrophonePrivacyTileResources.INSTANCE), null);
        }

        public final QSTileConfig provideModesTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("dnd"), new QSTileUIConfig.Resource(android.R.drawable.menu_background_fill_parent_width, R.string.quick_settings_modes_label), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, new QSTilePolicy.Restricted(CollectionsKt__CollectionsJVMKt.listOf("no_adjust_volume")), 80);
        }

        public final QSTileViewModel provideModesTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ModesTileMapper modesTileMapper, ModesTileDataInteractor modesTileDataInteractor, ModesTileUserActionInteractor modesTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("dnd"), modesTileUserActionInteractor, modesTileDataInteractor, modesTileMapper, null);
        }

        public final QSTileConfig provideUiModeNightTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("dark"), new QSTileUIConfig.Resource(R.drawable.qs_light_dark_theme_icon_off, R.string.quick_settings_ui_mode_night_label), qsEventLogger.getNewInstanceId(), TileCategory.DISPLAY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideUiModeNightTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, UiModeNightTileMapper uiModeNightTileMapper, UiModeNightTileDataInteractor uiModeNightTileDataInteractor, UiModeNightTileUserActionInteractor uiModeNightTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("dark"), uiModeNightTileUserActionInteractor, uiModeNightTileDataInteractor, uiModeNightTileMapper, null);
        }

        public final QSTileConfig provideWorkModeTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("work"), new QSTileUIConfig.Resource(android.R.drawable.textfield_search_empty, R.string.quick_settings_work_mode_label), qsEventLogger.getNewInstanceId(), TileCategory.PRIVACY, (String) null, (QSTilePolicy) null, 48);
        }

        public final QSTileViewModel provideWorkModeTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, WorkModeTileMapper workModeTileMapper, WorkModeTileDataInteractor workModeTileDataInteractor, WorkModeTileUserActionInteractor workModeTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("work"), workModeTileUserActionInteractor, workModeTileDataInteractor, workModeTileMapper, null);
        }
    }
}
