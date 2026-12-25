package com.oplus.systemui.aod.aodclock.util;

import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDExecutor;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.QueueAttr;
import com.oplus.dispatch.QueueManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AodThreadUtil {
    public static final OCDExecutor sExecutor;
    public static final OCDHandler sWorkHandler;

    static {
        QueueAttr queueAttr = QueueAttr.QUEUE_SERIAL_TIME;
        sExecutor = new OCDExecutor(QueueManager.queueCreate("AodWorkerSerialQueue", queueAttr));
        sWorkHandler = new OCDHandler(QueueManager.messageQueueCreate("AodWorkerQueue", queueAttr, (DispatchQueue) null));
    }

    public static Executor getWorkExecutor() {
        return sExecutor;
    }

    public static OCDHandler getsWorkHandler() {
        return sWorkHandler;
    }

    public static void removeCallbacksInWorkThread(Runnable runnable) {
        sWorkHandler.removeCallbacks(runnable);
    }

    public static void runOnWorkThread(Runnable runnable) {
        OCDHandler oCDHandler = sWorkHandler;
        if (KeyguardThreadUtil.canRunOnCurrentThread(oCDHandler)) {
            runnable.run();
        } else {
            oCDHandler.post(runnable);
        }
    }

    public static void runOnWorkThreadAtFront(Runnable runnable) {
        OCDHandler oCDHandler = sWorkHandler;
        if (KeyguardThreadUtil.canRunOnCurrentThread(oCDHandler)) {
            runnable.run();
        } else {
            oCDHandler.postAtFrontOfQueue(runnable);
        }
    }
}
