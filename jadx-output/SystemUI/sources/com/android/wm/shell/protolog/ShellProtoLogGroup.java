package com.android.wm.shell.protolog;

import com.android.internal.protolog.common.IProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingWindowController;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public enum ShellProtoLogGroup implements IProtoLogGroup {
    WM_SHELL(true, true, "WindowManagerShell"),
    WM_SHELL_INIT(true, true, "WindowManagerShell"),
    WM_SHELL_TASK_ORG(true, true, "ShellTaskOrganizer"),
    WM_SHELL_TASK_ORG_NOISY(true, false, "ShellTaskOrganizer"),
    WM_SHELL_TRANSITIONS(true, true, "WindowManagerShell"),
    WM_SHELL_MIXPATCHER(true, true, "TransitionMixpatcher"),
    WM_SHELL_IME_CONTROLLER(true, false, "ShellIme"),
    WM_SHELL_RECENTS_TRANSITION(true, true, "ShellRecents"),
    WM_SHELL_DRAG_AND_DROP(true, true, "ShellDragAndDrop"),
    WM_SHELL_STARTING_WINDOW(true, false, StartingWindowController.TAG),
    WM_SHELL_REMOVE_STARTING_TRACKER(true, false, StartingWindowController.TAG),
    WM_SHELL_BACK_PREVIEW(true, true, "ShellBackPreview"),
    WM_SHELL_RECENT_TASKS(true, true, "RecentTasksController"),
    WM_SHELL_TASK_OBSERVER(true, true, "WindowManagerShell"),
    WM_SHELL_PICTURE_IN_PICTURE(true, true, "WindowManagerShell"),
    WM_SHELL_SPLIT_SCREEN(true, true, "ShellSplitScreen"),
    WM_SHELL_SYSUI_EVENTS(true, false, "WindowManagerShell"),
    WM_SHELL_DESKTOP_MODE(true, true, "ShellDesktopMode"),
    WM_SHELL_WINDOW_DECORATION(true, true, "ShellWindowDecoration"),
    WM_SHELL_FLOATING_APPS(true, false, "WindowManagerShell"),
    WM_SHELL_FOLDABLE(true, false, "WindowManagerShell"),
    WM_SHELL_BUBBLES_NOISY(true, false, "Bubbles"),
    WM_SHELL_BUBBLES(true, true, "Bubbles"),
    WM_SHELL_COMPAT_UI(true, true, "CompatUi"),
    WM_SHELL_APP_COMPAT(true, true, "AppCompat"),
    WM_SHELL_DESKTOP_AI(true, true, "DesktopAi"),
    WM_SHELL_APP_HANDLES(true, false, "AppHandles"),
    WM_SHELL_WINDOWING_LAYER(true, false, "WindowingLayer"),
    WM_SHELL_PACKAGE_UPDATE(true, true, "ShellPackageUpdate"),
    WM_SHELL_INTERACTIVE_TASKS(true, false, "WindowManagerShell"),
    WM_SHELL_MODES(true, true, "ShellModes"),
    TEST_GROUP(true, false, "WindowManagerShellProtoLogTest");

    private final boolean mEnabled;
    private volatile boolean mLogToLogcat;
    private final String mTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class Consts {
        private static final boolean ENABLE_DEBUG = true;
        private static final boolean ENABLE_LOG_TO_PROTO_DEBUG = true;
        private static final int START_ID = (int) (UUID.nameUUIDFromBytes(ShellProtoLogGroup.class.getName().getBytes()).getMostSignificantBits() % 2147483647L);
        private static final String TAG_WM_APP_COMPAT = "AppCompat";
        private static final String TAG_WM_APP_HANDLES = "AppHandles";
        private static final String TAG_WM_BUBBLES = "Bubbles";
        private static final String TAG_WM_COMPAT_UI = "CompatUi";
        private static final String TAG_WM_DESKTOP_AI = "DesktopAi";
        private static final String TAG_WM_DESKTOP_MODE = "ShellDesktopMode";
        private static final String TAG_WM_PACKAGE_UPDATE = "ShellPackageUpdate";
        private static final String TAG_WM_SHELL = "WindowManagerShell";
        private static final String TAG_WM_SPLIT_SCREEN = "ShellSplitScreen";
        private static final String TAG_WM_STARTING_WINDOW = "ShellStartingWindow";
        private static final String TAG_WM_WINDOWING_LAYER = "WindowingLayer";
        private static final String TAG_WM_WINDOW_DECORATION = "ShellWindowDecoration";

        private Consts() {
        }
    }

    ShellProtoLogGroup(boolean z, boolean z2, String str) {
        this.mEnabled = z;
        this.mLogToLogcat = z2;
        this.mTag = str;
    }

    public int getId() {
        return ordinal() + Consts.START_ID;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public boolean isLogToLogcat() {
        return this.mLogToLogcat;
    }

    public void setLogToLogcat(boolean z) {
        this.mLogToLogcat = z;
    }
}
