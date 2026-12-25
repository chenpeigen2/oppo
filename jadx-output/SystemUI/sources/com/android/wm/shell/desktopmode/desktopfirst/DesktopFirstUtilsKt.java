package com.android.wm.shell.desktopmode.desktopfirst;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.window.DisplayAreaInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopFirstUtilsKt {
    public static final int DESKTOP_FIRST_DISPLAY_WINDOWING_MODE = 5;
    public static final int TOUCH_FIRST_DISPLAY_WINDOWING_MODE = 1;

    public static final boolean isDisplayDesktopFirst(RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, int i) {
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        DisplayAreaInfo displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo != null && (configuration = displayAreaInfo.configuration) != null && (windowConfiguration = configuration.windowConfiguration) != null) {
            return windowConfiguration.getWindowingMode() == 5;
        }
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "isDisplayDesktopFirst display=%d not found", new Object[]{Integer.valueOf(i)});
        return false;
    }
}
