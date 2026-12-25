package com.android.systemui.qs.deprecated;

import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSPanelControllerBase$2$$ExternalSyntheticLambda0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
        if (tileRecord != null) {
            QSTile qSTile = tileRecord.tile;
            QSTileView qSTileView = tileRecord.tileView;
            if (qSTileView == null || qSTile == null || !qSTile.isTileReady()) {
                return;
            }
            qSTileView.onStateChanged(qSTile.getState());
        }
    }
}
