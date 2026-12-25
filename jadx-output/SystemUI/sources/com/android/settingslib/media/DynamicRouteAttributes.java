package com.android.settingslib.media;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DynamicRouteAttributes {
    public final boolean deselectable;
    public final boolean selectable;
    public final boolean selected;
    public final boolean transferable;

    public DynamicRouteAttributes(boolean z, boolean z2, boolean z3, boolean z4) {
        this.transferable = z;
        this.selected = z2;
        this.selectable = z3;
        this.deselectable = z4;
    }

    public final DynamicRouteAttributes copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new DynamicRouteAttributes(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicRouteAttributes)) {
            return false;
        }
        DynamicRouteAttributes dynamicRouteAttributes = (DynamicRouteAttributes) obj;
        return this.transferable == dynamicRouteAttributes.transferable && this.selected == dynamicRouteAttributes.selected && this.selectable == dynamicRouteAttributes.selectable && this.deselectable == dynamicRouteAttributes.deselectable;
    }

    public final boolean getDeselectable() {
        return this.deselectable;
    }

    public final boolean getSelectable() {
        return this.selectable;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final boolean getTransferable() {
        return this.transferable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.deselectable) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.transferable) * 31, 31, this.selected), 31, this.selectable);
    }

    public String toString() {
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", deselectable=", ")", TextFieldImplKt$$ExternalSyntheticOutline0.m("DynamicRouteAttributes(transferable=", ", selected=", ", selectable=", this.transferable, this.selected), this.selectable, this.deselectable);
    }
}
