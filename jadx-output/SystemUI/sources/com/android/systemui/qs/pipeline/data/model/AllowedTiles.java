package com.android.systemui.qs.pipeline.data.model;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AllowedTiles {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AllTiles implements AllowedTiles {
        public static final AllTiles INSTANCE = new AllTiles();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AllTiles);
        }

        public final int hashCode() {
            return 1939999563;
        }

        @Override // com.android.systemui.qs.pipeline.data.model.AllowedTiles
        public boolean isTileAllowed(TileSpec tileSpec) {
            return true;
        }

        public String toString() {
            return "AllTiles";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SpecificTiles implements AllowedTiles {
        private final List<TileSpec> tiles;

        /* JADX WARN: Multi-variable type inference failed */
        public SpecificTiles(List<? extends TileSpec> list) {
            this.tiles = list;
        }

        public final List<TileSpec> getTiles() {
            return this.tiles;
        }

        @Override // com.android.systemui.qs.pipeline.data.model.AllowedTiles
        public boolean isTileAllowed(TileSpec tileSpec) {
            return this.tiles.contains(tileSpec);
        }
    }

    boolean isTileAllowed(TileSpec tileSpec);
}
