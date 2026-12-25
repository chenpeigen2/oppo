package com.android.systemui.qs.panels.data.model;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TextFeedbackRequestModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class FeedbackForTile implements TextFeedbackRequestModel {
        private final TileSpec tile;

        public FeedbackForTile(TileSpec tileSpec) {
            this.tile = tileSpec;
        }

        public final TileSpec component1() {
            return this.tile;
        }

        public final FeedbackForTile copy(TileSpec tileSpec) {
            return new FeedbackForTile(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FeedbackForTile) && Intrinsics.areEqual(this.tile, ((FeedbackForTile) obj).tile);
        }

        public final TileSpec getTile() {
            return this.tile;
        }

        public final int hashCode() {
            return this.tile.hashCode();
        }

        public String toString() {
            return "FeedbackForTile(tile=" + this.tile + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoFeedback implements TextFeedbackRequestModel {
        public static final NoFeedback INSTANCE = new NoFeedback();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFeedback);
        }

        public final int hashCode() {
            return 242819057;
        }

        public String toString() {
            return "NoFeedback";
        }
    }
}
