package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Offset;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCellKt;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTileListState implements DragAndDropState {
    public static final Companion Companion = new Companion();
    private final SnapshotStateList _tiles;
    public final int columns;
    public final int largeTilesSpan;
    private Set<? extends TileSpec> largeTilesSpecs;
    private final List<GridCell> tiles;
    private final MutableState draggedCell$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState draggedPosition$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState dragType$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.EditTileListState$movedOutOfBounds$1, reason: invalid class name */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ SizedTile $draggedTile;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            GridCell gridCell = (GridCell) obj;
            return (gridCell instanceof TileGridCell) && Intrinsics.areEqual(((TileGridCell) gridCell).getTile().getTileSpec(), ((EditTileViewModel) this.$draggedTile.getTile()).getTileSpec());
        }
    }

    public EditTileListState(List<EditTileViewModel> list, Set<? extends TileSpec> set, int i, int i2) {
        this.columns = i;
        this.largeTilesSpan = i2;
        SnapshotStateList mutableStateList = SnapshotStateKt.toMutableStateList(toGridCells(list, set));
        this._tiles = mutableStateList;
        this.tiles = mutableStateList;
        this.largeTilesSpecs = set;
    }

    private void setDragType(DragType dragType) {
        this.dragType$delegate.setValue(dragType);
    }

    private void setDraggedCell(SizedTile sizedTile) {
        this.draggedCell$delegate.setValue(sizedTile);
    }

    /* renamed from: setDraggedPosition-k-4lQ0M, reason: not valid java name */
    private void m6438setDraggedPositionk4lQ0M(long j) {
        this.draggedPosition$delegate.setValue(Offset.m2828boximpl(j));
    }

    public final TileSpec findNeighboringTile(TileSpec tileSpec) {
        List<TileSpec> listTileSpecs = tileSpecs();
        int iIndexOf = listTileSpecs.indexOf(tileSpec);
        if (iIndexOf == -1) {
            return null;
        }
        if (iIndexOf != listTileSpecs.size() - 1) {
            return listTileSpecs.get(iIndexOf + 1);
        }
        if (listTileSpecs.size() > 1) {
            return listTileSpecs.get(iIndexOf - 1);
        }
        return null;
    }

    public final int getColumns() {
        return this.columns;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.DragAndDropState
    public boolean getDragInProgress() {
        return getDraggedCell() != null;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.DragAndDropState
    public DragType getDragType() {
        return (DragType) this.dragType$delegate.getValue();
    }

    @Override // com.android.systemui.qs.panels.ui.compose.DragAndDropState
    public SizedTile getDraggedCell() {
        return (SizedTile) this.draggedCell$delegate.getValue();
    }

    @Override // com.android.systemui.qs.panels.ui.compose.DragAndDropState
    /* renamed from: getDraggedPosition-F1C5BW0 */
    public long mo6437getDraggedPositionF1C5BW0() {
        return ((Offset) this.draggedPosition$delegate.getValue()).packedValue;
    }

    public final int getLargeTilesSpan() {
        return this.largeTilesSpan;
    }

    public final Set<TileSpec> getLargeTilesSpecs() {
        return this.largeTilesSpecs;
    }

    public final List<GridCell> getTiles() {
        return this.tiles;
    }

    public final int indexOf(TileSpec tileSpec) {
        int i = 0;
        for (GridCell gridCell : this._tiles) {
            if ((gridCell instanceof TileGridCell) && Intrinsics.areEqual(((TileGridCell) gridCell).getTile().getTileSpec(), tileSpec)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean isDraggedCellRemovable() {
        EditTileViewModel editTileViewModel;
        if (getDragType() == DragType.Add) {
            return true;
        }
        SizedTile draggedCell = getDraggedCell();
        return (draggedCell == null || (editTileViewModel = (EditTileViewModel) draggedCell.getTile()) == null) ? false : editTileViewModel.isRemovable();
    }

    @Override // com.android.systemui.qs.panels.ui.compose.DragAndDropState
    public boolean isMoving(TileSpec tileSpec) {
        SizedTile draggedCell = getDraggedCell();
        if (draggedCell != null) {
            return Intrinsics.areEqual(((EditTileViewModel) draggedCell.getTile()).getTileSpec(), tileSpec);
        }
        return false;
    }

    public final void movedOutOfBounds() {
        SizedTile draggedCell = getDraggedCell();
        if (draggedCell == null) {
            return;
        }
        SnapshotStateList snapshotStateList = this._tiles;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$draggedTile = draggedCell;
        VarHandle.storeStoreFence();
        snapshotStateList.removeIf(anonymousClass1);
        m6438setDraggedPositionk4lQ0M(Offset.Companion.m2842getUnspecifiedF1C5BW0());
        regenerateGrid();
    }

    public final void onDrop() {
        setDraggedCell(null);
        m6438setDraggedPositionk4lQ0M(Offset.Companion.m2842getUnspecifiedF1C5BW0());
        setDragType(null);
        regenerateGrid();
    }

    /* renamed from: onMoved-k-4lQ0M, reason: not valid java name */
    public final void m6439onMovedk4lQ0M(long j) {
        m6438setDraggedPositionk4lQ0M(j);
    }

    @Override // com.android.systemui.qs.panels.ui.compose.DragAndDropState
    public void onStarted(SizedTile sizedTile, DragType dragType) {
        setDraggedCell(sizedTile);
        setDragType(dragType);
    }

    public final void onTargeting(int i, boolean z) {
        int iIndexOf;
        SizedTile draggedCell = getDraggedCell();
        if (draggedCell == null || (iIndexOf = indexOf(((EditTileViewModel) draggedCell.getTile()).getTileSpec())) == i) {
            return;
        }
        if (z) {
            i++;
        }
        SnapshotStateList snapshotStateList = this._tiles;
        if (iIndexOf != -1) {
            GridCell gridCell = (GridCell) snapshotStateList.remove(iIndexOf);
            regenerateGrid();
            SnapshotStateList snapshotStateList2 = this._tiles;
            snapshotStateList2.add(RangesKt___RangesKt.coerceIn(i, 0, snapshotStateList2.getSize()), gridCell);
        } else {
            snapshotStateList.add(RangesKt___RangesKt.coerceIn(i, 0, snapshotStateList.getSize()), new TileGridCell(draggedCell, 0, 0));
        }
        regenerateGrid();
    }

    public final void regenerateGrid() {
        SnapshotStateList snapshotStateList = this._tiles;
        ArrayList arrayList = new ArrayList();
        for (Object obj : snapshotStateList) {
            if (obj instanceof TileGridCell) {
                arrayList.add(obj);
            }
        }
        List<GridCell> gridCells = TileGridCellKt.toGridCells(arrayList, this.columns, 0);
        this._tiles.clear();
        this._tiles.addAll(gridCells);
    }

    public final void resizeTile(TileSpec tileSpec, boolean z) {
        int iIndexOf = indexOf(tileSpec);
        if (iIndexOf != -1) {
            TileGridCell tileGridCell = (TileGridCell) this._tiles.get(iIndexOf);
            if (tileGridCell.isIcon() == z) {
                return;
            }
            this._tiles.set(iIndexOf, tileGridCell.m6507copyoflJ1k(tileGridCell.tile, tileGridCell.row, z ? 1 : this.largeTilesSpan, tileGridCell.span, tileGridCell.column));
            int row = ((GridCell) this._tiles.get(iIndexOf)).getRow();
            SnapshotStateList snapshotStateList = this._tiles;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : snapshotStateList) {
                if (((GridCell) obj).getRow() < row) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list = (List) pair.component1();
            List list2 = (List) pair.component2();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof TileGridCell) {
                    arrayList3.add(obj2);
                }
            }
            List<GridCell> gridCells = TileGridCellKt.toGridCells(arrayList3, this.columns, row);
            this._tiles.clear();
            this._tiles.addAll(list);
            this._tiles.addAll(gridCells);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    public final int targetIndexForPlacement(PlacementEvent placementEvent) {
        TileGridCell next;
        List<TileSpec> listTileSpecs = tileSpecs();
        if (placementEvent instanceof PlacementEvent.PlaceToTileSpec) {
            return listTileSpecs.indexOf(((PlacementEvent.PlaceToTileSpec) placementEvent).getTargetSpec());
        }
        if (!(placementEvent instanceof PlacementEvent.PlaceToIndex)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        PlacementEvent.PlaceToIndex placeToIndex = (PlacementEvent.PlaceToIndex) placementEvent;
        if (placeToIndex.getTargetIndex() >= this._tiles.getSize()) {
            return listTileSpecs.size();
        }
        if (placeToIndex.getTargetIndex() <= 0) {
            return 0;
        }
        Iterator it = this._tiles.subList(placeToIndex.getTargetIndex(), this._tiles.getSize()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            if (((GridCell) next) instanceof TileGridCell) {
                break;
            }
        }
        TileGridCell tileGridCell = next instanceof TileGridCell ? next : null;
        if (tileGridCell == null) {
            return listTileSpecs.size();
        }
        int iIndexOf = listTileSpecs.indexOf(tileGridCell.getTile().getTileSpec());
        return listTileSpecs.indexOf(placeToIndex.getMovingSpec()) < iIndexOf ? iIndexOf - 1 : iIndexOf;
    }

    public final List<TileSpec> tileSpecs() {
        SnapshotStateList snapshotStateList = this._tiles;
        ArrayList arrayList = new ArrayList();
        for (Object obj : snapshotStateList) {
            if (obj instanceof TileGridCell) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((TileGridCell) obj2).getTile().getTileSpec());
        }
        return arrayList2;
    }

    public final List toGridCells(List list, Set set) {
        List<EditTileViewModel> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (EditTileViewModel editTileViewModel : list2) {
            arrayList.add(new SizedTileImpl(editTileViewModel, set.contains(editTileViewModel.getTileSpec()) ? this.largeTilesSpan : 1));
        }
        return TileGridCellKt.toGridCells(arrayList, this.columns, 0);
    }

    public final void updateTiles(List<EditTileViewModel> list, Set<? extends TileSpec> set) {
        this.largeTilesSpecs = set;
        List gridCells = toGridCells(list, set);
        SnapshotStateList snapshotStateList = this._tiles;
        snapshotStateList.clear();
        snapshotStateList.addAll(gridCells);
    }
}
