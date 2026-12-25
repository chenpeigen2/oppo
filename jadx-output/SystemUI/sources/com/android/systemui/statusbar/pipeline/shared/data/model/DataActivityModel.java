package com.android.systemui.statusbar.pipeline.shared.data.model;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DataActivityModel implements Diffable {
    public final boolean hasActivityIn;
    public final boolean hasActivityOut;

    public DataActivityModel(boolean z, boolean z2) {
        this.hasActivityIn = z;
        this.hasActivityOut = z2;
    }

    public final DataActivityModel copy(boolean z, boolean z2) {
        return new DataActivityModel(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataActivityModel)) {
            return false;
        }
        DataActivityModel dataActivityModel = (DataActivityModel) obj;
        return this.hasActivityIn == dataActivityModel.hasActivityIn && this.hasActivityOut == dataActivityModel.hasActivityOut;
    }

    public final boolean getHasActivityIn() {
        return this.hasActivityIn;
    }

    public final boolean getHasActivityOut() {
        return this.hasActivityOut;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasActivityOut) + (Boolean.hashCode(this.hasActivityIn) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(DataActivityModel dataActivityModel, TableRowLogger tableRowLogger) {
        boolean z = dataActivityModel.hasActivityIn;
        boolean z2 = this.hasActivityIn;
        if (z != z2) {
            tableRowLogger.logChange("in", z2);
        }
        boolean z3 = dataActivityModel.hasActivityOut;
        boolean z4 = this.hasActivityOut;
        if (z3 != z4) {
            tableRowLogger.logChange("out", z4);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("in", this.hasActivityIn);
        tableRowLogger.logChange("out", this.hasActivityOut);
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("DataActivityModel(hasActivityIn=", ", hasActivityOut=", ")", this.hasActivityIn, this.hasActivityOut);
    }
}
