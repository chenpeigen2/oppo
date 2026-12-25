package com.oplus.systemui.qs.scenario.domain.model;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileRenderItem {
    private final List<ScenarioTileSectionColumn> columns;
    public final int rowSpan;
    public final long uniqueId;

    public ScenarioTileRenderItem(long j, int i, List<ScenarioTileSectionColumn> list) {
        this.uniqueId = j;
        this.rowSpan = i;
        this.columns = list;
    }

    public final List<ScenarioTileSectionColumn> component3() {
        return this.columns;
    }

    public final ScenarioTileRenderItem copy(long j, int i, List<ScenarioTileSectionColumn> list) {
        return new ScenarioTileRenderItem(j, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileRenderItem)) {
            return false;
        }
        ScenarioTileRenderItem scenarioTileRenderItem = (ScenarioTileRenderItem) obj;
        return this.uniqueId == scenarioTileRenderItem.uniqueId && this.rowSpan == scenarioTileRenderItem.rowSpan && Intrinsics.areEqual(this.columns, scenarioTileRenderItem.columns);
    }

    public final List<ScenarioTileSectionColumn> getColumns() {
        return this.columns;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public final long getUniqueId() {
        return this.uniqueId;
    }

    public final int hashCode() {
        return this.columns.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.rowSpan, Long.hashCode(this.uniqueId) * 31, 31);
    }

    public String toString() {
        return "ScenarioTileRenderItem(uniqueId=" + this.uniqueId + ", rowSpan=" + this.rowSpan + ", columns=" + this.columns + ")";
    }
}
