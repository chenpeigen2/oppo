package androidx.compose.material3;

import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListItemElevation {
    public float draggedElevation;
    public float elevation;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListItemElevation)) {
            return false;
        }
        ListItemElevation listItemElevation = (ListItemElevation) obj;
        return Dp.m4515equalsimpl0(this.elevation, listItemElevation.elevation) && Dp.m4515equalsimpl0(this.draggedElevation, listItemElevation.draggedElevation);
    }

    /* renamed from: getDraggedElevation-D9Ej5fM, reason: not valid java name */
    public final float m1445getDraggedElevationD9Ej5fM() {
        return this.draggedElevation;
    }

    /* renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m1446getElevationD9Ej5fM() {
        return this.elevation;
    }

    public final int hashCode() {
        float f = this.elevation;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.draggedElevation) + (Float.hashCode(f) * 31);
    }
}
