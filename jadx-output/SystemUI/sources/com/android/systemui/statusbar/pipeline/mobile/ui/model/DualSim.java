package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DualSim implements Diffable {
    private final SignalIconModel.CellularTypeIconModel.Cellular primary;
    public final int primarySubId;
    private final SignalIconModel.CellularTypeIconModel.Cellular secondary;
    public final int secondarySubId;

    public DualSim(Pair<Integer, SignalIconModel.CellularTypeIconModel.Cellular> pair, Pair<Integer, SignalIconModel.CellularTypeIconModel.Cellular> pair2) {
        this(pair.getFirst().intValue(), pair2.getFirst().intValue(), pair.getSecond(), pair2.getSecond());
    }

    public final SignalIconModel.CellularTypeIconModel.Cellular component3() {
        return this.primary;
    }

    public final SignalIconModel.CellularTypeIconModel.Cellular component4() {
        return this.secondary;
    }

    public final DualSim copy(int i, int i2, SignalIconModel.CellularTypeIconModel.Cellular cellular, SignalIconModel.CellularTypeIconModel.Cellular cellular2) {
        return new DualSim(i, i2, cellular, cellular2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualSim)) {
            return false;
        }
        DualSim dualSim = (DualSim) obj;
        return this.primarySubId == dualSim.primarySubId && this.secondarySubId == dualSim.secondarySubId && Intrinsics.areEqual(this.primary, dualSim.primary) && Intrinsics.areEqual(this.secondary, dualSim.secondary);
    }

    public final SignalIconModel.CellularTypeIconModel.Cellular getPrimary() {
        return this.primary;
    }

    public final SignalIconModel.CellularTypeIconModel.Cellular getSecondary() {
        return this.secondary;
    }

    public final int hashCode() {
        return this.secondary.hashCode() + ((this.primary.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.secondarySubId, Integer.hashCode(this.primarySubId) * 31, 31)) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(DualSim dualSim, TableRowLogger tableRowLogger) {
        if (!Intrinsics.areEqual(dualSim, this)) {
            logFull(tableRowLogger);
            return;
        }
        int i = dualSim.primarySubId;
        int i2 = this.primarySubId;
        if (i2 != i) {
            tableRowLogger.logChange("primarySubId", i2);
        }
        int i3 = dualSim.secondarySubId;
        int i4 = this.secondarySubId;
        if (i4 != i3) {
            tableRowLogger.logChange("secondarySubId", i4);
        }
        this.primary.logDiffs((SignalIconModel) dualSim.primary, (TableRowLogger) new TableRowLoggerWithPrefix(tableRowLogger, "primary"));
        this.secondary.logDiffs((SignalIconModel) dualSim.secondary, (TableRowLogger) new TableRowLoggerWithPrefix(tableRowLogger, "secondary"));
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("primarySubId", this.primarySubId);
        tableRowLogger.logChange("secondarySubId", this.secondarySubId);
        this.primary.logFull(new TableRowLoggerWithPrefix(tableRowLogger, "primary"));
        this.secondary.logFull(new TableRowLoggerWithPrefix(tableRowLogger, "secondary"));
    }

    public String toString() {
        SignalIconModel.CellularTypeIconModel.Cellular cellular = this.primary;
        SignalIconModel.CellularTypeIconModel.Cellular cellular2 = this.secondary;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DualSim(primarySubId=", this.primarySubId, this.secondarySubId, ", secondarySubId=", ", primary=");
        sbM.append(cellular);
        sbM.append(", secondary=");
        sbM.append(cellular2);
        sbM.append(")");
        return sbM.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TableRowLoggerWithPrefix implements TableRowLogger {
        private final String prefix;
        private final TableRowLogger row;

        public TableRowLoggerWithPrefix(TableRowLogger tableRowLogger, String str) {
            this.row = tableRowLogger;
            this.prefix = str;
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, String str2) {
            this.row.logChange(this.prefix + "." + str, str2);
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, boolean z) {
            this.row.logChange(this.prefix + "." + str, z);
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, int i) {
            this.row.logChange(this.prefix + "." + str, i);
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public void logChange(String str, float f) {
            this.row.logChange(this.prefix + "." + str, f);
        }
    }

    public DualSim(int i, int i2, SignalIconModel.CellularTypeIconModel.Cellular cellular, SignalIconModel.CellularTypeIconModel.Cellular cellular2) {
        this.primarySubId = i;
        this.secondarySubId = i2;
        this.primary = cellular;
        this.secondary = cellular2;
    }
}
