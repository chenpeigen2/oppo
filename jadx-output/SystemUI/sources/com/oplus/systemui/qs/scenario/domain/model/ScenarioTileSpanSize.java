package com.oplus.systemui.qs.scenario.domain.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileSpanSize {
    public final int colSpan;
    public final int rowSpan;
    public static final Companion Companion = new Companion();
    private static final ScenarioTileSpanSize ONE_X_ONE = new ScenarioTileSpanSize(1, 1);
    private static final ScenarioTileSpanSize TWO_X_ONE = new ScenarioTileSpanSize(2, 1);
    private static final ScenarioTileSpanSize TWO_X_TWO = new ScenarioTileSpanSize(2, 2);
    private static final ScenarioTileSpanSize FOUR_X_ONE = new ScenarioTileSpanSize(4, 1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScenarioTileSpanSize getFOUR_X_ONE() {
            return ScenarioTileSpanSize.FOUR_X_ONE;
        }

        public final ScenarioTileSpanSize getONE_X_ONE() {
            return ScenarioTileSpanSize.ONE_X_ONE;
        }

        public final ScenarioTileSpanSize getTWO_X_ONE() {
            return ScenarioTileSpanSize.TWO_X_ONE;
        }

        public final ScenarioTileSpanSize getTWO_X_TWO() {
            return ScenarioTileSpanSize.TWO_X_TWO;
        }
    }

    public ScenarioTileSpanSize(int i, int i2) {
        this.colSpan = i;
        this.rowSpan = i2;
    }

    public final ScenarioTileSpanSize copy(int i, int i2) {
        return new ScenarioTileSpanSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileSpanSize)) {
            return false;
        }
        ScenarioTileSpanSize scenarioTileSpanSize = (ScenarioTileSpanSize) obj;
        return this.colSpan == scenarioTileSpanSize.colSpan && this.rowSpan == scenarioTileSpanSize.rowSpan;
    }

    public final int getColSpan() {
        return this.colSpan;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rowSpan) + (Integer.hashCode(this.colSpan) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("ScenarioTileSpanSize(colSpan=", this.colSpan, this.rowSpan, ", rowSpan=", ")");
    }
}
