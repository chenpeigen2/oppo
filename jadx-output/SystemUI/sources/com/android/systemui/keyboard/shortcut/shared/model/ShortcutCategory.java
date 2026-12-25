package com.android.systemui.keyboard.shortcut.shared.model;

import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCategory {
    private final List<ShortcutSubCategory> subCategories;
    private final ShortcutCategoryType type;

    public ShortcutCategory(ShortcutCategoryType shortcutCategoryType, List<ShortcutSubCategory> list) {
        this.type = shortcutCategoryType;
        this.subCategories = list;
    }

    public final ShortcutCategoryType component1() {
        return this.type;
    }

    public final List<ShortcutSubCategory> component2() {
        return this.subCategories;
    }

    public final ShortcutCategory copy(ShortcutCategoryType shortcutCategoryType, List<ShortcutSubCategory> list) {
        return new ShortcutCategory(shortcutCategoryType, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutCategory)) {
            return false;
        }
        ShortcutCategory shortcutCategory = (ShortcutCategory) obj;
        return Intrinsics.areEqual(this.type, shortcutCategory.type) && Intrinsics.areEqual(this.subCategories, shortcutCategory.subCategories);
    }

    public final List<ShortcutSubCategory> getSubCategories() {
        return this.subCategories;
    }

    public final ShortcutCategoryType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.subCategories.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "ShortcutCategory(type=" + this.type + ", subCategories=" + this.subCategories + ")";
    }

    public ShortcutCategory(ShortcutCategoryType shortcutCategoryType, ShortcutSubCategory... shortcutSubCategoryArr) {
        this(shortcutCategoryType, (List<ShortcutSubCategory>) ArraysKt___ArraysJvmKt.asList(shortcutSubCategoryArr));
    }
}
