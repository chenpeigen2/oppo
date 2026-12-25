package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableTileViewHolder$qsTileClickListener$1;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSResizeableTileView$init$tileLongClick$1 implements View.OnLongClickListener {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ QSTile $tile;
    public /* synthetic */ OplusQSResizeableTileView this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            return false;
        }
        this.$tile.longClick(this.$expandable);
        OplusQSResizeableTileView.TileClickListener tileClickListener = this.this$0.getTileClickListener();
        if (tileClickListener == null) {
            return true;
        }
        ((EditableTileViewHolder$qsTileClickListener$1) tileClickListener).tileOnClick("longClick", this.this$0.getTileState());
        return true;
    }
}
