package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeformTileAlg implements ILocationAlg {
    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.ILocationAlg
    public boolean match(DeformInputData deformInputData) {
        List<TileConfig> tiles = deformInputData.getTiles();
        GridInfoEntity gridInfo = deformInputData.getGridInfo();
        return DeformAlgHelper.INSTANCE.isEndSizeValid$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(tiles.get(deformInputData.getTargetIndex()), deformInputData.getTargetSize(), gridInfo);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.ILocationAlg
    public List<TileConfig> process(DeformInputData deformInputData) {
        List<TileConfig> tiles = deformInputData.getTiles();
        GridInfoEntity gridInfo = deformInputData.getGridInfo();
        TileConfig tileConfig = tiles.get(deformInputData.getTargetIndex());
        DeformAlgHelper.INSTANCE.deform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(tiles, tileConfig, gridInfo, tileConfig.getSize(), deformInputData.getTargetSize(), true);
        return deformInputData.getTiles();
    }
}
