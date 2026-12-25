package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BaseInputData {
    private final GridInfoEntity gridInfo;
    private final List<TileConfig> tiles;

    public BaseInputData(List<TileConfig> list, GridInfoEntity gridInfoEntity) {
        this.tiles = list;
        this.gridInfo = gridInfoEntity;
    }

    public final GridInfoEntity getGridInfo() {
        return this.gridInfo;
    }

    public final List<TileConfig> getTiles() {
        return this.tiles;
    }

    public BaseInputData mergeTwoCols() {
        return new BaseInputData(DataConvertorKt.mergeTwoCols(this.tiles), DataConvertorKt.mergeTwoCols(this.gridInfo));
    }
}
