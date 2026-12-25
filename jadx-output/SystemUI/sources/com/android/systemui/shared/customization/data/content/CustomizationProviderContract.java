package com.android.systemui.shared.customization.data.content;

import android.net.Uri;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomizationProviderContract {
    public static final String PERMISSION = "android.permission.CUSTOMIZE_SYSTEM_UI";
    public static final CustomizationProviderContract INSTANCE = new CustomizationProviderContract();
    public static final String AUTHORITY = "com.android.systemui.customization";
    private static final Uri BASE_URI = new Uri.Builder().scheme("content").authority(AUTHORITY).build();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class FlagsTable {
        public static final String FLAG_NAME_CUSTOM_LOCK_SCREEN_QUICK_AFFORDANCES_ENABLED = "is_custom_lock_screen_quick_affordances_feature_enabled";
        public static final String FLAG_NAME_GRID_APPLY_BUTTON = "wallpaper_picker_grid_apply_button";
        public static final String FLAG_NAME_MONOCHROMATIC_THEME = "is_monochromatic_theme_enabled";
        public static final String FLAG_NAME_PAGE_TRANSITIONS = "wallpaper_picker_page_transitions";
        public static final String FLAG_NAME_WALLPAPER_FULLSCREEN_PREVIEW = "wallpaper_fullscreen_preview";
        public static final String FLAG_NAME_WALLPAPER_PICKER_PREVIEW_ANIMATION = "wallpaper_picker_preview_animation";
        public static final String FLAG_NAME_WALLPAPER_PICKER_UI_FOR_AIWP = "wallpaper_picker_ui_for_aiwp";
        public static final FlagsTable INSTANCE = new FlagsTable();
        public static final String TABLE_NAME = "flags";
        private static final Uri URI = CustomizationProviderContract.BASE_URI.buildUpon().path(TABLE_NAME).build();

        public final Uri getURI() {
            return URI;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LockScreenQuickAffordances {
        public static final LockScreenQuickAffordances INSTANCE = new LockScreenQuickAffordances();
        public static final String NAMESPACE = "lockscreen_quickaffordance";
        private static final Uri LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI = CustomizationProviderContract.BASE_URI.buildUpon().path(NAMESPACE).build();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class AffordanceTable {
            public static final AffordanceTable INSTANCE = new AffordanceTable();
            public static final String TABLE_NAME = "affordances";
            private static final Uri URI = LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI.buildUpon().appendPath(TABLE_NAME).build();

            public final Uri getURI() {
                return URI;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SelectionTable {
            public static final SelectionTable INSTANCE = new SelectionTable();
            public static final String TABLE_NAME = "selections";
            private static final Uri URI = LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI.buildUpon().appendPath(TABLE_NAME).build();

            public final Uri getURI() {
                return URI;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class SlotTable {
            public static final SlotTable INSTANCE = new SlotTable();
            public static final String TABLE_NAME = "slots";
            private static final Uri URI = LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI.buildUpon().appendPath(TABLE_NAME).build();

            public final Uri getURI() {
                return URI;
            }
        }

        public final String qualifiedTablePath(String str) {
            return FileProvider$$ExternalSyntheticOutline0.m("lockscreen_quickaffordance/", str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class RuntimeValuesTable {
        public static final String KEY_IS_SHADE_LAYOUT_WIDE = "is_shade_layout_wide";
        public static final String KEY_UDFPS_LOCATION = "udfps_location";
        public static final RuntimeValuesTable INSTANCE = new RuntimeValuesTable();
        public static final String TABLE_NAME = "runtime_values";
        private static final Uri URI = CustomizationProviderContract.BASE_URI.buildUpon().path(TABLE_NAME).build();

        public final Uri getURI() {
            return URI;
        }
    }
}
