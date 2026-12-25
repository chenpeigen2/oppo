package com.android.systemui.screenshot.message;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LabeledIcon {
    private final Drawable badgedIcon;
    private final CharSequence label;

    public LabeledIcon(CharSequence charSequence, Drawable drawable) {
        this.label = charSequence;
        this.badgedIcon = drawable;
    }

    public final CharSequence component1() {
        return this.label;
    }

    public final Drawable component2() {
        return this.badgedIcon;
    }

    public final LabeledIcon copy(CharSequence charSequence, Drawable drawable) {
        return new LabeledIcon(charSequence, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabeledIcon)) {
            return false;
        }
        LabeledIcon labeledIcon = (LabeledIcon) obj;
        return Intrinsics.areEqual(this.label, labeledIcon.label) && Intrinsics.areEqual(this.badgedIcon, labeledIcon.badgedIcon);
    }

    public final Drawable getBadgedIcon() {
        return this.badgedIcon;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        Drawable drawable = this.badgedIcon;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        CharSequence charSequence = this.label;
        return "LabeledIcon(label=" + ((Object) charSequence) + ", badgedIcon=" + this.badgedIcon + ")";
    }
}
