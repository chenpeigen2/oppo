package com.oplus.systemui.qs.slider.detail.widget;

import android.view.View;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface QsDetailTileView extends QSTile.Callback {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnClickTileListener {
        void onClickTile(QSTile.State state);

        void onClickTileStateChanged(QSTile.State state);
    }

    View getBgContainer();

    void init(QsDetailTile qsDetailTile);

    void onDrawableUpdate();

    void onOutlineUpdate();

    void updateIconTint();
}
