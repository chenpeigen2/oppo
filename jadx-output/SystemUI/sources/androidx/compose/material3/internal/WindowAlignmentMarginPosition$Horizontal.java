package androidx.compose.material3.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAlignmentMarginPosition$Horizontal implements MenuPosition.Horizontal {
    private final Alignment.Horizontal alignment;
    public final int margin;

    public WindowAlignmentMarginPosition$Horizontal(Alignment.Horizontal horizontal, int i) {
        this.alignment = horizontal;
        this.margin = i;
    }

    public final WindowAlignmentMarginPosition$Horizontal copy(Alignment.Horizontal horizontal, int i) {
        return new WindowAlignmentMarginPosition$Horizontal(horizontal, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowAlignmentMarginPosition$Horizontal)) {
            return false;
        }
        WindowAlignmentMarginPosition$Horizontal windowAlignmentMarginPosition$Horizontal = (WindowAlignmentMarginPosition$Horizontal) obj;
        return Intrinsics.areEqual(this.alignment, windowAlignmentMarginPosition$Horizontal.alignment) && this.margin == windowAlignmentMarginPosition$Horizontal.margin;
    }

    public final int hashCode() {
        return Integer.hashCode(this.margin) + (this.alignment.hashCode() * 31);
    }

    @Override // androidx.compose.material3.internal.MenuPosition.Horizontal
    /* renamed from: position-95KtPRI */
    public int mo1907position95KtPRI(IntRect intRect, long j, int i, LayoutDirection layoutDirection) {
        int i2 = (int) (j >> 32);
        int i3 = this.margin;
        return i >= i2 - (i3 * 2) ? Alignment.Companion.getCenterHorizontally().align(i, i2, layoutDirection) : RangesKt___RangesKt.coerceIn(this.alignment.align(i, i2, layoutDirection), i3, (i2 - i3) - i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(alignment=");
        sb.append(this.alignment);
        sb.append(", margin=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.margin, ')');
    }
}
