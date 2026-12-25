package com.android.systemui.shade.shared.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ShadeMode implements Diffable {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Dual dual() {
            return Dual.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dual extends ShadeMode {
        public static final Dual INSTANCE = new Dual();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dual);
        }

        public final int hashCode() {
            return 1185394120;
        }

        @Override // com.android.systemui.shade.shared.model.ShadeMode, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Dual";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Single extends ShadeMode {
        public static final Single INSTANCE = new Single();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Single);
        }

        public final int hashCode() {
            return 1416156820;
        }

        @Override // com.android.systemui.shade.shared.model.ShadeMode, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Single";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Split extends ShadeMode {
        public static final Split INSTANCE = new Split();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Split);
        }

        public final int hashCode() {
            return -1893773490;
        }

        @Override // com.android.systemui.shade.shared.model.ShadeMode, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Split";
        }
    }

    public static final Dual dual() {
        return Companion.dual();
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(ShadeMode shadeMode, TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("shadeMode", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }
}
