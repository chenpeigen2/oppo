package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModeUiEventLogger {
    public static final Companion Companion = new Companion(null);
    private static final int INVALID_PACKAGE_UID = -1;
    private static final String TAG = "DesktopModeUiEventLogger";
    private final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(Integer.MAX_VALUE);
    private final PackageManager packageManager;
    private final UiEventLogger uiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DesktopUiEventEnum implements UiEventLogger.UiEventEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DesktopUiEventEnum[] $VALUES;
        private final int mId;
        public static final DesktopUiEventEnum DESKTOP_WINDOW_EDGE_DRAG_RESIZE = new DesktopUiEventEnum("DESKTOP_WINDOW_EDGE_DRAG_RESIZE", 0, 1721);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_CORNER_DRAG_RESIZE = new DesktopUiEventEnum("DESKTOP_WINDOW_CORNER_DRAG_RESIZE", 1, 1722);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_TAP = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_TAP", 2, 1723);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_RESTORE_BUTTON_TAP = new DesktopUiEventEnum("DESKTOP_WINDOW_RESTORE_BUTTON_TAP", 3, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_MAXIMIZE = new DesktopUiEventEnum("DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_MAXIMIZE", 4, 1724);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_RESTORE = new DesktopUiEventEnum("DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_RESTORE", 5, 2018);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_TAP = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_TAP", 6, 1998);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_DESKTOP_MODE = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_DESKTOP_MODE", 7, 1999);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_SPLIT_SCREEN = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_SPLIT_SCREEN", 8, 2000);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_FULL_SCREEN = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_FULL_SCREEN", 9, FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_DESKTOP_MODE = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_DESKTOP_MODE", 10, FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_SPLIT_SCREEN = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_SPLIT_SCREEN", 11, FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_FULL_SCREEN = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_FULL_SCREEN", 12, FlexibleUtils.FLEXIBLE_TASK_CHANGE_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HEADER_DRAG_TO_FULL_SCREEN = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HEADER_DRAG_TO_FULL_SCREEN", 13, FlexibleUtils.FLEXIBLE_TASK_ALPHA_ADJUST_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HEADER_DRAG_TO_TILE_TO_LEFT = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HEADER_DRAG_TO_TILE_TO_LEFT", 14, 2006);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_APP_HEADER_DRAG_TO_TILE_TO_RIGHT = new DesktopUiEventEnum("DESKTOP_WINDOW_APP_HEADER_DRAG_TO_TILE_TO_RIGHT", 15, 2007);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU", 16, FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_CLICK_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_MAXIMIZE = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_MAXIMIZE", 17, 2009);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_IMMERSIVE = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_IMMERSIVE", 18, 2010);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE", 19, FlexibleUtils.FLEXIBLE_TASK_MENU_SHOW_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_LEFT = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_LEFT", 20, FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_RIGHT = new DesktopUiEventEnum("DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_RIGHT", 21, FlexibleUtils.FLEXIBLE_TASK_LINGGUANG_TIP_SHOWN_EVENT);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MOVE_BY_HEADER_DRAG = new DesktopUiEventEnum("DESKTOP_WINDOW_MOVE_BY_HEADER_DRAG", 22, 2021);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_HEADER_TAP_TO_REFOCUS = new DesktopUiEventEnum("DESKTOP_WINDOW_HEADER_TAP_TO_REFOCUS", 23, 2022);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MULTI_INSTANCE_NEW_WINDOW_CLICK = new DesktopUiEventEnum("DESKTOP_WINDOW_MULTI_INSTANCE_NEW_WINDOW_CLICK", 24, 2069);
        public static final DesktopUiEventEnum DESKTOP_WINDOW_MULTI_INSTANCE_MANAGE_WINDOWS_ICON_CLICK = new DesktopUiEventEnum("DESKTOP_WINDOW_MULTI_INSTANCE_MANAGE_WINDOWS_ICON_CLICK", 25, 2070);
        public static final DesktopUiEventEnum APP_HANDLE_EDUCATION_TOOLTIP_SHOWN = new DesktopUiEventEnum("APP_HANDLE_EDUCATION_TOOLTIP_SHOWN", 26, 2097);
        public static final DesktopUiEventEnum APP_HANDLE_EDUCATION_TOOLTIP_CLICKED = new DesktopUiEventEnum("APP_HANDLE_EDUCATION_TOOLTIP_CLICKED", 27, 2098);
        public static final DesktopUiEventEnum APP_HANDLE_EDUCATION_TOOLTIP_DISMISSED = new DesktopUiEventEnum("APP_HANDLE_EDUCATION_TOOLTIP_DISMISSED", 28, 2099);
        public static final DesktopUiEventEnum ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN = new DesktopUiEventEnum("ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN", 29, FlexibleUtils.FLEXIBLE_TASK_MENU_TO_SPLIT_SCREEN_EVENT);
        public static final DesktopUiEventEnum ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED = new DesktopUiEventEnum("ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED", 30, 2101);
        public static final DesktopUiEventEnum ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED = new DesktopUiEventEnum("ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED", 31, 2102);
        public static final DesktopUiEventEnum EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN = new DesktopUiEventEnum("EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN", 32, 2103);
        public static final DesktopUiEventEnum EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED = new DesktopUiEventEnum("EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED", 33, 2104);
        public static final DesktopUiEventEnum EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED = new DesktopUiEventEnum("EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED", 34, 2105);
        public static final DesktopUiEventEnum A11Y_APP_HANDLE_MENU_OPENED = new DesktopUiEventEnum("A11Y_APP_HANDLE_MENU_OPENED", 35, 2156);
        public static final DesktopUiEventEnum A11Y_SYSTEM_ACTION_APP_HANDLE_MENU = new DesktopUiEventEnum("A11Y_SYSTEM_ACTION_APP_HANDLE_MENU", 36, 2157);
        public static final DesktopUiEventEnum A11Y_APP_HANDLE_MENU_DESKTOP_VIEW = new DesktopUiEventEnum("A11Y_APP_HANDLE_MENU_DESKTOP_VIEW", 37, 2158);
        public static final DesktopUiEventEnum A11Y_APP_HANDLE_MENU_FULLSCREEN = new DesktopUiEventEnum("A11Y_APP_HANDLE_MENU_FULLSCREEN", 38, 2159);
        public static final DesktopUiEventEnum A11Y_APP_HANDLE_MENU_SPLIT_SCREEN = new DesktopUiEventEnum("A11Y_APP_HANDLE_MENU_SPLIT_SCREEN", 39, 2160);
        public static final DesktopUiEventEnum A11Y_APP_WINDOW_MAXIMIZE_RESTORE_BUTTON = new DesktopUiEventEnum("A11Y_APP_WINDOW_MAXIMIZE_RESTORE_BUTTON", 40, 2161);
        public static final DesktopUiEventEnum A11Y_APP_WINDOW_MINIMIZE_BUTTON = new DesktopUiEventEnum("A11Y_APP_WINDOW_MINIMIZE_BUTTON", 41, 2162);
        public static final DesktopUiEventEnum A11Y_APP_WINDOW_CLOSE_BUTTON = new DesktopUiEventEnum("A11Y_APP_WINDOW_CLOSE_BUTTON", 42, 2163);
        public static final DesktopUiEventEnum A11Y_MAXIMIZE_MENU_MAXIMIZE = new DesktopUiEventEnum("A11Y_MAXIMIZE_MENU_MAXIMIZE", 43, 2164);
        public static final DesktopUiEventEnum A11Y_MAXIMIZE_MENU_RESIZE_LEFT = new DesktopUiEventEnum("A11Y_MAXIMIZE_MENU_RESIZE_LEFT", 44, 2165);
        public static final DesktopUiEventEnum A11Y_MAXIMIZE_MENU_RESIZE_RIGHT = new DesktopUiEventEnum("A11Y_MAXIMIZE_MENU_RESIZE_RIGHT", 45, 2166);
        public static final DesktopUiEventEnum A11Y_ACTION_MAXIMIZE_RESTORE = new DesktopUiEventEnum("A11Y_ACTION_MAXIMIZE_RESTORE", 46, 2167);
        public static final DesktopUiEventEnum A11Y_ACTION_RESIZE_LEFT = new DesktopUiEventEnum("A11Y_ACTION_RESIZE_LEFT", 47, 2168);
        public static final DesktopUiEventEnum A11Y_ACTION_RESIZE_RIGHT = new DesktopUiEventEnum("A11Y_ACTION_RESIZE_RIGHT", 48, 2169);
        public static final DesktopUiEventEnum A11Y_ACTION_EXIT_FULLSCREEN = new DesktopUiEventEnum("A11Y_ACTION_EXIT_FULLSCREEN", 49, 2661);
        public static final DesktopUiEventEnum DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_BROWSER = new DesktopUiEventEnum("DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_BROWSER", 50, 2487);
        public static final DesktopUiEventEnum DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_APP = new DesktopUiEventEnum("DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_APP", 51, 2488);
        public static final DesktopUiEventEnum DESKTOP_WINDOWING_APP_TO_WEB_CHANGE_OPEN_BY_DEFAULT_SETTINGS = new DesktopUiEventEnum("DESKTOP_WINDOWING_APP_TO_WEB_CHANGE_OPEN_BY_DEFAULT_SETTINGS", 52, 2489);

        private static final /* synthetic */ DesktopUiEventEnum[] $values() {
            return new DesktopUiEventEnum[]{DESKTOP_WINDOW_EDGE_DRAG_RESIZE, DESKTOP_WINDOW_CORNER_DRAG_RESIZE, DESKTOP_WINDOW_MAXIMIZE_BUTTON_TAP, DESKTOP_WINDOW_RESTORE_BUTTON_TAP, DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_MAXIMIZE, DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_RESTORE, DESKTOP_WINDOW_APP_HANDLE_TAP, DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_DESKTOP_MODE, DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_SPLIT_SCREEN, DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_FULL_SCREEN, DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_DESKTOP_MODE, DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_SPLIT_SCREEN, DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_FULL_SCREEN, DESKTOP_WINDOW_APP_HEADER_DRAG_TO_FULL_SCREEN, DESKTOP_WINDOW_APP_HEADER_DRAG_TO_TILE_TO_LEFT, DESKTOP_WINDOW_APP_HEADER_DRAG_TO_TILE_TO_RIGHT, DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU, DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_MAXIMIZE, DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_IMMERSIVE, DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE, DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_LEFT, DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_RIGHT, DESKTOP_WINDOW_MOVE_BY_HEADER_DRAG, DESKTOP_WINDOW_HEADER_TAP_TO_REFOCUS, DESKTOP_WINDOW_MULTI_INSTANCE_NEW_WINDOW_CLICK, DESKTOP_WINDOW_MULTI_INSTANCE_MANAGE_WINDOWS_ICON_CLICK, APP_HANDLE_EDUCATION_TOOLTIP_SHOWN, APP_HANDLE_EDUCATION_TOOLTIP_CLICKED, APP_HANDLE_EDUCATION_TOOLTIP_DISMISSED, ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN, ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED, ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED, EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN, EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED, EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED, A11Y_APP_HANDLE_MENU_OPENED, A11Y_SYSTEM_ACTION_APP_HANDLE_MENU, A11Y_APP_HANDLE_MENU_DESKTOP_VIEW, A11Y_APP_HANDLE_MENU_FULLSCREEN, A11Y_APP_HANDLE_MENU_SPLIT_SCREEN, A11Y_APP_WINDOW_MAXIMIZE_RESTORE_BUTTON, A11Y_APP_WINDOW_MINIMIZE_BUTTON, A11Y_APP_WINDOW_CLOSE_BUTTON, A11Y_MAXIMIZE_MENU_MAXIMIZE, A11Y_MAXIMIZE_MENU_RESIZE_LEFT, A11Y_MAXIMIZE_MENU_RESIZE_RIGHT, A11Y_ACTION_MAXIMIZE_RESTORE, A11Y_ACTION_RESIZE_LEFT, A11Y_ACTION_RESIZE_RIGHT, A11Y_ACTION_EXIT_FULLSCREEN, DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_BROWSER, DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_APP, DESKTOP_WINDOWING_APP_TO_WEB_CHANGE_OPEN_BY_DEFAULT_SETTINGS};
        }

        static {
            DesktopUiEventEnum[] desktopUiEventEnumArr$values = $values();
            $VALUES = desktopUiEventEnumArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(desktopUiEventEnumArr$values);
        }

        private DesktopUiEventEnum(String str, int i, int i2) {
            this.mId = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DesktopUiEventEnum valueOf(String str) {
            return (DesktopUiEventEnum) Enum.valueOf(DesktopUiEventEnum.class, str);
        }

        public static DesktopUiEventEnum[] values() {
            return (DesktopUiEventEnum[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    public DesktopModeUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        this.uiEventLogger = uiEventLogger;
        this.packageManager = packageManager;
    }

    private final int getUid(String str, int i) {
        try {
            return this.packageManager.getApplicationInfoAsUser(str, 0, i).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final InstanceId getNewInstanceId() {
        return this.instanceIdSequence.newInstanceId();
    }

    public final void log(ActivityManager.RunningTaskInfo runningTaskInfo, DesktopUiEventEnum desktopUiEventEnum) {
        ComponentName componentName = runningTaskInfo.baseActivity;
        String packageName = componentName != null ? componentName.getPackageName() : null;
        if (packageName == null) {
            logD("Skip logging due to null base activity", new Object[0]);
        } else {
            log(getUid(packageName, runningTaskInfo.userId), packageName, desktopUiEventEnum);
        }
    }

    public final void logWithInstanceId(InstanceId instanceId, int i, String str, DesktopUiEventEnum desktopUiEventEnum) {
        if (str.length() != 0 && i >= 0) {
            this.uiEventLogger.logWithInstanceId(desktopUiEventEnum, i, str, instanceId);
        } else {
            logD("Skip logging since package name is empty or bad uid", new Object[0]);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void log(int i, String str, DesktopUiEventEnum desktopUiEventEnum) {
        if (str.length() == 0 || i < 0) {
            logD("Skip logging since package name is empty or bad uid", new Object[0]);
        } else {
            this.uiEventLogger.log(desktopUiEventEnum, i, str);
        }
    }
}
