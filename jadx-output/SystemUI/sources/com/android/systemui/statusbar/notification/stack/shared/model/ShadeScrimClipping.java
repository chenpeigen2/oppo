package com.android.systemui.statusbar.notification.stack.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadeScrimClipping {
    private final ShadeScrimBounds bounds;
    private final ShadeScrimRounding rounding;

    public ShadeScrimClipping(ShadeScrimBounds shadeScrimBounds, ShadeScrimRounding shadeScrimRounding) {
        this.bounds = shadeScrimBounds;
        this.rounding = shadeScrimRounding;
    }

    public final ShadeScrimBounds component1() {
        return this.bounds;
    }

    public final ShadeScrimRounding component2() {
        return this.rounding;
    }

    public final ShadeScrimClipping copy(ShadeScrimBounds shadeScrimBounds, ShadeScrimRounding shadeScrimRounding) {
        return new ShadeScrimClipping(shadeScrimBounds, shadeScrimRounding);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeScrimClipping)) {
            return false;
        }
        ShadeScrimClipping shadeScrimClipping = (ShadeScrimClipping) obj;
        return Intrinsics.areEqual(this.bounds, shadeScrimClipping.bounds) && Intrinsics.areEqual(this.rounding, shadeScrimClipping.rounding);
    }

    public final ShadeScrimBounds getBounds() {
        return this.bounds;
    }

    public final ShadeScrimRounding getRounding() {
        return this.rounding;
    }

    public final int hashCode() {
        return this.rounding.hashCode() + (this.bounds.hashCode() * 31);
    }

    public String toString() {
        return "ShadeScrimClipping(bounds=" + this.bounds + ", rounding=" + this.rounding + ")";
    }
}
