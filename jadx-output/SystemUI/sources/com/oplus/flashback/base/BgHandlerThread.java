package com.oplus.flashback.base;

import android.os.Handler;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.OCDMessageQueue;
import com.oplus.dispatch.QueueAttr;
import com.oplus.dispatch.QueueManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BgHandlerThread extends OCDHandler {
    public static final OCDMessageQueue MESSAGE_QUEUE = QueueManager.messageQueueCreate("FB-BgThread", QueueAttr.QUEUE_BG_TIME, (DispatchQueue) null);
    public static BgHandlerThread sBgHandlerThread;

    public static BgHandlerThread getInstance() {
        BgHandlerThread bgHandlerThread;
        synchronized (BgHandlerThread.class) {
            try {
                if (sBgHandlerThread == null) {
                    sBgHandlerThread = new BgHandlerThread(MESSAGE_QUEUE);
                }
                bgHandlerThread = sBgHandlerThread;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bgHandlerThread;
    }

    public Handler getHandler() {
        OCDHandler oCDHandler;
        synchronized (BgHandlerThread.class) {
            oCDHandler = sBgHandlerThread;
        }
        return oCDHandler;
    }
}
