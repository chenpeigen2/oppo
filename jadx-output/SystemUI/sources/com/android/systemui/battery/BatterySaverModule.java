package com.android.systemui.battery;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.battery.domain.interactor.BatterySaverTileDataInteractor;
import com.android.systemui.qs.tiles.impl.battery.domain.interactor.BatterySaverTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.battery.ui.mapper.BatterySaverTileMapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BatterySaverModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String BATTERY_SAVER_TILE_SPEC = "battery";

        public final QSTileConfig provideBatterySaverTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("battery"), new QSTileUIConfig.Resource(R.drawable.qs_battery_saver_icon_off, R.string.battery_detail_switch_title), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideBatterySaverTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, BatterySaverTileMapper batterySaverTileMapper, BatterySaverTileDataInteractor batterySaverTileDataInteractor, BatterySaverTileUserActionInteractor batterySaverTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("battery"), batterySaverTileUserActionInteractor, batterySaverTileDataInteractor, batterySaverTileMapper, null);
        }
    }
}
