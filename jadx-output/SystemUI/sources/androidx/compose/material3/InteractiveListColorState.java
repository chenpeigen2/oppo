package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InteractiveListColorState {
    public final boolean dragged;
    public final boolean enabled;
    public final boolean selected;

    public InteractiveListColorState(boolean z, boolean z2, boolean z3) {
        this.enabled = z;
        this.selected = z2;
        this.dragged = z3;
    }

    public final InteractiveListColorState copy(boolean z, boolean z2, boolean z3) {
        return new InteractiveListColorState(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractiveListColorState)) {
            return false;
        }
        InteractiveListColorState interactiveListColorState = (InteractiveListColorState) obj;
        return this.enabled == interactiveListColorState.enabled && this.selected == interactiveListColorState.selected && this.dragged == interactiveListColorState.dragged;
    }

    public final boolean getDragged() {
        return this.dragged;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.dragged) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.enabled) * 31, 31, this.selected);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InteractiveListColorState(enabled=");
        sb.append(this.enabled);
        sb.append(", selected=");
        sb.append(this.selected);
        sb.append(", dragged=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.dragged, ')');
    }
}
