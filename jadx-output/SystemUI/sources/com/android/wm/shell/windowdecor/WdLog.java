package com.android.wm.shell.windowdecor;

import android.os.SystemProperties;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WdLog {
    private static final boolean DEBUG_MOTION_EVENTS = SystemProperties.getBoolean("persist.wm.debug.window_decoration_motion_events_debug", false);

    public static final void logD(String str, int i, String str2, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        Integer numValueOf = Integer.valueOf(i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        ProtoLog.d(shellProtoLogGroup, "%s: (taskId=%d) %s", new Object[]{str, numValueOf, String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))});
    }

    public static final void motionEventLogD(String str, int i, String str2, Object... objArr) {
        if (DEBUG_MOTION_EVENTS) {
            logD(str, i, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public static final void motionEventLogD(String str, String str2, Object... objArr) {
        if (DEBUG_MOTION_EVENTS) {
            logD(str, str2, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public static final void logD(String str, String str2, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        if (objArr.length != 0) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }
        ProtoLog.d(shellProtoLogGroup, "%s: %s", new Object[]{str, str2});
    }
}
