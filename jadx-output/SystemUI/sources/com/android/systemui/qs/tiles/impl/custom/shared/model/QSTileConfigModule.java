package com.android.systemui.qs.tiles.impl.custom.shared.model;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileConfigModule {
    private final QSTileConfig config;

    public QSTileConfigModule(QSTileConfig qSTileConfig) {
        this.config = qSTileConfig;
    }

    public final QSTileConfig provideConfig() {
        return this.config;
    }

    public final TileSpec.CustomTileSpec provideCustomTileSpec() {
        return (TileSpec.CustomTileSpec) this.config.getTileSpec();
    }

    public final TileSpec.PlatformTileSpec providePlatformTileSpec() {
        return (TileSpec.PlatformTileSpec) this.config.getTileSpec();
    }

    public final TileSpec provideTileSpec() {
        return this.config.getTileSpec();
    }
}
