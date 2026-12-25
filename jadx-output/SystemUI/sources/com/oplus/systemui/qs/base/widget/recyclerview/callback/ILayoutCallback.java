package com.oplus.systemui.qs.base.widget.recyclerview.callback;

import com.oplusos.systemui.common.viewholder.CellInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface ILayoutCallback {
    default void onCellInfoChanged(CellInfo cellInfo) {
    }

    void onCellNumChanged(int i, int i2);
}
