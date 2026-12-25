package androidx.compose.material3.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchorAlignmentOffsetPosition$Horizontal implements MenuPosition.Horizontal {
    private final Alignment.Horizontal anchorAlignment;
    private final Alignment.Horizontal menuAlignment;
    public final int offset;

    public AnchorAlignmentOffsetPosition$Horizontal(Alignment.Horizontal horizontal, Alignment.Horizontal horizontal2, int i) {
        this.menuAlignment = horizontal;
        this.anchorAlignment = horizontal2;
        this.offset = i;
    }

    public final AnchorAlignmentOffsetPosition$Horizontal copy(Alignment.Horizontal horizontal, Alignment.Horizontal horizontal2, int i) {
        return new AnchorAlignmentOffsetPosition$Horizontal(horizontal, horizontal2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorAlignmentOffsetPosition$Horizontal)) {
            return false;
        }
        AnchorAlignmentOffsetPosition$Horizontal anchorAlignmentOffsetPosition$Horizontal = (AnchorAlignmentOffsetPosition$Horizontal) obj;
        return Intrinsics.areEqual(this.menuAlignment, anchorAlignmentOffsetPosition$Horizontal.menuAlignment) && Intrinsics.areEqual(this.anchorAlignment, anchorAlignmentOffsetPosition$Horizontal.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Horizontal.offset;
    }

    public final int hashCode() {
        return Integer.hashCode(this.offset) + ((this.anchorAlignment.hashCode() + (this.menuAlignment.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.material3.internal.MenuPosition.Horizontal
    /* renamed from: position-95KtPRI, reason: not valid java name */
    public int mo1907position95KtPRI(IntRect intRect, long j, int i, LayoutDirection layoutDirection) {
        int iAlign = this.anchorAlignment.align(0, intRect.getWidth(), layoutDirection);
        int i2 = -this.menuAlignment.align(0, i, layoutDirection);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        int i3 = this.offset;
        if (layoutDirection != layoutDirection2) {
            i3 = -i3;
        }
        return intRect.getLeft() + iAlign + i2 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.menuAlignment);
        sb.append(", anchorAlignment=");
        sb.append(this.anchorAlignment);
        sb.append(", offset=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
    }
}
