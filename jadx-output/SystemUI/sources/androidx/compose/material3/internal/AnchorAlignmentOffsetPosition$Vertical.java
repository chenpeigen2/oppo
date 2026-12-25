package androidx.compose.material3.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchorAlignmentOffsetPosition$Vertical implements MenuPosition.Vertical {
    private final Alignment.Vertical anchorAlignment;
    private final Alignment.Vertical menuAlignment;
    public final int offset;

    public AnchorAlignmentOffsetPosition$Vertical(Alignment.Vertical vertical, Alignment.Vertical vertical2, int i) {
        this.menuAlignment = vertical;
        this.anchorAlignment = vertical2;
        this.offset = i;
    }

    public final AnchorAlignmentOffsetPosition$Vertical copy(Alignment.Vertical vertical, Alignment.Vertical vertical2, int i) {
        return new AnchorAlignmentOffsetPosition$Vertical(vertical, vertical2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorAlignmentOffsetPosition$Vertical)) {
            return false;
        }
        AnchorAlignmentOffsetPosition$Vertical anchorAlignmentOffsetPosition$Vertical = (AnchorAlignmentOffsetPosition$Vertical) obj;
        return Intrinsics.areEqual(this.menuAlignment, anchorAlignmentOffsetPosition$Vertical.menuAlignment) && Intrinsics.areEqual(this.anchorAlignment, anchorAlignmentOffsetPosition$Vertical.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Vertical.offset;
    }

    public final int hashCode() {
        return Integer.hashCode(this.offset) + ((this.anchorAlignment.hashCode() + (this.menuAlignment.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.material3.internal.MenuPosition.Vertical
    /* renamed from: position-JVtK1S4, reason: not valid java name */
    public int mo1908positionJVtK1S4(IntRect intRect, long j, int i) {
        int iAlign = this.anchorAlignment.align(0, intRect.getHeight());
        return intRect.getTop() + iAlign + (-this.menuAlignment.align(0, i)) + this.offset;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.menuAlignment);
        sb.append(", anchorAlignment=");
        sb.append(this.anchorAlignment);
        sb.append(", offset=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
    }
}
