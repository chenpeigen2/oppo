package com.oplus.systemui.plugins.qs.util;

import android.os.Handler;
import android.os.Looper;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.OCDMessageQueue;
import com.oplus.dispatch.QueueAttr;
import com.oplus.dispatch.QueueManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class QSThreadUtil {
    public static final Handler sMainHandler;
    public static final OCDHandler sWorkHandler;
    public static final OCDMessageQueue sWorkThread;

    static {
        OCDMessageQueue oCDMessageQueueMessageQueueCreate = QueueManager.messageQueueCreate("QSThreadUtil", QueueAttr.QUEUE_SERIAL_TIME, (DispatchQueue) null);
        sWorkThread = oCDMessageQueueMessageQueueCreate;
        sWorkHandler = new OCDHandler(oCDMessageQueueMessageQueueCreate);
        sMainHandler = new Handler(Looper.getMainLooper());
    }

    public static Handler getMainHandler() {
        return sMainHandler;
    }

    public static Looper getMainLooper() {
        return sMainHandler.getLooper();
    }

    public static Handler getWorkHandler() {
        return sWorkHandler;
    }

    public static void runOnUiThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            sMainHandler.post(runnable);
        }
    }

    public static void runOnWorkThread(Runnable runnable) {
        if (OCDMessageQueue.getCurrentThreadOCDMessageQueue() == sWorkThread) {
            runnable.run();
        } else {
            sWorkHandler.post(runnable);
        }
    }
}
