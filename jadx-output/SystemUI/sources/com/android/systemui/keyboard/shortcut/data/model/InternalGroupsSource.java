package com.android.systemui.keyboard.shortcut.data.model;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternalGroupsSource {
    private final List<InternalKeyboardShortcutGroup> groups;
    private final ShortcutCategoryType type;

    public InternalGroupsSource(List<InternalKeyboardShortcutGroup> list, ShortcutCategoryType shortcutCategoryType) {
        this.groups = list;
        this.type = shortcutCategoryType;
    }

    public final List<InternalKeyboardShortcutGroup> component1() {
        return this.groups;
    }

    public final ShortcutCategoryType component2() {
        return this.type;
    }

    public final InternalGroupsSource copy(List<InternalKeyboardShortcutGroup> list, ShortcutCategoryType shortcutCategoryType) {
        return new InternalGroupsSource(list, shortcutCategoryType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalGroupsSource)) {
            return false;
        }
        InternalGroupsSource internalGroupsSource = (InternalGroupsSource) obj;
        return Intrinsics.areEqual(this.groups, internalGroupsSource.groups) && Intrinsics.areEqual(this.type, internalGroupsSource.type);
    }

    public final List<InternalKeyboardShortcutGroup> getGroups() {
        return this.groups;
    }

    public final ShortcutCategoryType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.type.hashCode() + (this.groups.hashCode() * 31);
    }

    public String toString() {
        return "InternalGroupsSource(groups=" + this.groups + ", type=" + this.type + ")";
    }
}
