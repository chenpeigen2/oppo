package com.oplus.systemui.plugins.qs.customize.data.model;

import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class TileConfigKt {
    public static final TileConfig replaceLoc(TileConfig tileConfig, Loc loc) {
        return TileConfig.copy$default(tileConfig, null, null, loc, null, 11);
    }

    public static final TileConfig replaceSize(TileConfig tileConfig, SpanSize spanSize) {
        return TileConfig.copy$default(tileConfig, null, spanSize, null, null, 13);
    }
}
