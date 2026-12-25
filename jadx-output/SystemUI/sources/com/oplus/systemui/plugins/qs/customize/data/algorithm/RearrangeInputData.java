package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RearrangeInputData extends BaseInputData {
    public RearrangeInputData(List<TileConfig> list, GridInfoEntity gridInfoEntity) {
        super(list, gridInfoEntity);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.BaseInputData
    public BaseInputData mergeTwoCols() {
        return new RearrangeInputData(DataConvertorKt.mergeTwoCols(getTiles()), DataConvertorKt.mergeTwoCols(getGridInfo()));
    }
}
