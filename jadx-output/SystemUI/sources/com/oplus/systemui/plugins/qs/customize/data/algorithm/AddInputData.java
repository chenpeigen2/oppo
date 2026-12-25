package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AddInputData extends BaseInputData {
    private final List<TileConfig> addTiles;
    public final int index;
    public final int pageIndex;

    public AddInputData(List<TileConfig> list, GridInfoEntity gridInfoEntity, List<TileConfig> list2, int i, int i2) {
        super(list, gridInfoEntity);
        this.addTiles = list2;
        this.pageIndex = i;
        this.index = i2;
    }

    public final List<TileConfig> getAddTiles() {
        return this.addTiles;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.BaseInputData
    public BaseInputData mergeTwoCols() {
        return new AddInputData(DataConvertorKt.mergeTwoCols(getTiles()), DataConvertorKt.mergeTwoCols(getGridInfo()), DataConvertorKt.mergeTwoCols(this.addTiles), this.pageIndex, this.index);
    }
}
