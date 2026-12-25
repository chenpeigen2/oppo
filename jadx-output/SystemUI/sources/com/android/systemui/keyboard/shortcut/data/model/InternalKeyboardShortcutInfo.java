package com.android.systemui.keyboard.shortcut.data.model;

import android.graphics.drawable.Icon;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternalKeyboardShortcutInfo {
    public final char baseCharacter;
    private final Icon icon;
    public final boolean isCustomShortcut;
    public final int keycode;
    private final String label;
    public final int modifiers;

    public /* synthetic */ InternalKeyboardShortcutInfo(String str, int i, int i2, char c, Icon icon, int i3) {
        this((i3 & 1) != 0 ? "" : str, i, i2, (i3 & 8) != 0 ? (char) 0 : c, (i3 & 16) != 0 ? null : icon, (i3 & 32) == 0);
    }

    public final String component1() {
        return this.label;
    }

    public final Icon component5() {
        return this.icon;
    }

    public final InternalKeyboardShortcutInfo copy(String str, int i, int i2, char c, Icon icon, boolean z) {
        return new InternalKeyboardShortcutInfo(str, i, i2, c, icon, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalKeyboardShortcutInfo)) {
            return false;
        }
        InternalKeyboardShortcutInfo internalKeyboardShortcutInfo = (InternalKeyboardShortcutInfo) obj;
        return Intrinsics.areEqual(this.label, internalKeyboardShortcutInfo.label) && this.keycode == internalKeyboardShortcutInfo.keycode && this.modifiers == internalKeyboardShortcutInfo.modifiers && this.baseCharacter == internalKeyboardShortcutInfo.baseCharacter && Intrinsics.areEqual(this.icon, internalKeyboardShortcutInfo.icon) && this.isCustomShortcut == internalKeyboardShortcutInfo.isCustomShortcut;
    }

    public final char getBaseCharacter() {
        return this.baseCharacter;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final int getKeycode() {
        return this.keycode;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getModifiers() {
        return this.modifiers;
    }

    public final int hashCode() {
        int iHashCode = (Character.hashCode(this.baseCharacter) + MonoSpline$$ExternalSyntheticOutline0.m(this.modifiers, MonoSpline$$ExternalSyntheticOutline0.m(this.keycode, this.label.hashCode() * 31, 31), 31)) * 31;
        Icon icon = this.icon;
        return Boolean.hashCode(this.isCustomShortcut) + ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public String toString() {
        String str = this.label;
        Icon icon = this.icon;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.keycode, "InternalKeyboardShortcutInfo(label=", str, ", keycode=", ", modifiers=");
        sbM4621m.append(this.modifiers);
        sbM4621m.append(", baseCharacter=");
        sbM4621m.append(this.baseCharacter);
        sbM4621m.append(", icon=");
        sbM4621m.append(icon);
        sbM4621m.append(", isCustomShortcut=");
        sbM4621m.append(this.isCustomShortcut);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }

    public InternalKeyboardShortcutInfo(String str, int i, int i2, char c, Icon icon, boolean z) {
        this.label = str;
        this.keycode = i;
        this.modifiers = i2;
        this.baseCharacter = c;
        this.icon = icon;
        this.isCustomShortcut = z;
    }
}
