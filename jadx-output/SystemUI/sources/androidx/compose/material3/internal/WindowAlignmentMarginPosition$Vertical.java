package androidx.compose.material3.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAlignmentMarginPosition$Vertical implements MenuPosition.Vertical {
    private final Alignment.Vertical alignment;
    public final int margin;

    public WindowAlignmentMarginPosition$Vertical(Alignment.Vertical vertical, int i) {
        this.alignment = vertical;
        this.margin = i;
    }

    public final WindowAlignmentMarginPosition$Vertical copy(Alignment.Vertical vertical, int i) {
        return new WindowAlignmentMarginPosition$Vertical(vertical, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowAlignmentMarginPosition$Vertical)) {
            return false;
        }
        WindowAlignmentMarginPosition$Vertical windowAlignmentMarginPosition$Vertical = (WindowAlignmentMarginPosition$Vertical) obj;
        return Intrinsics.areEqual(this.alignment, windowAlignmentMarginPosition$Vertical.alignment) && this.margin == windowAlignmentMarginPosition$Vertical.margin;
    }

    public final int hashCode() {
        return Integer.hashCode(this.margin) + (this.alignment.hashCode() * 31);
    }

    @Override // androidx.compose.material3.internal.MenuPosition.Vertical
    /* renamed from: position-JVtK1S4 */
    public int mo1908positionJVtK1S4(IntRect intRect, long j, int i) {
        int i2 = (int) (j & 4294967295L);
        int i3 = this.margin;
        return i >= i2 - (i3 * 2) ? Alignment.Companion.getCenterVertically().align(i, i2) : RangesKt___RangesKt.coerceIn(this.alignment.align(i, i2), i3, (i2 - i3) - i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Vertical(alignment=");
        sb.append(this.alignment);
        sb.append(", margin=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.margin, ')');
    }
}
