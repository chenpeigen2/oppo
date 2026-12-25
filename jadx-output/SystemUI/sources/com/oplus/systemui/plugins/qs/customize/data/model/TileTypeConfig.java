package com.oplus.systemui.plugins.qs.customize.data.model;

import com.oplus.systemui.plugins.qs.customize.data.SepTileType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileTypeConfig {
    private final List<TilePreviewsData> tileList;
    private final SepTileType tileType;

    public TileTypeConfig(SepTileType sepTileType, List<TilePreviewsData> list) {
        this.tileType = sepTileType;
        this.tileList = list;
    }

    public final SepTileType component1() {
        return this.tileType;
    }

    public final List<TilePreviewsData> component2() {
        return this.tileList;
    }

    public final TileTypeConfig copy(SepTileType sepTileType, List<TilePreviewsData> list) {
        return new TileTypeConfig(sepTileType, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileTypeConfig)) {
            return false;
        }
        TileTypeConfig tileTypeConfig = (TileTypeConfig) obj;
        return this.tileType == tileTypeConfig.tileType && Intrinsics.areEqual(this.tileList, tileTypeConfig.tileList);
    }

    public final List<TilePreviewsData> getTileList() {
        return this.tileList;
    }

    public final SepTileType getTileType() {
        return this.tileType;
    }

    public final int hashCode() {
        return this.tileList.hashCode() + (this.tileType.hashCode() * 31);
    }

    public String toString() {
        return "TileTypeConfig(tileType=" + this.tileType + ", tileList=" + this.tileList + ")";
    }
}
