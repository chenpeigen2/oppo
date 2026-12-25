package androidx.core.provider;

import android.os.Process;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RequestExecutor$DefaultThreadFactory implements ThreadFactory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProcessPriorityThread extends Thread {
        public int mPriority;

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(this.mPriority);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ProcessPriorityThread processPriorityThread = new ProcessPriorityThread(runnable, "fonts-androidx");
        processPriorityThread.mPriority = 10;
        VarHandle.storeStoreFence();
        return processPriorityThread;
    }
}
