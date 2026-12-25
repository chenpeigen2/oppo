package com.android.systemui.common.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TintedIcon {
    private final Icon icon;
    private final Integer tint;

    public TintedIcon(Icon icon, Integer num) {
        this.icon = icon;
        this.tint = num;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final Integer component2() {
        return this.tint;
    }

    public final TintedIcon copy(Icon icon, Integer num) {
        return new TintedIcon(icon, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TintedIcon)) {
            return false;
        }
        TintedIcon tintedIcon = (TintedIcon) obj;
        return Intrinsics.areEqual(this.icon, tintedIcon.icon) && Intrinsics.areEqual(this.tint, tintedIcon.tint);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Integer getTint() {
        return this.tint;
    }

    public final int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        Integer num = this.tint;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "TintedIcon(icon=" + this.icon + ", tint=" + this.tint + ")";
    }
}
