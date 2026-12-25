package com.oplus.systemui.qs.slider;

import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailTilesContainerController$setTileClickListener$1 implements QsDetailTileView.OnClickTileListener {
    public /* synthetic */ QsDetailTileImpl $tile;
    public /* synthetic */ OplusQsDetailTilesContainerController this$0;

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView.OnClickTileListener
    public final void onClickTile(QSTile.State state) {
        this.this$0.handleClickTile(this.$tile, state);
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView.OnClickTileListener
    public final void onClickTileStateChanged(QSTile.State state) {
        OplusQsDetailTilesContainerController.access$handleClickTileStateChanged(this.this$0, this.$tile, state);
    }
}
