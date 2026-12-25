package com.oplus.systemui.plugins.qs.customize.data.model;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackupData {
    public final int gridCol;
    public final int gridRow;
    private final List<BackupTile> tileInfos;
    public final int version;

    public BackupData(int i, int i2, int i3, List<BackupTile> list) {
        this.version = i;
        this.gridCol = i2;
        this.gridRow = i3;
        this.tileInfos = list;
    }

    public final List<BackupTile> component4() {
        return this.tileInfos;
    }

    public final BackupData copy(int i, int i2, int i3, List<BackupTile> list) {
        return new BackupData(i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackupData)) {
            return false;
        }
        BackupData backupData = (BackupData) obj;
        return this.version == backupData.version && this.gridCol == backupData.gridCol && this.gridRow == backupData.gridRow && Intrinsics.areEqual(this.tileInfos, backupData.tileInfos);
    }

    public final int getGridCol() {
        return this.gridCol;
    }

    public final int getGridRow() {
        return this.gridRow;
    }

    public final List<BackupTile> getTileInfos() {
        return this.tileInfos;
    }

    public final int getVersion() {
        return this.version;
    }

    public final int hashCode() {
        return this.tileInfos.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.gridRow, MonoSpline$$ExternalSyntheticOutline0.m(this.gridCol, Integer.hashCode(this.version) * 31, 31), 31);
    }

    public final String toSimpleString() {
        return TimerSpan$$ExternalSyntheticOutline0.m(this.gridRow, this.tileInfos.size(), ", tileInfos=", ")", FloatList$$ExternalSyntheticOutline0.m("BackupData(version=", this.version, this.gridCol, ", gridCol=", ", gridRow="));
    }

    public String toString() {
        List<BackupTile> list = this.tileInfos;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("BackupData(version=", this.version, this.gridCol, ", gridCol=", ", gridRow=");
        sbM.append(this.gridRow);
        sbM.append(", tileInfos=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }
}
