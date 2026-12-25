package com.android.wm.shell;

import android.os.Handler;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ShellBackgroundThread {
    private static ShellExecutor sExecutor;
    private static Handler sHandler;

    public static ShellExecutor getExecutor() {
        ShellExecutor shellExecutor;
        synchronized (ShellBackgroundThread.class) {
            shellExecutor = sExecutor;
        }
        return shellExecutor;
    }

    public static Handler getHandler() {
        Handler handler;
        synchronized (ShellBackgroundThread.class) {
            handler = sHandler;
        }
        return handler;
    }

    public static void inject(Handler handler) {
        if (handler == null) {
            return;
        }
        sHandler = handler;
        sExecutor = new HandlerExecutor(handler);
    }
}
