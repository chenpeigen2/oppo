package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DeformInputData extends BaseInputData {
    public final int targetIndex;
    private final SpanSize targetSize;

    public DeformInputData(List<TileConfig> list, GridInfoEntity gridInfoEntity, int i, SpanSize spanSize) {
        super(list, gridInfoEntity);
        this.targetIndex = i;
        this.targetSize = spanSize;
    }

    public final int getTargetIndex() {
        return this.targetIndex;
    }

    public final SpanSize getTargetSize() {
        return this.targetSize;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.BaseInputData
    public BaseInputData mergeTwoCols() {
        return new DeformInputData(DataConvertorKt.mergeTwoCols(getTiles()), DataConvertorKt.mergeTwoCols(getGridInfo()), this.targetIndex, DataConvertorKt.mergeTwoCols(this.targetSize));
    }
}
