package com.oplusos.systemui.qs.util;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileInfoData {
    public int qsTilesColumns;
    private String qsTilesCount;
    public int qsTilesDotsCount;
    public int qsTilesRows;
    private String qsTilesSpec;

    public TileInfoData(String str, int i, String str2, int i2, int i3) {
        this.qsTilesCount = str;
        this.qsTilesDotsCount = i;
        this.qsTilesSpec = str2;
        this.qsTilesRows = i2;
        this.qsTilesColumns = i3;
    }

    public final String component1() {
        return this.qsTilesCount;
    }

    public final String component3() {
        return this.qsTilesSpec;
    }

    public final TileInfoData copy(String str, int i, String str2, int i2, int i3) {
        return new TileInfoData(str, i, str2, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileInfoData)) {
            return false;
        }
        TileInfoData tileInfoData = (TileInfoData) obj;
        return Intrinsics.areEqual(this.qsTilesCount, tileInfoData.qsTilesCount) && this.qsTilesDotsCount == tileInfoData.qsTilesDotsCount && Intrinsics.areEqual(this.qsTilesSpec, tileInfoData.qsTilesSpec) && this.qsTilesRows == tileInfoData.qsTilesRows && this.qsTilesColumns == tileInfoData.qsTilesColumns;
    }

    public final int getQsTilesColumns() {
        return this.qsTilesColumns;
    }

    public final String getQsTilesCount() {
        return this.qsTilesCount;
    }

    public final int getQsTilesDotsCount() {
        return this.qsTilesDotsCount;
    }

    public final int getQsTilesRows() {
        return this.qsTilesRows;
    }

    public final String getQsTilesSpec() {
        return this.qsTilesSpec;
    }

    public final int hashCode() {
        return Integer.hashCode(this.qsTilesColumns) + MonoSpline$$ExternalSyntheticOutline0.m(this.qsTilesRows, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.qsTilesDotsCount, this.qsTilesCount.hashCode() * 31, 31), 31, this.qsTilesSpec), 31);
    }

    public final void setQsTilesColumns(int i) {
        this.qsTilesColumns = i;
    }

    public final void setQsTilesCount(String str) {
        this.qsTilesCount = str;
    }

    public final void setQsTilesDotsCount(int i) {
        this.qsTilesDotsCount = i;
    }

    public final void setQsTilesRows(int i) {
        this.qsTilesRows = i;
    }

    public final void setQsTilesSpec(String str) {
        this.qsTilesSpec = str;
    }

    public String toString() {
        String str = this.qsTilesCount;
        int i = this.qsTilesDotsCount;
        String str2 = this.qsTilesSpec;
        int i2 = this.qsTilesRows;
        int i3 = this.qsTilesColumns;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "TileInfoData(qsTilesCount=", str, ", qsTilesDotsCount=", ", qsTilesSpec=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i2, str2, ", qsTilesRows=", ", qsTilesColumns=", sbM4621m);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(i3, ")", sbM4621m);
    }
}
