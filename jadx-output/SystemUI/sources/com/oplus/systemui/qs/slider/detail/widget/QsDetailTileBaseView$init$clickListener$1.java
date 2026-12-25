package com.oplus.systemui.qs.slider.detail.widget;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.slider.OplusQsDetailTilesContainerController$setTileClickListener$1;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsDetailTileBaseView$init$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ QsDetailTile $tile;
    public /* synthetic */ QsDetailTileBaseView this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        QSTile.State state;
        QSTile.State state2 = this.this$0.getState();
        if ((state2 != null && state2.state == 0) || ((state = this.this$0.getState()) != null && state.state == 101)) {
            this.$tile.click(this.$expandable);
            return;
        }
        QsDetailTileBaseView qsDetailTileBaseView = this.this$0;
        qsDetailTileBaseView.clicked = true;
        QsDetailTileView.OnClickTileListener clickTileListener = qsDetailTileBaseView.getClickTileListener();
        if (clickTileListener != null) {
            ((OplusQsDetailTilesContainerController$setTileClickListener$1) clickTileListener).onClickTile(this.this$0.getState());
        }
        this.$tile.click(this.$expandable);
    }
}
