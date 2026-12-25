package com.android.systemui.statusbar.pipeline.shared.ui.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.util.DumpUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VisibilityModel implements Diffable {
    public static final String COL_VIS = "vis";
    public static final Companion Companion = new Companion();
    public final boolean shouldAnimateChange;
    public final int visibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public VisibilityModel(int i, boolean z) {
        this.visibility = i;
        this.shouldAnimateChange = z;
    }

    public final VisibilityModel copy(int i, boolean z) {
        return new VisibilityModel(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibilityModel)) {
            return false;
        }
        VisibilityModel visibilityModel = (VisibilityModel) obj;
        return this.visibility == visibilityModel.visibility && this.shouldAnimateChange == visibilityModel.shouldAnimateChange;
    }

    public final boolean getShouldAnimateChange() {
        return this.shouldAnimateChange;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldAnimateChange) + (Integer.hashCode(this.visibility) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(VisibilityModel visibilityModel, TableRowLogger tableRowLogger) {
        int i = visibilityModel.visibility;
        int i2 = this.visibility;
        if (i2 != i) {
            tableRowLogger.logChange(COL_VIS, DumpUtilsKt.visibilityString(i2));
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange(COL_VIS, DumpUtilsKt.visibilityString(this.visibility));
    }

    public String toString() {
        return "VisibilityModel(visibility=" + this.visibility + ", shouldAnimateChange=" + this.shouldAnimateChange + ")";
    }
}
