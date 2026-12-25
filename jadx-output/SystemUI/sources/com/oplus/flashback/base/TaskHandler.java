package com.oplus.flashback.base;

import android.os.Message;
import com.oplus.dispatch.OCDHandler;
import com.oplus.flashback.utils.LogUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TaskHandler extends OCDHandler {
    public AtomicLong mCycleTimeInMs;
    public volatile boolean mPausing;
    public String mQueueName;
    public static final List TASK_QUEUE = new ArrayList();
    public static final Object QUEUE_LOCK = new Object();

    public final void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.what == 100) {
            LogUtils.d("TaskHandler", "handleMessage mPausing: " + this.mPausing + " mCycleTimeInMs: " + this.mCycleTimeInMs);
            if (hasMessages(100)) {
                removeMessages(100);
            }
            if (this.mPausing) {
                return;
            }
            sendEmptyMessageDelayed(100, this.mCycleTimeInMs.get());
            synchronized (QUEUE_LOCK) {
                try {
                    Iterator it = TASK_QUEUE.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) ((Function) it.next()).apply(this.mQueueName)).booleanValue()) {
                            LogUtils.d("TaskHandler", "executeTask to remove task !");
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void pause(boolean z) {
        this.mPausing = z;
        if (this.mPausing) {
            removeMessages(100);
        } else {
            sendEmptyMessage(100);
        }
        LogUtils.d("TaskHandler", "pause mPausing: " + this.mPausing);
    }

    public void setCycleTime(long j) {
        if (j <= 0) {
            return;
        }
        this.mCycleTimeInMs.set(j);
    }
}
