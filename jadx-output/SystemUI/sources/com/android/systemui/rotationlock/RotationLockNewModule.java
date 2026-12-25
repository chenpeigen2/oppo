package com.android.systemui.rotationlock;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.rotation.domain.interactor.RotationLockTileDataInteractor;
import com.android.systemui.qs.tiles.impl.rotation.domain.interactor.RotationLockTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.rotation.ui.mapper.RotationLockTileMapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RotationLockNewModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String ROTATION_TILE_SPEC = "rotation";

        public final QSTileConfig provideRotationTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("rotation"), new QSTileUIConfig.Resource(R.drawable.vd_autorotate, R.string.quick_settings_rotation_unlocked_label), qsEventLogger.getNewInstanceId(), TileCategory.DISPLAY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideRotationTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, RotationLockTileMapper rotationLockTileMapper, RotationLockTileDataInteractor rotationLockTileDataInteractor, RotationLockTileUserActionInteractor rotationLockTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("rotation"), rotationLockTileUserActionInteractor, rotationLockTileDataInteractor, rotationLockTileMapper, null);
        }
    }
}
