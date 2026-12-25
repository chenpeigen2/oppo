package com.android.systemui.keyboard.shortcut.shared.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCommand {
    public final boolean isCustom;
    private final List<ShortcutKey> keys;

    /* JADX WARN: Multi-variable type inference failed */
    public ShortcutCommand(List<? extends ShortcutKey> list, boolean z) {
        this.keys = list;
        this.isCustom = z;
    }

    public final List<ShortcutKey> component1() {
        return this.keys;
    }

    public final ShortcutCommand copy(List<? extends ShortcutKey> list, boolean z) {
        return new ShortcutCommand(list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutCommand)) {
            return false;
        }
        ShortcutCommand shortcutCommand = (ShortcutCommand) obj;
        return Intrinsics.areEqual(this.keys, shortcutCommand.keys) && this.isCustom == shortcutCommand.isCustom;
    }

    public final List<ShortcutKey> getKeys() {
        return this.keys;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isCustom) + (this.keys.hashCode() * 31);
    }

    public String toString() {
        return "ShortcutCommand(keys=" + this.keys + ", isCustom=" + this.isCustom + ")";
    }
}
