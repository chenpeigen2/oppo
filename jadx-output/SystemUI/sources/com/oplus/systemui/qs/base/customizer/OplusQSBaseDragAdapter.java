package com.oplus.systemui.qs.base.customizer;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.plugins.qs.QSTileQueryHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusQSBaseDragAdapter extends RecyclerView.Adapter {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class BaseHolder extends RecyclerView.ViewHolder {
        public BaseHolder(View view) {
            super(view);
        }

        public void bind(QSTileQueryHelper.OplusTileInfo oplusTileInfo, boolean z) {
        }
    }

    public abstract void addTile(QSTileQueryHelper.OplusTileInfo oplusTileInfo, int i);

    public abstract IQSCustomizer$EditType getEditType();

    public abstract QSTileQueryHelper.OplusTileInfo getTile(int i);

    public abstract int getTilePosition(QSTileQueryHelper.OplusTileInfo oplusTileInfo);

    public abstract void removeTile(int i);

    public abstract void setTileVisible(int i, boolean z);

    public abstract void swapTile(int i, int i2);
}
