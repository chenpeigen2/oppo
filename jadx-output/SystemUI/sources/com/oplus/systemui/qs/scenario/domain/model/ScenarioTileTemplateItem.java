package com.oplus.systemui.qs.scenario.domain.model;

import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileTemplateItem {
    private final ScenarioTileSpanSize size;
    private final QsDetailTile tile;
    public final long uniqueId;

    public ScenarioTileTemplateItem(long j, ScenarioTileSpanSize scenarioTileSpanSize, QsDetailTile qsDetailTile) {
        this.uniqueId = j;
        this.size = scenarioTileSpanSize;
        this.tile = qsDetailTile;
    }

    public final ScenarioTileSpanSize component2() {
        return this.size;
    }

    public final QsDetailTile component3() {
        return this.tile;
    }

    public final ScenarioTileTemplateItem copy(long j, ScenarioTileSpanSize scenarioTileSpanSize, QsDetailTile qsDetailTile) {
        return new ScenarioTileTemplateItem(j, scenarioTileSpanSize, qsDetailTile);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileTemplateItem)) {
            return false;
        }
        ScenarioTileTemplateItem scenarioTileTemplateItem = (ScenarioTileTemplateItem) obj;
        return this.uniqueId == scenarioTileTemplateItem.uniqueId && Intrinsics.areEqual(this.size, scenarioTileTemplateItem.size) && Intrinsics.areEqual(this.tile, scenarioTileTemplateItem.tile);
    }

    public final ScenarioTileSpanSize getSize() {
        return this.size;
    }

    public final QsDetailTile getTile() {
        return this.tile;
    }

    public final long getUniqueId() {
        return this.uniqueId;
    }

    public final int hashCode() {
        return this.tile.hashCode() + ((this.size.hashCode() + (Long.hashCode(this.uniqueId) * 31)) * 31);
    }

    public String toString() {
        return "ScenarioTileTemplateItem(uniqueId=" + this.uniqueId + ", size=" + this.size + ", tile=" + this.tile + ")";
    }
}
