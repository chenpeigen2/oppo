package com.oplus.systemui.qs.scenario.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileSectionColumn {
    public final int colSpan;
    private final List<ScenarioTileTemplateItem> items;

    public ScenarioTileSectionColumn(int i, List<ScenarioTileTemplateItem> list) {
        this.colSpan = i;
        this.items = list;
    }

    public final List<ScenarioTileTemplateItem> component2() {
        return this.items;
    }

    public final ScenarioTileSectionColumn copy(int i, List<ScenarioTileTemplateItem> list) {
        return new ScenarioTileSectionColumn(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileSectionColumn)) {
            return false;
        }
        ScenarioTileSectionColumn scenarioTileSectionColumn = (ScenarioTileSectionColumn) obj;
        return this.colSpan == scenarioTileSectionColumn.colSpan && Intrinsics.areEqual(this.items, scenarioTileSectionColumn.items);
    }

    public final int getColSpan() {
        return this.colSpan;
    }

    public final List<ScenarioTileTemplateItem> getItems() {
        return this.items;
    }

    public final int hashCode() {
        return this.items.hashCode() + (Integer.hashCode(this.colSpan) * 31);
    }

    public String toString() {
        return "ScenarioTileSectionColumn(colSpan=" + this.colSpan + ", items=" + this.items + ")";
    }
}
