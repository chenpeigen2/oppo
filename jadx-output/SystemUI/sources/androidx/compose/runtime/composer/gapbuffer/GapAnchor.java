package androidx.compose.runtime.composer.gapbuffer;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Anchor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GapAnchor implements Anchor {
    public int location;

    public GapAnchor(int i) {
        this.location = i;
    }

    public final int getLocation$runtime() {
        return this.location;
    }

    @Override // androidx.compose.runtime.Anchor
    public boolean getValid() {
        return this.location != Integer.MIN_VALUE;
    }

    public final void setLocation$runtime(int i) {
        this.location = i;
    }

    public final int toIndexFor(SlotTable slotTable) {
        return slotTable.anchorIndex(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.location, " }", sb);
    }

    public final int toIndexFor(SlotWriter slotWriter) {
        return slotWriter.anchorIndex(this);
    }
}
