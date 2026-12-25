package com.android.systemui.shade;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeExpansionChangeEvent {
    public final boolean expanded;
    public final float fraction;
    public final boolean tracking;

    public ShadeExpansionChangeEvent(float f, boolean z, boolean z2) {
        this.fraction = f;
        this.expanded = z;
        this.tracking = z2;
    }

    public final ShadeExpansionChangeEvent copy(float f, boolean z, boolean z2) {
        return new ShadeExpansionChangeEvent(f, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeExpansionChangeEvent)) {
            return false;
        }
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = (ShadeExpansionChangeEvent) obj;
        return Float.compare(this.fraction, shadeExpansionChangeEvent.fraction) == 0 && this.expanded == shadeExpansionChangeEvent.expanded && this.tracking == shadeExpansionChangeEvent.tracking;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final boolean getTracking() {
        return this.tracking;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.tracking) + ChangeSize$$ExternalSyntheticOutline0.m(Float.hashCode(this.fraction) * 31, 31, this.expanded);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShadeExpansionChangeEvent(fraction=");
        sb.append(this.fraction);
        sb.append(", expanded=");
        sb.append(this.expanded);
        sb.append(", tracking=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.tracking);
    }
}
