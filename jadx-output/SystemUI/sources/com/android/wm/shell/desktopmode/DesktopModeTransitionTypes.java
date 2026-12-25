package com.android.wm.shell.desktopmode;

import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeTransitionTypes {
    public static final DesktopModeTransitionTypes INSTANCE = new DesktopModeTransitionTypes();
    public static final int TRANSIT_DESKTOP_MODE_CANCEL_DRAG_TO_DESKTOP = 1111;
    public static final int TRANSIT_DESKTOP_MODE_DESK_TO_DESK_SWITCH = 1114;
    public static final int TRANSIT_DESKTOP_MODE_END_DRAG_TO_DESKTOP = 1110;
    public static final int TRANSIT_DESKTOP_MODE_START_DRAG_TO_DESKTOP = 1109;
    public static final int TRANSIT_DESKTOP_MODE_TASK_LIMIT_MINIMIZE = 1113;
    public static final int TRANSIT_DESKTOP_MODE_TOGGLE_RESIZE = 1112;
    public static final int TRANSIT_ENTER_DESKTOP_FROM_APP_HANDLE_MENU_BUTTON = 1101;
    public static final int TRANSIT_ENTER_DESKTOP_FROM_KEYBOARD_SHORTCUT = 1103;
    public static final int TRANSIT_ENTER_DESKTOP_FROM_OVERVIEW_TASK_MENU = 1102;
    public static final int TRANSIT_ENTER_DESKTOP_FROM_UNKNOWN = 1104;
    public static final int TRANSIT_EXIT_DESKTOP_MODE_HANDLE_MENU_BUTTON = 1106;
    public static final int TRANSIT_EXIT_DESKTOP_MODE_KEYBOARD_SHORTCUT = 1107;
    public static final int TRANSIT_EXIT_DESKTOP_MODE_TASK_DRAG = 1105;
    public static final int TRANSIT_EXIT_DESKTOP_MODE_UNKNOWN = 1108;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopModeTransitionSource.values().length];
            try {
                iArr[DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopModeTransitionSource.OVERVIEW_TASK_MENU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopModeTransitionSource.KEYBOARD_SHORTCUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopModeTransitionSource.TASK_DRAG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DesktopModeTransitionTypes() {
    }

    public static final int getEnterTransitionType(DesktopModeTransitionSource desktopModeTransitionSource) {
        int i = WhenMappings.$EnumSwitchMapping$0[desktopModeTransitionSource.ordinal()];
        if (i == 1) {
            return 1101;
        }
        if (i != 2) {
            return i != 3 ? 1104 : 1103;
        }
        return 1102;
    }

    public static final int getExitTransitionType(DesktopModeTransitionSource desktopModeTransitionSource) {
        int i = WhenMappings.$EnumSwitchMapping$0[desktopModeTransitionSource.ordinal()];
        if (i == 1) {
            return 1106;
        }
        if (i == 3) {
            return 1107;
        }
        if (i != 4) {
            return TRANSIT_EXIT_DESKTOP_MODE_UNKNOWN;
        }
        return 1105;
    }

    public static final boolean isEnterDesktopModeTransition(int i) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1101, 1102, 1103, 1104}).contains(Integer.valueOf(i));
    }

    public static final boolean isExitDesktopModeTransition(int i) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1105, 1106, 1107, Integer.valueOf(TRANSIT_EXIT_DESKTOP_MODE_UNKNOWN)}).contains(Integer.valueOf(i));
    }

    public static final String transitTypeToString(Integer num) {
        return (num != null && num.intValue() == 1109) ? "DESKTOP_MODE_START_DRAG_TO_DESKTOP" : (num != null && num.intValue() == 1110) ? "DESKTOP_MODE_END_DRAG_TO_DESKTOP" : (num != null && num.intValue() == 1111) ? "DESKTOP_MODE_CANCEL_DRAG_TO_DESKTOP" : (num != null && num.intValue() == 1112) ? "DESKTOP_MODE_TOGGLE_RESIZE" : (num != null && num.intValue() == 1113) ? "DESKTOP_MODE_TASK_LIMIT_MINIMIZE" : (num != null && num.intValue() == 1114) ? "DESKTOP_MODE_DESK_TO_DESK_SWITCH" : "";
    }
}
