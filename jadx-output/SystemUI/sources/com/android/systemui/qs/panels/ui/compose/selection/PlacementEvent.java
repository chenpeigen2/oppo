package com.android.systemui.qs.panels.ui.compose.selection;

import com.android.systemui.qs.pipeline.shared.TileSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PlacementEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaceToIndex implements PlacementEvent {
        private final TileSpec movingSpec;
        public final int targetIndex;

        public PlaceToIndex(TileSpec tileSpec, int i) {
            this.movingSpec = tileSpec;
            this.targetIndex = i;
        }

        @Override // com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent
        public TileSpec getMovingSpec() {
            return this.movingSpec;
        }

        public final int getTargetIndex() {
            return this.targetIndex;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaceToTileSpec implements PlacementEvent {
        private final TileSpec movingSpec;
        private final TileSpec targetSpec;

        public PlaceToTileSpec(TileSpec tileSpec, TileSpec tileSpec2) {
            this.movingSpec = tileSpec;
            this.targetSpec = tileSpec2;
        }

        @Override // com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent
        public TileSpec getMovingSpec() {
            return this.movingSpec;
        }

        public final TileSpec getTargetSpec() {
            return this.targetSpec;
        }
    }

    TileSpec getMovingSpec();
}
