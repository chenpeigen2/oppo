package com.android.systemui.qs.panels.domain.model;

import com.android.systemui.qs.panels.shared.model.EditTileData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTilesModel {
    private final List<EditTileData> customTiles;
    private final List<EditTileData> stockTiles;

    public EditTilesModel(List<EditTileData> list, List<EditTileData> list2) {
        this.stockTiles = list;
        this.customTiles = list2;
    }

    public final List<EditTileData> component1() {
        return this.stockTiles;
    }

    public final List<EditTileData> component2() {
        return this.customTiles;
    }

    public final EditTilesModel copy(List<EditTileData> list, List<EditTileData> list2) {
        return new EditTilesModel(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTilesModel)) {
            return false;
        }
        EditTilesModel editTilesModel = (EditTilesModel) obj;
        return Intrinsics.areEqual(this.stockTiles, editTilesModel.stockTiles) && Intrinsics.areEqual(this.customTiles, editTilesModel.customTiles);
    }

    public final List<EditTileData> getCustomTiles() {
        return this.customTiles;
    }

    public final List<EditTileData> getStockTiles() {
        return this.stockTiles;
    }

    public final int hashCode() {
        return this.customTiles.hashCode() + (this.stockTiles.hashCode() * 31);
    }

    public String toString() {
        return "EditTilesModel(stockTiles=" + this.stockTiles + ", customTiles=" + this.customTiles + ")";
    }
}
