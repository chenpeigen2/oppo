package com.android.systemui.statusbar.notification.row.shared;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class IconTint {
    private final BlendMode blendMode;
    private final ColorStateList tintList;

    public IconTint(ColorStateList colorStateList, BlendMode blendMode) {
        this.tintList = colorStateList;
        this.blendMode = blendMode;
    }

    public final ColorStateList component1() {
        return this.tintList;
    }

    public final BlendMode component2() {
        return this.blendMode;
    }

    public final IconTint copy(ColorStateList colorStateList, BlendMode blendMode) {
        return new IconTint(colorStateList, blendMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconTint)) {
            return false;
        }
        IconTint iconTint = (IconTint) obj;
        return Intrinsics.areEqual(this.tintList, iconTint.tintList) && this.blendMode == iconTint.blendMode;
    }

    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    public final ColorStateList getTintList() {
        return this.tintList;
    }

    public final int hashCode() {
        return this.blendMode.hashCode() + (this.tintList.hashCode() * 31);
    }

    public String toString() {
        return "IconTint(tintList=" + this.tintList + ", blendMode=" + this.blendMode + ")";
    }
}
