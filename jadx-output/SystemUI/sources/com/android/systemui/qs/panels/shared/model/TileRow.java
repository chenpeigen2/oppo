package com.android.systemui.qs.panels.shared.model;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileRow {
    private final List<SizedTile> _tiles = new ArrayList();
    public int availableColumns;
    public final int columns;

    public TileRow(int i) {
        this.columns = i;
        this.availableColumns = i;
    }

    public final void clear() {
        this._tiles.clear();
        this.availableColumns = this.columns;
    }

    public final SizedTile findLastIconTile() {
        SizedTile sizedTilePrevious;
        List<SizedTile> list = this._tiles;
        ListIterator<SizedTile> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                sizedTilePrevious = null;
                break;
            }
            sizedTilePrevious = listIterator.previous();
            if (sizedTilePrevious.getWidth() == 1) {
                break;
            }
        }
        return sizedTilePrevious;
    }

    public final List<SizedTile> getTiles() {
        return CollectionsKt___CollectionsKt.toList(this._tiles);
    }

    public final boolean maybeAddTile(SizedTile sizedTile) {
        if (this.availableColumns - sizedTile.getWidth() < 0) {
            return false;
        }
        this._tiles.add(sizedTile);
        this.availableColumns -= sizedTile.getWidth();
        return true;
    }

    public final void removeTile(SizedTile sizedTile) {
        this._tiles.remove(sizedTile);
        this.availableColumns = sizedTile.getWidth() + this.availableColumns;
    }
}
