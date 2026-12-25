package com.android.systemui.controls.management;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DividerWrapper extends ElementWrapper {
    public boolean showDivider;
    public boolean showNone;

    public DividerWrapper(boolean z, boolean z2) {
        this.showNone = z;
        this.showDivider = z2;
    }

    public final DividerWrapper copy(boolean z, boolean z2) {
        return new DividerWrapper(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DividerWrapper)) {
            return false;
        }
        DividerWrapper dividerWrapper = (DividerWrapper) obj;
        return this.showNone == dividerWrapper.showNone && this.showDivider == dividerWrapper.showDivider;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final boolean getShowNone() {
        return this.showNone;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showDivider) + (Boolean.hashCode(this.showNone) * 31);
    }

    public final void setShowDivider(boolean z) {
        this.showDivider = z;
    }

    public final void setShowNone(boolean z) {
        this.showNone = z;
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("DividerWrapper(showNone=", ", showDivider=", ")", this.showNone, this.showDivider);
    }
}
