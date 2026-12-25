package com.android.systemui.qs.panels.ui.model;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SpacerGridCell implements GridCell {
    public final int row;
    public final long span;

    public SpacerGridCell(int i, long j) {
        this.row = i;
        this.span = j;
    }

    /* renamed from: copy-VhqvfIQ, reason: not valid java name */
    public final SpacerGridCell m6505copyVhqvfIQ(int i, long j) {
        return new SpacerGridCell(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpacerGridCell) {
            SpacerGridCell spacerGridCell = (SpacerGridCell) obj;
            return this.row == spacerGridCell.row && this.span == spacerGridCell.span;
        }
        return false;
    }

    @Override // com.android.systemui.qs.panels.ui.model.GridCell
    public int getRow() {
        return this.row;
    }

    @Override // com.android.systemui.qs.panels.ui.model.GridCell
    /* renamed from: getSpan-hRN5aJ8 */
    public long mo6504getSpanhRN5aJ8() {
        return this.span;
    }

    public final int hashCode() {
        return Long.hashCode(this.span) + (Integer.hashCode(this.row) * 31);
    }

    public String toString() {
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.row, "SpacerGridCell(row=", ", span=", GridItemSpan.m558toStringimpl(this.span), ")");
    }
}
