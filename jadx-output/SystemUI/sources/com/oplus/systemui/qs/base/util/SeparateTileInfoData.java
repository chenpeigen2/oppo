package com.oplus.systemui.qs.base.util;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeparateTileInfoData {
    private String qsTilesCount;
    public int qsTilesDotsCount;
    private String qsTilesSpec;

    public SeparateTileInfoData(String str, int i, String str2) {
        this.qsTilesCount = str;
        this.qsTilesDotsCount = i;
        this.qsTilesSpec = str2;
    }

    public final String component1() {
        return this.qsTilesCount;
    }

    public final String component3() {
        return this.qsTilesSpec;
    }

    public final SeparateTileInfoData copy(String str, int i, String str2) {
        return new SeparateTileInfoData(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeparateTileInfoData)) {
            return false;
        }
        SeparateTileInfoData separateTileInfoData = (SeparateTileInfoData) obj;
        return Intrinsics.areEqual(this.qsTilesCount, separateTileInfoData.qsTilesCount) && this.qsTilesDotsCount == separateTileInfoData.qsTilesDotsCount && Intrinsics.areEqual(this.qsTilesSpec, separateTileInfoData.qsTilesSpec);
    }

    public final String getQsTilesCount() {
        return this.qsTilesCount;
    }

    public final int getQsTilesDotsCount() {
        return this.qsTilesDotsCount;
    }

    public final String getQsTilesSpec() {
        return this.qsTilesSpec;
    }

    public final int hashCode() {
        return this.qsTilesSpec.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.qsTilesDotsCount, this.qsTilesCount.hashCode() * 31, 31);
    }

    public final void setQsTilesCount(String str) {
        this.qsTilesCount = str;
    }

    public final void setQsTilesDotsCount(int i) {
        this.qsTilesDotsCount = i;
    }

    public final void setQsTilesSpec(String str) {
        this.qsTilesSpec = str;
    }

    public String toString() {
        String str = this.qsTilesCount;
        int i = this.qsTilesDotsCount;
        return DebugInfo$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "SeparateTileInfoData(qsTilesCount=", str, ", qsTilesDotsCount=", ", qsTilesSpec="), this.qsTilesSpec, ")");
    }
}
