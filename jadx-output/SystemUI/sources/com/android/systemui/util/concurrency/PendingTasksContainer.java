package com.android.systemui.util.concurrency;

import android.os.Trace;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PendingTasksContainer {
    private volatile AtomicInteger pendingTasksCount = new AtomicInteger(0);
    private volatile AtomicReference<Runnable> completionCallback = new AtomicReference<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.concurrency.PendingTasksContainer$registerTask$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $name;
        public /* synthetic */ PendingTasksContainer this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable;
            Trace.endAsyncSection("PendingTasksContainer#" + this.$name, 0);
            if (this.this$0.pendingTasksCount.decrementAndGet() != 0 || (runnable = (Runnable) this.this$0.completionCallback.getAndSet(null)) == null) {
                return;
            }
            runnable.run();
        }
    }

    public final int getPendingCount() {
        return this.pendingTasksCount.get();
    }

    public final void onTasksComplete(Runnable runnable) {
        Runnable andSet;
        this.completionCallback.set(runnable);
        if (this.pendingTasksCount.get() != 0 || (andSet = this.completionCallback.getAndSet(null)) == null) {
            return;
        }
        andSet.run();
    }

    public final Runnable registerTask(String str) {
        this.pendingTasksCount.incrementAndGet();
        Trace.beginAsyncSection("PendingTasksContainer#" + str, 0);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$name = str;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final void reset() {
        this.completionCallback = new AtomicReference<>();
        this.pendingTasksCount = new AtomicInteger(0);
    }
}
