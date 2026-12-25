package com.android.wm.shell;

import android.os.Handler;
import android.os.HandlerThread;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ShellAnimThread {
    private static int mTid;
    private static ShellExecutor sExecutor;
    private static Handler sHandler;

    public static ShellExecutor getExecutor() {
        ShellExecutor shellExecutor;
        synchronized (ShellAnimThread.class) {
            shellExecutor = sExecutor;
        }
        return shellExecutor;
    }

    public static Handler getHandler() {
        Handler handler;
        synchronized (ShellAnimThread.class) {
            handler = sHandler;
        }
        return handler;
    }

    public static int getTid() {
        return mTid;
    }

    public static void inject(Handler handler) {
        if (handler == null) {
            return;
        }
        sHandler = handler;
        sExecutor = new HandlerExecutor(handler);
    }

    public static void inject(HandlerThread handlerThread) {
        if (handlerThread == null) {
            return;
        }
        mTid = handlerThread.getThreadId();
    }
}
