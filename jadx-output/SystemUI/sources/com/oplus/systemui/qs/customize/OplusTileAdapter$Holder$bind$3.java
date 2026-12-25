package com.oplus.systemui.qs.customize;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.View;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import com.oplus.systemui.qs.customize.OplusTileAdapter;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTileAdapter$Holder$bind$3 implements View.OnLongClickListener {
    public /* synthetic */ OplusTileAdapter.Holder this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        QSTileQueryHelper.OplusTileInfo oplusTileInfo = this.this$0.mTileInfo;
        OplusTileAdapter.Holder holder = this.this$0;
        if (oplusTileInfo == null) {
            LogUtil.i$default(LogUtil.TAG_QS, FileProvider$$ExternalSyntheticOutline0.m("OplusTileAdapter-", holder.tag), "mTileInfo is null", null, 8);
            return true;
        }
        if (holder.mHolderTileCallback == null) {
            LogUtil.i$default(LogUtil.TAG_QS, FileProvider$$ExternalSyntheticOutline0.m("OplusTileAdapter-", this.this$0.tag), "mHolderTileCallback is null", null, 8);
            return true;
        }
        view.startDragAndDrop(null, new View.DragShadowBuilder(this.this$0.mTileView), this.this$0.mTileInfo, 0);
        return true;
    }
}
