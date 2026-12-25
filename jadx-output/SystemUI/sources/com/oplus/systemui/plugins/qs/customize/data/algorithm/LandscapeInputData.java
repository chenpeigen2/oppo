package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LandscapeInputData extends BaseInputData {
    private final GridInfoEntity dstGridInfo;

    public LandscapeInputData(List<TileConfig> list, GridInfoEntity gridInfoEntity, GridInfoEntity gridInfoEntity2) {
        super(list, gridInfoEntity);
        this.dstGridInfo = gridInfoEntity2;
    }

    public final GridInfoEntity getDstGridInfo() {
        return this.dstGridInfo;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.BaseInputData
    public LandscapeInputData mergeTwoCols() {
        return new LandscapeInputData(DataConvertorKt.mergeTwoCols(getTiles()), DataConvertorKt.mergeTwoCols(getGridInfo()), DataConvertorKt.mergeTwoCols(this.dstGridInfo));
    }
}
