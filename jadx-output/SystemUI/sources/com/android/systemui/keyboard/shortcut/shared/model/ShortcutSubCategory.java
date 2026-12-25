package com.android.systemui.keyboard.shortcut.shared.model;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutSubCategory {
    public final boolean containsCustomShortcuts;
    private final String label;
    private final List<Shortcut> shortcuts;

    public ShortcutSubCategory(String str, List<Shortcut> list) {
        this.label = str;
        this.shortcuts = list;
        List<Shortcut> list2 = list;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Shortcut) it.next()).getContainsCustomShortcutCommands()) {
                    z = true;
                    break;
                }
            }
        }
        this.containsCustomShortcuts = z;
    }

    public final String component1() {
        return this.label;
    }

    public final List<Shortcut> component2() {
        return this.shortcuts;
    }

    public final ShortcutSubCategory copy(String str, List<Shortcut> list) {
        return new ShortcutSubCategory(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutSubCategory)) {
            return false;
        }
        ShortcutSubCategory shortcutSubCategory = (ShortcutSubCategory) obj;
        return Intrinsics.areEqual(this.label, shortcutSubCategory.label) && Intrinsics.areEqual(this.shortcuts, shortcutSubCategory.shortcuts);
    }

    public final boolean getContainsCustomShortcuts() {
        return this.containsCustomShortcuts;
    }

    public final String getLabel() {
        return this.label;
    }

    public final List<Shortcut> getShortcuts() {
        return this.shortcuts;
    }

    public final int hashCode() {
        return this.shortcuts.hashCode() + (this.label.hashCode() * 31);
    }

    public String toString() {
        return "ShortcutSubCategory(label=" + this.label + ", shortcuts=" + this.shortcuts + ")";
    }
}
