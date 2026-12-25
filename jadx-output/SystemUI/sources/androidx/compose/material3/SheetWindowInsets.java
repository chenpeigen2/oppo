package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SheetWindowInsets implements WindowInsets {
    private final SheetState state;

    public SheetWindowInsets(SheetState sheetState) {
        this.state = sheetState;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SheetWindowInsets) {
            return Intrinsics.areEqual(this.state, ((SheetWindowInsets) obj).state);
        }
        return false;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(Density density) {
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(Density density, LayoutDirection layoutDirection) {
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(Density density, LayoutDirection layoutDirection) {
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(Density density) {
        int i;
        float offset = this.state.getAnchoredDraggableState$material3().getOffset();
        if (!Float.isNaN(offset) && (i = (int) offset) >= 0) {
            return i;
        }
        return 0;
    }

    public final int hashCode() {
        return this.state.hashCode();
    }
}
