package com.android.systemui.keyboard.shortcut.ui.model;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCategoryUi {
    public final boolean containsCustomShortcuts;
    private final IconSource iconSource;
    private final String label;
    private final List<ShortcutSubCategory> subCategories;
    private final ShortcutCategoryType type;

    public ShortcutCategoryUi(String str, IconSource iconSource, ShortcutCategoryType shortcutCategoryType, List<ShortcutSubCategory> list) {
        this.label = str;
        this.iconSource = iconSource;
        this.type = shortcutCategoryType;
        this.subCategories = list;
        List<ShortcutSubCategory> list2 = list;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ShortcutSubCategory) it.next()).getContainsCustomShortcuts()) {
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

    public final IconSource component2() {
        return this.iconSource;
    }

    public final ShortcutCategoryType component3() {
        return this.type;
    }

    public final List<ShortcutSubCategory> component4() {
        return this.subCategories;
    }

    public final ShortcutCategoryUi copy(String str, IconSource iconSource, ShortcutCategoryType shortcutCategoryType, List<ShortcutSubCategory> list) {
        return new ShortcutCategoryUi(str, iconSource, shortcutCategoryType, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutCategoryUi)) {
            return false;
        }
        ShortcutCategoryUi shortcutCategoryUi = (ShortcutCategoryUi) obj;
        return Intrinsics.areEqual(this.label, shortcutCategoryUi.label) && Intrinsics.areEqual(this.iconSource, shortcutCategoryUi.iconSource) && Intrinsics.areEqual(this.type, shortcutCategoryUi.type) && Intrinsics.areEqual(this.subCategories, shortcutCategoryUi.subCategories);
    }

    public final boolean getContainsCustomShortcuts() {
        return this.containsCustomShortcuts;
    }

    public final IconSource getIconSource() {
        return this.iconSource;
    }

    public final String getLabel() {
        return this.label;
    }

    public final List<ShortcutSubCategory> getSubCategories() {
        return this.subCategories;
    }

    public final ShortcutCategoryType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.subCategories.hashCode() + ((this.type.hashCode() + ((this.iconSource.hashCode() + (this.label.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ShortcutCategoryUi(label=" + this.label + ", iconSource=" + this.iconSource + ", type=" + this.type + ", subCategories=" + this.subCategories + ")";
    }

    public ShortcutCategoryUi(String str, IconSource iconSource, ShortcutCategory shortcutCategory) {
        this(str, iconSource, shortcutCategory.getType(), shortcutCategory.getSubCategories());
    }
}
