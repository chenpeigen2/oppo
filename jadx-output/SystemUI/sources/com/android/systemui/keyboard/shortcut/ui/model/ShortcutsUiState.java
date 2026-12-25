package com.android.systemui.keyboard.shortcut.ui.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShortcutsUiState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Active implements ShortcutsUiState {
        public final boolean allowExtendedAppShortcutsCustomization;
        private final ShortcutCategoryType defaultSelectedCategory;
        public final boolean isCustomizationModeEnabled;
        public final boolean isExtendedAppCategoryFlagEnabled;
        private final String searchQuery;
        private final List<ShortcutCategoryUi> shortcutCategories;
        public final boolean shouldShowCustomAppsShortcutLimitHeader;
        public final boolean shouldShowResetButton;

        public Active(String str, List<ShortcutCategoryUi> list, ShortcutCategoryType shortcutCategoryType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            this.searchQuery = str;
            this.shortcutCategories = list;
            this.defaultSelectedCategory = shortcutCategoryType;
            this.isExtendedAppCategoryFlagEnabled = z;
            this.shouldShowResetButton = z2;
            this.isCustomizationModeEnabled = z3;
            this.allowExtendedAppShortcutsCustomization = z4;
            this.shouldShowCustomAppsShortcutLimitHeader = z5;
        }

        public final String component1() {
            return this.searchQuery;
        }

        public final List<ShortcutCategoryUi> component2() {
            return this.shortcutCategories;
        }

        public final ShortcutCategoryType component3() {
            return this.defaultSelectedCategory;
        }

        public final Active copy(String str, List<ShortcutCategoryUi> list, ShortcutCategoryType shortcutCategoryType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            return new Active(str, list, shortcutCategoryType, z, z2, z3, z4, z5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.searchQuery, active.searchQuery) && Intrinsics.areEqual(this.shortcutCategories, active.shortcutCategories) && Intrinsics.areEqual(this.defaultSelectedCategory, active.defaultSelectedCategory) && this.isExtendedAppCategoryFlagEnabled == active.isExtendedAppCategoryFlagEnabled && this.shouldShowResetButton == active.shouldShowResetButton && this.isCustomizationModeEnabled == active.isCustomizationModeEnabled && this.allowExtendedAppShortcutsCustomization == active.allowExtendedAppShortcutsCustomization && this.shouldShowCustomAppsShortcutLimitHeader == active.shouldShowCustomAppsShortcutLimitHeader;
        }

        public final boolean getAllowExtendedAppShortcutsCustomization() {
            return this.allowExtendedAppShortcutsCustomization;
        }

        public final ShortcutCategoryType getDefaultSelectedCategory() {
            return this.defaultSelectedCategory;
        }

        public final String getSearchQuery() {
            return this.searchQuery;
        }

        public final List<ShortcutCategoryUi> getShortcutCategories() {
            return this.shortcutCategories;
        }

        public final boolean getShouldShowCustomAppsShortcutLimitHeader() {
            return this.shouldShowCustomAppsShortcutLimitHeader;
        }

        public final boolean getShouldShowResetButton() {
            return this.shouldShowResetButton;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.searchQuery.hashCode() * 31, 31, this.shortcutCategories);
            ShortcutCategoryType shortcutCategoryType = this.defaultSelectedCategory;
            return Boolean.hashCode(this.shouldShowCustomAppsShortcutLimitHeader) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (shortcutCategoryType == null ? 0 : shortcutCategoryType.hashCode())) * 31, 31, this.isExtendedAppCategoryFlagEnabled), 31, this.shouldShowResetButton), 31, this.isCustomizationModeEnabled), 31, this.allowExtendedAppShortcutsCustomization);
        }

        public String toString() {
            String str = this.searchQuery;
            List<ShortcutCategoryUi> list = this.shortcutCategories;
            ShortcutCategoryType shortcutCategoryType = this.defaultSelectedCategory;
            StringBuilder sb = new StringBuilder("Active(searchQuery=");
            sb.append(str);
            sb.append(", shortcutCategories=");
            sb.append(list);
            sb.append(", defaultSelectedCategory=");
            sb.append(shortcutCategoryType);
            sb.append(", isExtendedAppCategoryFlagEnabled=");
            sb.append(this.isExtendedAppCategoryFlagEnabled);
            sb.append(", shouldShowResetButton=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isCustomizationModeEnabled=", ", allowExtendedAppShortcutsCustomization=", sb, this.shouldShowResetButton, this.isCustomizationModeEnabled);
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", shouldShowCustomAppsShortcutLimitHeader=", ")", sb, this.allowExtendedAppShortcutsCustomization, this.shouldShowCustomAppsShortcutLimitHeader);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements ShortcutsUiState {
        public static final Inactive INSTANCE = new Inactive();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Inactive);
        }

        public final int hashCode() {
            return 500168522;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }
}
