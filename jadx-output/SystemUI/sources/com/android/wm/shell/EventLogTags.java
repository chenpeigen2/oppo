package com.android.wm.shell;

import android.util.EventLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class EventLogTags {
    public static final int WM_SHELL_DESKTOP_MODE_TASK_UPDATE = 38502;
    public static final int WM_SHELL_ENTER_DESKTOP_MODE = 38500;
    public static final int WM_SHELL_EXIT_DESKTOP_MODE = 38501;

    private EventLogTags() {
    }

    public static void writeWmShellDesktopModeTaskUpdate(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        EventLog.writeEvent(WM_SHELL_DESKTOP_MODE_TASK_UPDATE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static void writeWmShellEnterDesktopMode(int i, int i2) {
        EventLog.writeEvent(WM_SHELL_ENTER_DESKTOP_MODE, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static void writeWmShellExitDesktopMode(int i, int i2) {
        EventLog.writeEvent(WM_SHELL_EXIT_DESKTOP_MODE, Integer.valueOf(i), Integer.valueOf(i2));
    }
}
