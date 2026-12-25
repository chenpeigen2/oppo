package com.android.systemui.keyboard.shortcut.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ShortcutCustomizationRequestInfo {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Reset implements ShortcutCustomizationRequestInfo {
        public static final Reset INSTANCE = new Reset();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Reset);
        }

        public final int hashCode() {
            return 2128349791;
        }

        public String toString() {
            return "Reset";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SingleShortcutCustomization extends ShortcutCustomizationRequestInfo {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Add implements SingleShortcutCustomization {
            private final ShortcutCategoryType categoryType;
            private final String className;
            private final ShortcutCommand defaultShortcutCommand;
            private final String label;
            private final String packageName;
            private final String subCategoryLabel;

            public Add(String str, ShortcutCategoryType shortcutCategoryType, String str2, ShortcutCommand shortcutCommand, String str3, String str4) {
                this.label = str;
                this.categoryType = shortcutCategoryType;
                this.subCategoryLabel = str2;
                this.defaultShortcutCommand = shortcutCommand;
                this.packageName = str3;
                this.className = str4;
            }

            public static /* synthetic */ Add copy$default(Add add, ShortcutCategoryType shortcutCategoryType, String str, int i) {
                String str2 = add.label;
                if ((i & 2) != 0) {
                    shortcutCategoryType = add.categoryType;
                }
                ShortcutCategoryType shortcutCategoryType2 = shortcutCategoryType;
                if ((i & 4) != 0) {
                    str = add.subCategoryLabel;
                }
                return add.copy(str2, shortcutCategoryType2, str, add.defaultShortcutCommand, add.packageName, add.className);
            }

            public final String component1() {
                return this.label;
            }

            public final ShortcutCategoryType component2() {
                return this.categoryType;
            }

            public final String component3() {
                return this.subCategoryLabel;
            }

            public final ShortcutCommand component4() {
                return this.defaultShortcutCommand;
            }

            public final String component5() {
                return this.packageName;
            }

            public final String component6() {
                return this.className;
            }

            public final Add copy(String str, ShortcutCategoryType shortcutCategoryType, String str2, ShortcutCommand shortcutCommand, String str3, String str4) {
                return new Add(str, shortcutCategoryType, str2, shortcutCommand, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Add)) {
                    return false;
                }
                Add add = (Add) obj;
                return Intrinsics.areEqual(this.label, add.label) && Intrinsics.areEqual(this.categoryType, add.categoryType) && Intrinsics.areEqual(this.subCategoryLabel, add.subCategoryLabel) && Intrinsics.areEqual(this.defaultShortcutCommand, add.defaultShortcutCommand) && Intrinsics.areEqual(this.packageName, add.packageName) && Intrinsics.areEqual(this.className, add.className);
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public ShortcutCategoryType getCategoryType() {
                return this.categoryType;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getClassName() {
                return this.className;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public ShortcutCommand getDefaultShortcutCommand() {
                return this.defaultShortcutCommand;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getLabel() {
                return this.label;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getPackageName() {
                return this.packageName;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getSubCategoryLabel() {
                return this.subCategoryLabel;
            }

            public final int hashCode() {
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.categoryType.hashCode() + (this.label.hashCode() * 31)) * 31, 31, this.subCategoryLabel);
                ShortcutCommand shortcutCommand = this.defaultShortcutCommand;
                return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (shortcutCommand == null ? 0 : shortcutCommand.hashCode())) * 31, 31, this.packageName);
            }

            public String toString() {
                String str = this.label;
                ShortcutCategoryType shortcutCategoryType = this.categoryType;
                String str2 = this.subCategoryLabel;
                ShortcutCommand shortcutCommand = this.defaultShortcutCommand;
                String str3 = this.packageName;
                String str4 = this.className;
                StringBuilder sb = new StringBuilder("Add(label=");
                sb.append(str);
                sb.append(", categoryType=");
                sb.append(shortcutCategoryType);
                sb.append(", subCategoryLabel=");
                sb.append(str2);
                sb.append(", defaultShortcutCommand=");
                sb.append(shortcutCommand);
                sb.append(", packageName=");
                return FontRequest$$ExternalSyntheticOutline0.m(sb, str3, ", className=", str4, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Delete implements SingleShortcutCustomization {
            private final ShortcutCategoryType categoryType;
            private final String className;
            private final ShortcutCommand customShortcutCommand;
            private final ShortcutCommand defaultShortcutCommand;
            private final String label;
            private final String packageName;
            private final String subCategoryLabel;

            public Delete(String str, ShortcutCategoryType shortcutCategoryType, String str2, ShortcutCommand shortcutCommand, ShortcutCommand shortcutCommand2, String str3, String str4) {
                this.label = str;
                this.categoryType = shortcutCategoryType;
                this.subCategoryLabel = str2;
                this.defaultShortcutCommand = shortcutCommand;
                this.customShortcutCommand = shortcutCommand2;
                this.packageName = str3;
                this.className = str4;
            }

            public static /* synthetic */ Delete copy$default(Delete delete, ShortcutCategoryType shortcutCategoryType, String str, int i) {
                String str2 = delete.label;
                if ((i & 2) != 0) {
                    shortcutCategoryType = delete.categoryType;
                }
                ShortcutCategoryType shortcutCategoryType2 = shortcutCategoryType;
                if ((i & 4) != 0) {
                    str = delete.subCategoryLabel;
                }
                return delete.copy(str2, shortcutCategoryType2, str, delete.defaultShortcutCommand, delete.customShortcutCommand, delete.packageName, delete.className);
            }

            public final String component1() {
                return this.label;
            }

            public final ShortcutCategoryType component2() {
                return this.categoryType;
            }

            public final String component3() {
                return this.subCategoryLabel;
            }

            public final ShortcutCommand component4() {
                return this.defaultShortcutCommand;
            }

            public final ShortcutCommand component5() {
                return this.customShortcutCommand;
            }

            public final String component6() {
                return this.packageName;
            }

            public final String component7() {
                return this.className;
            }

            public final Delete copy(String str, ShortcutCategoryType shortcutCategoryType, String str2, ShortcutCommand shortcutCommand, ShortcutCommand shortcutCommand2, String str3, String str4) {
                return new Delete(str, shortcutCategoryType, str2, shortcutCommand, shortcutCommand2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Delete)) {
                    return false;
                }
                Delete delete = (Delete) obj;
                return Intrinsics.areEqual(this.label, delete.label) && Intrinsics.areEqual(this.categoryType, delete.categoryType) && Intrinsics.areEqual(this.subCategoryLabel, delete.subCategoryLabel) && Intrinsics.areEqual(this.defaultShortcutCommand, delete.defaultShortcutCommand) && Intrinsics.areEqual(this.customShortcutCommand, delete.customShortcutCommand) && Intrinsics.areEqual(this.packageName, delete.packageName) && Intrinsics.areEqual(this.className, delete.className);
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public ShortcutCategoryType getCategoryType() {
                return this.categoryType;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getClassName() {
                return this.className;
            }

            public final ShortcutCommand getCustomShortcutCommand() {
                return this.customShortcutCommand;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public ShortcutCommand getDefaultShortcutCommand() {
                return this.defaultShortcutCommand;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getLabel() {
                return this.label;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getPackageName() {
                return this.packageName;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public String getSubCategoryLabel() {
                return this.subCategoryLabel;
            }

            public final int hashCode() {
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.categoryType.hashCode() + (this.label.hashCode() * 31)) * 31, 31, this.subCategoryLabel);
                ShortcutCommand shortcutCommand = this.defaultShortcutCommand;
                int iHashCode = (iM + (shortcutCommand == null ? 0 : shortcutCommand.hashCode())) * 31;
                ShortcutCommand shortcutCommand2 = this.customShortcutCommand;
                return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (shortcutCommand2 != null ? shortcutCommand2.hashCode() : 0)) * 31, 31, this.packageName);
            }

            public String toString() {
                String str = this.label;
                ShortcutCategoryType shortcutCategoryType = this.categoryType;
                String str2 = this.subCategoryLabel;
                ShortcutCommand shortcutCommand = this.defaultShortcutCommand;
                ShortcutCommand shortcutCommand2 = this.customShortcutCommand;
                String str3 = this.packageName;
                String str4 = this.className;
                StringBuilder sb = new StringBuilder("Delete(label=");
                sb.append(str);
                sb.append(", categoryType=");
                sb.append(shortcutCategoryType);
                sb.append(", subCategoryLabel=");
                sb.append(str2);
                sb.append(", defaultShortcutCommand=");
                sb.append(shortcutCommand);
                sb.append(", customShortcutCommand=");
                sb.append(shortcutCommand2);
                sb.append(", packageName=");
                sb.append(str3);
                sb.append(", className=");
                return DebugInfo$$ExternalSyntheticOutline0.m(sb, str4, ")");
            }
        }

        ShortcutCategoryType getCategoryType();

        String getClassName();

        ShortcutCommand getDefaultShortcutCommand();

        String getLabel();

        String getPackageName();

        String getSubCategoryLabel();
    }
}
