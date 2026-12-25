package com.android.wm.shell.desktopmode;

import android.window.RemoteTransition;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTransitionUtils {
    public static final DesktopTransitionUtils INSTANCE = new DesktopTransitionUtils();

    private DesktopTransitionUtils() {
    }

    public final int getToFrontTransitionTypeOrNone(RemoteTransition remoteTransition) {
        if (remoteTransition != null) {
            return 3;
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopTransitionUtils: RemoteTransition is null", new Object[0]);
        return 0;
    }
}
