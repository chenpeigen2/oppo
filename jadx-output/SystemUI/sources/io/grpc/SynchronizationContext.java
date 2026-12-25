package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.RetryingNameResolver;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynchronizationContext implements Executor {
    public AtomicReference drainingThread;
    public Queue queue;
    public ManagedChannelImpl.AnonymousClass2 uncaughtExceptionHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.SynchronizationContext$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SynchronizationContext this$0;
        public /* synthetic */ ManagedRunnable val$runnable;
        public /* synthetic */ RetryingNameResolver.DelayedNameResolverRefresh val$task;

        @Override // java.lang.Runnable
        public final void run() {
            SynchronizationContext synchronizationContext = this.this$0;
            synchronizationContext.executeLater(this.val$runnable);
            synchronizationContext.drain();
        }

        public final String toString() {
            return this.val$task.toString() + "(scheduled in SynchronizationContext)";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ManagedRunnable implements Runnable {
        public boolean hasStarted;
        public boolean isCancelled;
        public RetryingNameResolver.DelayedNameResolverRefresh task;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.isCancelled) {
                return;
            }
            this.hasStarted = true;
            this.task.run();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScheduledHandle {
        public ScheduledFuture future;
        public ManagedRunnable runnable;
    }

    public final void drain() {
        while (this.drainingThread.compareAndSet(null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnable = (Runnable) ((ConcurrentLinkedQueue) this.queue).poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        this.uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    this.drainingThread.set(null);
                    throw th2;
                }
            }
            this.drainingThread.set(null);
            if (this.queue.isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        executeLater(runnable);
        drain();
    }

    public final void executeLater(Runnable runnable) {
        Queue queue = this.queue;
        runnable.getClass();
        queue.add(runnable);
    }

    public final void throwIfNotInThisSynchronizationContext() {
        Preconditions.checkState(Thread.currentThread() == this.drainingThread.get(), "Not called from the SynchronizationContext");
    }
}
