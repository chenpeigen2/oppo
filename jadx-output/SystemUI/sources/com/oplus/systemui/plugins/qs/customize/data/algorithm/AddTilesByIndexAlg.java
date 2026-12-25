package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AddTilesByIndexAlg implements ILocationAlg {
    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.ILocationAlg
    public List<TileConfig> process(AddInputData addInputData) {
        List<TileConfig> tiles = addInputData.getTiles();
        List<TileConfig> addTiles = addInputData.getAddTiles();
        return RearrangeAlgHelper.INSTANCE.addTilesByIndex$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(tiles, addInputData.getGridInfo(), addTiles, addInputData.getIndex());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.ILocationAlg
    public boolean match(AddInputData addInputData) {
        return true;
    }
}
