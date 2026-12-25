package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShortcutCategoryType {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Accessibility implements ShortcutCategoryType {
        public static final Accessibility INSTANCE = new Accessibility();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Accessibility);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 1934979884;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return false;
        }

        public String toString() {
            return "Accessibility";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppCategories implements ShortcutCategoryType {
        public static final AppCategories INSTANCE = new AppCategories();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AppCategories);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 630118651;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return true;
        }

        public String toString() {
            return "AppCategories";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CurrentApp implements ShortcutCategoryType {
        private final String packageName;

        public CurrentApp(String str) {
            this.packageName = str;
        }

        public final String component1() {
            return this.packageName;
        }

        public final CurrentApp copy(String str) {
            return new CurrentApp(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CurrentApp) && Intrinsics.areEqual(this.packageName, ((CurrentApp) obj).packageName);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public boolean getIncludeInCustomization() {
            return false;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int hashCode() {
            return this.packageName.hashCode();
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return false;
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("CurrentApp(packageName=", this.packageName, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class InputMethodEditor implements ShortcutCategoryType {
        public static final InputMethodEditor INSTANCE = new InputMethodEditor();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof InputMethodEditor);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public boolean getIncludeInCustomization() {
            return false;
        }

        public final int hashCode() {
            return -371863178;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return false;
        }

        public String toString() {
            return "InputMethodEditor";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MultiTasking implements ShortcutCategoryType {
        public static final MultiTasking INSTANCE = new MultiTasking();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MultiTasking);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 1497658150;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return true;
        }

        public String toString() {
            return "MultiTasking";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class System implements ShortcutCategoryType {
        public static final System INSTANCE = new System();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof System);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 211418641;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return true;
        }

        public String toString() {
            return "System";
        }
    }

    boolean getIncludeInCustomization();

    boolean isTrusted();
}
