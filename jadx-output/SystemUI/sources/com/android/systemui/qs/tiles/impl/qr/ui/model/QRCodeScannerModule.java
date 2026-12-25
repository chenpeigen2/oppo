package com.android.systemui.qs.tiles.impl.qr.ui.model;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.qr.domain.interactor.QRCodeScannerTileDataInteractor;
import com.android.systemui.qs.tiles.impl.qr.domain.interactor.QRCodeScannerTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.qr.ui.mapper.QRCodeScannerTileMapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QRCodeScannerModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String QR_CODE_SCANNER_TILE_SPEC = "qr_code_scanner";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String QR_CODE_SCANNER_TILE_SPEC = "qr_code_scanner";

        public final QSTileConfig provideQRCodeScannerTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("qr_code_scanner"), new QSTileUIConfig.Resource(R.drawable.ic_qr_code_scanner, R.string.qr_code_scanner_title), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideQRCodeScannerTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, QRCodeScannerTileMapper qRCodeScannerTileMapper, QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor, QRCodeScannerTileUserActionInteractor qRCodeScannerTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("qr_code_scanner"), qRCodeScannerTileUserActionInteractor, qRCodeScannerTileDataInteractor, qRCodeScannerTileMapper, null);
        }
    }
}
