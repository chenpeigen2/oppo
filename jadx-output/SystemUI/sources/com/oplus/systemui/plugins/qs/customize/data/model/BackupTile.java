package com.oplus.systemui.plugins.qs.customize.data.model;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackupTile {
    public final int colSpan;
    public final int pageIndex;
    public final int rowSpan;
    private final String spec;
    public final int startCol;
    public final int startRow;

    public BackupTile(String str, int i, int i2, int i3, int i4, int i5) {
        this.spec = str;
        this.pageIndex = i;
        this.startCol = i2;
        this.startRow = i3;
        this.colSpan = i4;
        this.rowSpan = i5;
    }

    public final String component1() {
        return this.spec;
    }

    public final BackupTile copy(String str, int i, int i2, int i3, int i4, int i5) {
        return new BackupTile(str, i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackupTile)) {
            return false;
        }
        BackupTile backupTile = (BackupTile) obj;
        return Intrinsics.areEqual(this.spec, backupTile.spec) && this.pageIndex == backupTile.pageIndex && this.startCol == backupTile.startCol && this.startRow == backupTile.startRow && this.colSpan == backupTile.colSpan && this.rowSpan == backupTile.rowSpan;
    }

    public final int getColSpan() {
        return this.colSpan;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public final String getSpec() {
        return this.spec;
    }

    public final int getStartCol() {
        return this.startCol;
    }

    public final int getStartRow() {
        return this.startRow;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rowSpan) + MonoSpline$$ExternalSyntheticOutline0.m(this.colSpan, MonoSpline$$ExternalSyntheticOutline0.m(this.startRow, MonoSpline$$ExternalSyntheticOutline0.m(this.startCol, MonoSpline$$ExternalSyntheticOutline0.m(this.pageIndex, this.spec.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.pageIndex, "BackupTile(spec=", this.spec, ", pageIndex=", ", startCol=");
        RectList$$ExternalSyntheticOutline0.m(this.startCol, this.startRow, ", startRow=", ", colSpan=", sbM4621m);
        return TimerSpan$$ExternalSyntheticOutline0.m(this.colSpan, this.rowSpan, ", rowSpan=", ")", sbM4621m);
    }
}
