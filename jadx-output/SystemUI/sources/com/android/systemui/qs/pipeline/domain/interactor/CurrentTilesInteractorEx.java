package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CurrentTilesInteractorEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final CurrentTilesInteractorEx EMPTY = new CurrentTilesInteractorEx$Companion$EMPTY$1();

        public final CurrentTilesInteractorEx getEMPTY() {
            return EMPTY;
        }
    }

    default boolean filterTileSpec(TileSpec tileSpec) {
        return false;
    }

    default boolean interceptPrependDefault() {
        return false;
    }

    default boolean isNeedTileCollection() {
        return true;
    }

    default boolean keepNotInstalledTileSpecs(TileSpec.CustomTileSpec customTileSpec, Set<ComponentName> set) {
        return true;
    }

    default List<TileSpec> mapperTileSpecs(TileSpec tileSpec) {
        return null;
    }

    default void storeTileSpecs(List<? extends TileSpec> list, int i) {
    }
}
