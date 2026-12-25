package com.oplus.systemui.qs.slider.detail.widget;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsDetailTileBaseView$init$onLongClickListener$1 implements View.OnLongClickListener {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ QsDetailTile $tile;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        QsColorUtil.INSTANCE.getClass();
        if (QsColorUtil.isSuperPowerSaveState) {
            return true;
        }
        this.$tile.longClick(this.$expandable);
        return true;
    }
}
