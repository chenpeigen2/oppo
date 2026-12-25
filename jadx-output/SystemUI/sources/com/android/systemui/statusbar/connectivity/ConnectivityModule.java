package com.android.systemui.statusbar.connectivity;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.dialog.InternetDetailsViewModel;
import com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileDataInteractor;
import com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.airplane.ui.mapper.AirplaneModeTileMapper;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileDataInteractor;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.cell.ui.mapper.MobileDataTileMapper;
import com.android.systemui.qs.tiles.impl.internet.domain.interactor.InternetTileDataInteractor;
import com.android.systemui.qs.tiles.impl.internet.domain.interactor.InternetTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.internet.ui.mapper.InternetTileMapper;
import com.android.systemui.qs.tiles.impl.saver.domain.interactor.DataSaverTileDataInteractor;
import com.android.systemui.qs.tiles.impl.saver.domain.interactor.DataSaverTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.saver.ui.mapper.DataSaverTileMapper;
import com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileDataInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.wifi.ui.mapper.WifiTileMapper;
import com.heytap.accessory.constant.AFConstants;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConnectivityModule {
    public static final String AIRPLANE_MODE_TILE_SPEC = "airplane";
    public static final String BLUETOOTH_TILE_SPEC = "bt";
    public static final String CAST_TILE_SPEC = "cast";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String DATA_SAVER_TILE_SPEC = "saver";
    public static final String HOTSPOT_TILE_SPEC = "hotspot";
    public static final String INTERNET_TILE_SPEC = "internet";
    public static final String MOBILE_DATA_TILE_SPEC = "cell";
    public static final String WIFI_TILE_SPEC = "wifi";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String AIRPLANE_MODE_TILE_SPEC = "airplane";
        public static final String BLUETOOTH_TILE_SPEC = "bt";
        public static final String CAST_TILE_SPEC = "cast";
        public static final String DATA_SAVER_TILE_SPEC = "saver";
        public static final String HOTSPOT_TILE_SPEC = "hotspot";
        public static final String INTERNET_TILE_SPEC = "internet";
        public static final String MOBILE_DATA_TILE_SPEC = "cell";
        public static final String WIFI_TILE_SPEC = "wifi";

        public final QSTileConfig provideAirplaneModeTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("airplane"), new QSTileUIConfig.Resource(R.drawable.qs_airplane_icon_off, R.string.airplane_mode), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, new QSTilePolicy.Restricted(CollectionsKt__CollectionsJVMKt.listOf("no_airplane_mode")), 80);
        }

        public final QSTileViewModel provideAirplaneModeTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, AirplaneModeTileMapper airplaneModeTileMapper, AirplaneModeTileDataInteractor airplaneModeTileDataInteractor, AirplaneModeTileUserActionInteractor airplaneModeTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("airplane"), airplaneModeTileUserActionInteractor, airplaneModeTileDataInteractor, airplaneModeTileMapper, null);
        }

        public final QSTileConfig provideBluetoothTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("bt"), new QSTileUIConfig.Resource(R.drawable.qs_bluetooth_icon_off, R.string.quick_settings_bluetooth_label), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileConfig provideCastTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("cast"), new QSTileUIConfig.Resource(R.drawable.ic_cast, R.string.quick_settings_cast_title), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileConfig provideDataSaverTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("saver"), new QSTileUIConfig.Resource(R.drawable.qs_data_saver_icon_off, R.string.data_saver), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideDataSaverTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, DataSaverTileMapper dataSaverTileMapper, DataSaverTileDataInteractor dataSaverTileDataInteractor, DataSaverTileUserActionInteractor dataSaverTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("saver"), dataSaverTileUserActionInteractor, dataSaverTileDataInteractor, dataSaverTileMapper, null);
        }

        public final QSTileConfig provideHotspotTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("hotspot"), new QSTileUIConfig.Resource(R.drawable.ic_hotspot, R.string.quick_settings_hotspot_label), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileConfig provideInternetTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("internet"), new QSTileUIConfig.Resource(R.drawable.ic_wifi_3, R.string.quick_settings_internet_label), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideInternetTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, InternetTileMapper internetTileMapper, InternetTileDataInteractor internetTileDataInteractor, InternetTileUserActionInteractor internetTileUserActionInteractor, InternetDetailsViewModel.Factory factory) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("internet"), internetTileUserActionInteractor, internetTileDataInteractor, internetTileMapper, factory.create());
        }

        public final QSTileConfig provideMobileDataTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("cell"), new QSTileUIConfig.Resource(R.drawable.ic_cell_on, R.string.quick_settings_cellular_detail_title), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideMobileDataTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, MobileDataTileMapper mobileDataTileMapper, MobileDataTileDataInteractor mobileDataTileDataInteractor, MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor, InternetDetailsViewModel.Factory factory) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("cell"), mobileDataTileUserActionInteractor, mobileDataTileDataInteractor, mobileDataTileMapper, factory.create());
        }

        public final QSTileConfig provideWifiTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("wifi"), new QSTileUIConfig.Resource(WifiIcons.WIFI_FULL_ICONS[4], R.string.quick_settings_wifi_label), qsEventLogger.getNewInstanceId(), TileCategory.CONNECTIVITY, (String) null, new QSTilePolicy.Restricted(CollectionsKt__CollectionsJVMKt.listOf("no_change_wifi_state")), 80);
        }

        public final QSTileViewModel provideWifiTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, WifiTileMapper wifiTileMapper, WifiTileDataInteractor wifiTileDataInteractor, WifiTileUserActionInteractor wifiTileUserActionInteractor, InternetDetailsViewModel.Factory factory) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("wifi"), wifiTileUserActionInteractor, wifiTileDataInteractor, wifiTileMapper, factory.create());
        }
    }
}
