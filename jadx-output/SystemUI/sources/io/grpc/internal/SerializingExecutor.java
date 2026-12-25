package io.grpc.internal;

import java.lang.invoke.VarHandle;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SerializingExecutor implements Executor, Runnable {
    public Executor executor;
    public Queue runQueue;
    public volatile int runState;
    public static final Logger log = Logger.getLogger(SerializingExecutor.class.getName());
    public static final AtomicHelper atomicHelper = getAtomicHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class AtomicHelper {
        public abstract boolean runStateCompareAndSet(SerializingExecutor serializingExecutor);

        public abstract void runStateSet(SerializingExecutor serializingExecutor);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FieldUpdaterAtomicHelper extends AtomicHelper {
        public AtomicIntegerFieldUpdater runStateUpdater;

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final boolean runStateCompareAndSet(SerializingExecutor serializingExecutor) {
            return this.runStateUpdater.compareAndSet(serializingExecutor, 0, -1);
        }

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final void runStateSet(SerializingExecutor serializingExecutor) {
            this.runStateUpdater.set(serializingExecutor, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SynchronizedAtomicHelper extends AtomicHelper {
        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final boolean runStateCompareAndSet(SerializingExecutor serializingExecutor) {
            synchronized (serializingExecutor) {
                try {
                    if (serializingExecutor.runState != 0) {
                        return false;
                    }
                    serializingExecutor.runState = -1;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.grpc.internal.SerializingExecutor.AtomicHelper
        public final void runStateSet(SerializingExecutor serializingExecutor) {
            synchronized (serializingExecutor) {
                serializingExecutor.runState = 0;
            }
        }
    }

    private static AtomicHelper getAtomicHelper() {
        try {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(SerializingExecutor.class, "runState");
            FieldUpdaterAtomicHelper fieldUpdaterAtomicHelper = new FieldUpdaterAtomicHelper();
            fieldUpdaterAtomicHelper.runStateUpdater = atomicIntegerFieldUpdaterNewUpdater;
            VarHandle.storeStoreFence();
            return fieldUpdaterAtomicHelper;
        } catch (Throwable th) {
            log.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            return new SynchronizedAtomicHelper();
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Queue queue = this.runQueue;
        runnable.getClass();
        queue.add(runnable);
        schedule(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        try {
            Executor executor = this.executor;
            while (executor == this.executor && (runnable = (Runnable) ((ConcurrentLinkedQueue) this.runQueue).poll()) != null) {
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    log.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e);
                }
            }
            atomicHelper.runStateSet(this);
            if (this.runQueue.isEmpty()) {
                return;
            }
            schedule(null);
        } catch (Throwable th) {
            atomicHelper.runStateSet(this);
            throw th;
        }
    }

    public final void schedule(Runnable runnable) {
        if (atomicHelper.runStateCompareAndSet(this)) {
            try {
                this.executor.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.runQueue.remove(runnable);
                }
                atomicHelper.runStateSet(this);
                throw th;
            }
        }
    }

    public void setExecutor(Executor executor) {
        executor.getClass();
        this.executor = executor;
    }
}
