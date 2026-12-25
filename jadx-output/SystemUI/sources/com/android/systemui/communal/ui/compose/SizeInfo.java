package com.android.systemui.communal.ui.compose;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SizeInfo {
    public final long cellSize;
    private final PaddingValues contentPadding;
    public final long gridSize;
    public final float maxHeight;
    public final float verticalArrangement;

    public SizeInfo(long j, float f, long j2, PaddingValues paddingValues, float f2) {
        this.cellSize = j;
        this.verticalArrangement = f;
        this.gridSize = j2;
        this.contentPadding = paddingValues;
        this.maxHeight = f2;
    }

    public final PaddingValues component4() {
        return this.contentPadding;
    }

    /* renamed from: copy-MQL6aag, reason: not valid java name */
    public final SizeInfo m5659copyMQL6aag(long j, float f, long j2, PaddingValues paddingValues, float f2) {
        return new SizeInfo(j, f, j2, paddingValues, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SizeInfo) {
            SizeInfo sizeInfo = (SizeInfo) obj;
            if (this.cellSize == sizeInfo.cellSize && Dp.m4515equalsimpl0(this.verticalArrangement, sizeInfo.verticalArrangement) && IntSize.m4575equalsimpl0(this.gridSize, sizeInfo.gridSize) && Intrinsics.areEqual(this.contentPadding, sizeInfo.contentPadding) && Dp.m4515equalsimpl0(this.maxHeight, sizeInfo.maxHeight)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: getAvailableHeight-D9Ej5fM, reason: not valid java name */
    public final float m5660getAvailableHeightD9Ej5fM() {
        return Dp.m4514constructorimpl(Dp.m4514constructorimpl(this.maxHeight - this.contentPadding.mo428calculateBottomPaddingD9Ej5fM()) - this.contentPadding.mo431calculateTopPaddingD9Ej5fM());
    }

    /* renamed from: getCellSize-MYxV2XQ, reason: not valid java name */
    public final long m5661getCellSizeMYxV2XQ() {
        return this.cellSize;
    }

    public final PaddingValues getContentPadding() {
        return this.contentPadding;
    }

    /* renamed from: getGridSize-YbymL2g, reason: not valid java name */
    public final long m5662getGridSizeYbymL2g() {
        return this.gridSize;
    }

    /* renamed from: getVerticalArrangement-D9Ej5fM, reason: not valid java name */
    public final float m5663getVerticalArrangementD9Ej5fM() {
        return this.verticalArrangement;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.cellSize) * 31;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.maxHeight) + ((this.contentPadding.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.verticalArrangement, iHashCode, 31), 31, this.gridSize)) * 31);
    }

    public String toString() {
        String strM4544toStringimpl = DpSize.m4544toStringimpl(this.cellSize);
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.verticalArrangement);
        String strM4576toStringimpl = IntSize.m4576toStringimpl(this.gridSize);
        PaddingValues paddingValues = this.contentPadding;
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.maxHeight);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SizeInfo(cellSize=", strM4544toStringimpl, ", verticalArrangement=", strM4516toStringimpl, ", gridSize=");
        sbM.append(strM4576toStringimpl);
        sbM.append(", contentPadding=");
        sbM.append(paddingValues);
        sbM.append(", maxHeight=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl2, ")");
    }
}
