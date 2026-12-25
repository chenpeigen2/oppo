package com.oplusos.systemui.common.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class GridViewHolder extends BaseViewHolder {
    private CellInfo cellInfo;

    public GridViewHolder(Context context, int i, ViewGroup viewGroup, ViewModel viewModel) {
        super(context, i, viewGroup, viewModel);
    }

    public final CellInfo getCellInfo() {
        return this.cellInfo;
    }

    public final GridData getGridData() {
        return (GridData) getData();
    }

    public final boolean isCellInfoValid() {
        CellInfo cellInfo = this.cellInfo;
        return cellInfo != null && cellInfo.getCellWidth() > 0 && cellInfo.getCellHeight() > 0;
    }

    public void onCellInfoChanged(CellInfo cellInfo) {
    }

    public final void setCellInfo(CellInfo cellInfo) {
        if (Intrinsics.areEqual(this.cellInfo, cellInfo)) {
            return;
        }
        this.cellInfo = cellInfo;
        if (cellInfo != null) {
            onCellInfoChanged(cellInfo);
        }
    }
}
