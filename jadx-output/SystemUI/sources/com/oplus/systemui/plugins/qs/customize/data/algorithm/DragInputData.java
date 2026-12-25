package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.Loc;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DragInputData extends BaseInputData {
    public final int draggingIndex;
    private final Loc endLoc;

    public DragInputData(List<TileConfig> list, GridInfoEntity gridInfoEntity, int i, Loc loc) {
        super(list, gridInfoEntity);
        this.draggingIndex = i;
        this.endLoc = loc;
    }

    public final int getDraggingIndex() {
        return this.draggingIndex;
    }

    public final Loc getEndLoc() {
        return this.endLoc;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.BaseInputData
    public BaseInputData mergeTwoCols() {
        return new DragInputData(DataConvertorKt.mergeTwoCols(getTiles()), DataConvertorKt.mergeTwoCols(getGridInfo()), this.draggingIndex, DataConvertorKt.mergeTwoCols(this.endLoc));
    }
}
