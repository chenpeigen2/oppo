package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutIcon {
    private final String packageName;
    public final int resourceId;

    public ShortcutIcon(String str, int i) {
        this.packageName = str;
        this.resourceId = i;
    }

    public final String component1() {
        return this.packageName;
    }

    public final ShortcutIcon copy(String str, int i) {
        return new ShortcutIcon(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutIcon)) {
            return false;
        }
        ShortcutIcon shortcutIcon = (ShortcutIcon) obj;
        return Intrinsics.areEqual(this.packageName, shortcutIcon.packageName) && this.resourceId == shortcutIcon.resourceId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getResourceId() {
        return this.resourceId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.resourceId) + (this.packageName.hashCode() * 31);
    }

    public String toString() {
        return ConstraintSet$$ExternalSyntheticOutline0.m(this.resourceId, "ShortcutIcon(packageName=", this.packageName, ", resourceId=", ")");
    }
}
