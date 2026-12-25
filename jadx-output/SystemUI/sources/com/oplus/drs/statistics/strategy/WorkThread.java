package com.oplus.drs.statistics.strategy;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import com.oplus.drs.statistics.strategy.ChattyEventTracker;
import com.oplus.drs.statistics.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WorkThread extends HandlerThread {
    public Handler mHandler;
    public List mPendingTaskList;
    public SparseArray mPendingTaskMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PendingTask {
        public long delayMillis;
        public ChattyEventTracker.AnonymousClass2 runnable;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class SingletonHolder {
        public static final WorkThread INSTANCE;

        static {
            WorkThread workThread = new WorkThread("OplusTrack-thread");
            workThread.mPendingTaskList = new ArrayList();
            workThread.mPendingTaskMap = new SparseArray();
            workThread.start();
            VarHandle.storeStoreFence();
            INSTANCE = workThread;
        }
    }

    public static void execute(Runnable runnable) {
        WorkThread workThread = getInstance();
        synchronized (workThread) {
            try {
                Handler handler = workThread.mHandler;
                if (handler != null) {
                    handler.post(runnable);
                } else {
                    workThread.mPendingTaskList.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static WorkThread getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        super.onLooperPrepared();
        Looper looper = getLooper();
        if (looper == null) {
            LogUtil.e("WorkThread", "onLooperPrepared, but looper is null");
            return;
        }
        synchronized (this) {
            try {
                this.mHandler = new Handler(looper);
                Iterator it = this.mPendingTaskList.iterator();
                while (it.hasNext()) {
                    this.mHandler.post((Runnable) it.next());
                }
                this.mPendingTaskList.clear();
                int i = 0;
                while (true) {
                    int size = this.mPendingTaskMap.size();
                    SparseArray sparseArray = this.mPendingTaskMap;
                    if (i < size) {
                        PendingTask pendingTask = (PendingTask) sparseArray.valueAt(i);
                        this.mHandler.postDelayed(pendingTask.runnable, pendingTask.delayMillis);
                        i++;
                    } else {
                        sparseArray.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
