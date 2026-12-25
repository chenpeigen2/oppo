package com.android.systemui.plugins.qs;

import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.QSTile;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public abstract class QSTileQueryHelper {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ColorTileStateListener {
        void onCurrentTilesChanged(List<OplusTileInfo> list);

        void onStockTilesChanged(List<OplusTileInfo> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusTileInfo extends TileInfo {
        public static final int $stable = 8;
        private boolean visible;

        public OplusTileInfo(String str, QSTile.State state, boolean z) {
            super(str, state, z);
            this.visible = true;
        }

        public final boolean getVisible() {
            return this.visible;
        }

        public final void setVisible(boolean z) {
            this.visible = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class TileInfo {
        public static final int $stable = 8;
        private final boolean isSystem;
        private final String spec;
        private final QSTile.State state;

        public TileInfo(String str, QSTile.State state, boolean z) {
            this.spec = str;
            this.state = state;
            this.isSystem = z;
        }

        public final String getSpec() {
            return this.spec;
        }

        public final QSTile.State getState() {
            return this.state;
        }

        public final boolean isSystem() {
            return this.isSystem;
        }
    }

    public void clearCacheTile() {
    }

    public List<OplusTileInfo> getAllTiles() {
        return null;
    }

    public List<String> getDefaultTileSpecs() {
        return null;
    }

    public boolean isFinished() {
        return false;
    }

    public void queryTiles() {
    }

    public void setColorTileStateListener(ColorTileStateListener colorTileStateListener) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
