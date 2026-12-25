package com.android.systemui.qs.panels.ui.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.shared.model.CategoryAndName;
import com.android.systemui.qs.shared.model.TileCategory;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileGridCell implements GridCell, SizedTile, CategoryAndName {
    public final int column;
    private final String key;
    public final int row;
    public final long span;
    private final EditTileViewModel tile;
    public final int width;

    public TileGridCell(EditTileViewModel editTileViewModel, int i, int i2, long j, int i3) {
        this.tile = editTileViewModel;
        this.row = i;
        this.width = i2;
        this.span = j;
        this.column = i3;
        this.key = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(getRow(), getTile().getTileSpec().getSpec(), "-");
    }

    public final EditTileViewModel component1() {
        return this.tile;
    }

    /* renamed from: copy-oflJ-1k, reason: not valid java name */
    public final TileGridCell m6507copyoflJ1k(EditTileViewModel editTileViewModel, int i, int i2, long j, int i3) {
        return new TileGridCell(editTileViewModel, i, i2, j, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TileGridCell) {
            TileGridCell tileGridCell = (TileGridCell) obj;
            if (Intrinsics.areEqual(this.tile, tileGridCell.tile) && this.row == tileGridCell.row && this.width == tileGridCell.width && this.span == tileGridCell.span && this.column == tileGridCell.column) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public TileCategory getCategory() {
        return this.tile.getCategory();
    }

    public final int getColumn() {
        return this.column;
    }

    public final String getKey() {
        return this.key;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public String getName() {
        return this.tile.getName();
    }

    @Override // com.android.systemui.qs.panels.ui.model.GridCell
    public int getRow() {
        return this.row;
    }

    @Override // com.android.systemui.qs.panels.ui.model.GridCell
    /* renamed from: getSpan-hRN5aJ8 */
    public long mo6504getSpanhRN5aJ8() {
        return this.span;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Integer.hashCode(this.column) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.width, MonoSpline$$ExternalSyntheticOutline0.m(this.row, this.tile.hashCode() * 31, 31), 31), 31, this.span);
    }

    public String toString() {
        EditTileViewModel editTileViewModel = this.tile;
        String strM558toStringimpl = GridItemSpan.m558toStringimpl(this.span);
        StringBuilder sb = new StringBuilder("TileGridCell(tile=");
        sb.append(editTileViewModel);
        sb.append(", row=");
        sb.append(this.row);
        sb.append(", width=");
        BluetoothUtils$$ExternalSyntheticOutline0.m(this.width, ", span=", strM558toStringimpl, ", column=", sb);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.column, ")", sb);
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public EditTileViewModel getTile() {
        return this.tile;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TileGridCell(SizedTile sizedTile, int i, int i2) {
        EditTileViewModel editTileViewModel = (EditTileViewModel) sizedTile.getTile();
        int width = sizedTile.getWidth();
        this(editTileViewModel, i, width, LazyGridSpanKt.GridItemSpan(width), i2);
    }
}
