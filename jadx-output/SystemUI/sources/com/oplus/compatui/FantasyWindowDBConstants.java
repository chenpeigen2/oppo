package com.oplus.compatui;

import android.net.Uri;
import com.oplus.content.OplusFeatureConfigManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FantasyWindowDBConstants {
    public static final String ACTION_NAME_SETTINGS = "oplus.intent.action.settings.COMPATIBLE_SETTINGS";
    public static final String AUTHORITY = "com.oplus.fantasywindow.fantasywindowprovider";
    public static final Uri BASE_URI;
    public static final String BRACKET_WINDOW_FUNCTION = "bracketwindow";
    public static final Uri CLIENT_URI;
    public static final int COMPACT_MODE = 100;
    public static final String COMPACT_WINDOW_FUNCTION = "compactwindow";
    public static final String DEFAULT_16_9_CONFIG = "{\"compact_ratio\":\"1.78\",\"compact_orientation\":\"0\"}";
    public static final String EASY_GO_CLIENT = "EasyGoClient";
    public static final boolean ENABLE_COMPACT_WINDOW;
    public static final String EXTRA_BUNDLE_NAME = "launch_extra_pkg_key";
    public static final String EX_SYSTEM_SERVICE_PACKAGE = "com.oplus.exsystemservice";
    public static final String FEATURE_BRACKET_WINDOW = "oplus.software.windowmode.bracket";
    public static final String FEATURE_COMPACT_WINDOW = "oplus.software.windowmode.compact";
    public static final String FEATURE_REVISE_SQUARE_DISPLAY_ORIENTATION = "oplus.software.revise_square_display_orientation";
    public static final String FEATURE_TABLET = "oplus.hardware.type.tablet";
    public static final boolean IS_TABLET;
    public static final String KEY_COMPATIBLE_NEW_MODE = "new_compact_mode";
    public static final String KEY_COMPATIBLE_TASK_ID = "task_id";
    public static final String KEY_PARALLEL_NEW_MODE = "new_parallel_mode";
    public static final String KEY_RECENT_TASK_SWITCH = "is_recent_task_switch";
    public static final String LOCAL_FULL_RECOVERY_ACTION = "com.oplus.exsystemservice.fantasywindow.localrecovery";
    public static final String METHOD_PKG_CONFIG_UPDATED = "fantasy_window_config_updated";
    public static final String METHOD_PKG_STATUS_UPDATED = "fantasy_window_status_updated";
    public static final int NAVIGATION_MODE = 1;
    public static final String PACKAGE_ADD_ACTION = "onPackageAdded";
    public static final String PACKAGE_FULL_SCAN_ACTION = "onPackageFullScan";
    public static final String PACKAGE_MAGIC_STATUS_UPDATED = "onPackageRatioUpdated";
    public static final String PACKAGE_NAME_SETTINGS = "com.android.settings";
    public static final String PACKAGE_RATIO_UPDATED = "onPackageRatioUpdated";
    public static final String PACKAGE_REMOVE_ACTION = "onPackageRemoved";
    public static final String PACKAGE_STATUS_UPDATED = "onPackageStatusUpdated";
    public static final String PARALLEL_WINDOW_FUNCTION = "magicwindow";
    public static final String PARALLEL_WINDOW_VERSION = "1.0";
    public static final Uri SERVER_URI;
    public static final int SHOPPING_MODE = 0;
    public static final String SP_KEY_SWITCH_INFO_DETAIL = "compact_window_switch_info_detail";
    public static final String SWITCH_SCALE_FROM_RECENT_TASK_ACTION = "onRecentTaskSwitchScale";
    public static final int SYSTEM_FOLDING_MODE_CLOSE = 0;
    public static final String SYSTEM_FOLDING_MODE_KEYS = "oplus_system_folding_mode";
    public static final int SYSTEM_FOLDING_MODE_OPEN = 1;
    public static final String TABLE_CONFIG = "t_config";
    public static final String TABLE_SERVER = "t_server";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ClientField {
        public static final int BY_DEFAULT = 10;
        public static final int BY_RUS = 11;
        public static final int BY_USER = 12;
        public static final int COMPACT_HORIZONTAL = 1;
        public static final int COMPACT_MODE_R_16_9 = 2;
        public static final int COMPACT_MODE_R_4_3 = 3;
        public static final int COMPACT_MODE_R_DISMISS = 0;
        public static final int COMPACT_MODE_R_FULL_SCREEN = 1;
        public static final String COMPACT_ORIENTATION = "compact_orientation";
        public static final String COMPACT_RATIO = "compact_ratio";
        public static final int COMPACT_VERTICAL = 0;
        public static final String COMPATIBLE_RATIO_16_9 = "1.78";
        public static final String COMPATIBLE_RATIO_4_3 = "1.33";
        public static final String COMPATIBLE_RATIO_FULL = "-1";
        public static final String CONFIG = "config";
        public static final String CUSTOM_CONFIG_BODY = "custom_config_body";
        public static final String CUSTOM_MODE = "custom_mode";
        public static final int FROM_APP = 0;
        public static final int FROM_RUS = 1;
        public static final int FROM_USER = 2;
        public static final String FUNCTION_VERSION = "func_version";
        public static final int PARALLEL_MODE_DISABLE = 5;
        public static final int PARALLEL_MODE_ENABLE = 4;
        public static final String PKG_INSTALLED = "installed";
        public static final int PKG_IS_INSTALLED = 1;
        public static final int PKG_IS_UNINSTALLED = 0;
        public static final String PKG_NAME = "package_name";
        public static final String PREV_RATIO = "prev_ratio";
        public static final String SOURCES = "data_sources";
        public static final String STATUS = "status";
        public static final int STATUS_DISABLE = 0;
        public static final int STATUS_DISMISS = 2;
        public static final int STATUS_ENABLE = 1;
        public static final String USE_FUNCTION = "use_function";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ServerField {
        static final String DATA_SCHEMA = "data_schema";
        static final String IS_SYSTEM_SERVICE = "is_system_service";
        static final String PROVIDE_FUNCTION = "provide_function";
        static final String SERVICE_NAME = "service_name";
        static final String SERVICE_VERSION = "service_version";
    }

    static {
        Uri uri = Uri.parse("content://com.oplus.fantasywindow.fantasywindowprovider/");
        BASE_URI = uri;
        CLIENT_URI = uri.buildUpon().appendPath(TABLE_CONFIG).build();
        SERVER_URI = uri.buildUpon().appendPath(TABLE_SERVER).build();
        ENABLE_COMPACT_WINDOW = OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_COMPACT_WINDOW);
        IS_TABLET = OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_TABLET);
    }

    public static String translateModeToRatio(int i) {
        return i != 2 ? i != 3 ? "-1" : ClientField.COMPATIBLE_RATIO_4_3 : ClientField.COMPATIBLE_RATIO_16_9;
    }

    public static int translateRatioToMode(String str) {
        str.hashCode();
        if (str.equals(ClientField.COMPATIBLE_RATIO_4_3)) {
            return 3;
        }
        return !str.equals(ClientField.COMPATIBLE_RATIO_16_9) ? 1 : 2;
    }
}
