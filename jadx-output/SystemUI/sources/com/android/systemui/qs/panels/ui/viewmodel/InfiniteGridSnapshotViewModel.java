package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InfiniteGridSnapshotViewModel {
    private static final Companion Companion = new Companion();
    private final State canUndo$delegate;
    private final CurrentTilesInteractor currentTilesInteractor;
    private final IconTilesInteractor iconTilesInteractor;
    private final List<InfiniteGridSnapshot> snapshots = SnapshotStateKt.toMutableStateList(CollectionsKt__CollectionsKt.emptyList());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        InfiniteGridSnapshotViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InfiniteGridSnapshot {
        private final Set<TileSpec> largeTiles;
        private final List<TileSpec> tiles;

        /* JADX WARN: Multi-variable type inference failed */
        public InfiniteGridSnapshot(List<? extends TileSpec> list, Set<? extends TileSpec> set) {
            this.tiles = list;
            this.largeTiles = set;
        }

        public final List<TileSpec> component1() {
            return this.tiles;
        }

        public final Set<TileSpec> component2() {
            return this.largeTiles;
        }

        public final InfiniteGridSnapshot copy(List<? extends TileSpec> list, Set<? extends TileSpec> set) {
            return new InfiniteGridSnapshot(list, set);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InfiniteGridSnapshot)) {
                return false;
            }
            InfiniteGridSnapshot infiniteGridSnapshot = (InfiniteGridSnapshot) obj;
            return Intrinsics.areEqual(this.tiles, infiniteGridSnapshot.tiles) && Intrinsics.areEqual(this.largeTiles, infiniteGridSnapshot.largeTiles);
        }

        public final Set<TileSpec> getLargeTiles() {
            return this.largeTiles;
        }

        public final List<TileSpec> getTiles() {
            return this.tiles;
        }

        public final int hashCode() {
            return this.largeTiles.hashCode() + (this.tiles.hashCode() * 31);
        }

        public String toString() {
            return "InfiniteGridSnapshot(tiles=" + this.tiles + ", largeTiles=" + this.largeTiles + ")";
        }
    }

    public static boolean $r8$lambda$NmP7Ddv8G7SJjm8hIjMimvwbpAc(InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel) {
        return !infiniteGridSnapshotViewModel.snapshots.isEmpty();
    }

    public InfiniteGridSnapshotViewModel(CurrentTilesInteractor currentTilesInteractor, IconTilesInteractor iconTilesInteractor) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.iconTilesInteractor = iconTilesInteractor;
        InfiniteGridSnapshotViewModel$$ExternalSyntheticLambda0 infiniteGridSnapshotViewModel$$ExternalSyntheticLambda0 = new InfiniteGridSnapshotViewModel$$ExternalSyntheticLambda0();
        infiniteGridSnapshotViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.canUndo$delegate = SnapshotStateKt.derivedStateOf(infiniteGridSnapshotViewModel$$ExternalSyntheticLambda0);
    }

    public final void clearStack() {
        this.snapshots.clear();
    }

    public final boolean getCanUndo() {
        return ((Boolean) this.canUndo$delegate.getValue()).booleanValue();
    }

    public final void takeSnapshot(List<? extends TileSpec> list, Set<? extends TileSpec> set) {
        InfiniteGridSnapshot infiniteGridSnapshot = new InfiniteGridSnapshot(list, set);
        if (!infiniteGridSnapshot.equals(CollectionsKt___CollectionsKt.lastOrNull((List) this.snapshots))) {
            this.snapshots.add(infiniteGridSnapshot);
        }
        while (this.snapshots.size() > 10) {
            CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.snapshots);
        }
    }

    public final void undo() {
        InfiniteGridSnapshot infiniteGridSnapshot = (InfiniteGridSnapshot) CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.snapshots);
        if (infiniteGridSnapshot != null) {
            this.currentTilesInteractor.setTiles(infiniteGridSnapshot.getTiles());
            this.iconTilesInteractor.setLargeTiles(infiniteGridSnapshot.getLargeTiles());
        }
    }
}
