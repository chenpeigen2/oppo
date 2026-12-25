package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WorkQueue {
    private final AtomicReferenceArray<Task> buffer = new AtomicReferenceArray<>(128);
    private final AtomicRef lastScheduledTask = AtomicFU.atomic((Object) null);
    private final AtomicInt producerIndex = AtomicFU.atomic(0);
    private final AtomicInt consumerIndex = AtomicFU.atomic(0);
    private final AtomicInt blockingTasksInBuffer = AtomicFU.atomic(0);

    private final int getBufferSize() {
        return this.producerIndex.getValue() - this.consumerIndex.getValue();
    }

    public final Task add(Task task, boolean z) {
        if (z) {
            return addLast(task);
        }
        Task task2 = (Task) this.lastScheduledTask.getAndSet(task);
        if (task2 == null) {
            return null;
        }
        return addLast(task2);
    }

    public final Task addLast(Task task) {
        if (getBufferSize() == 127) {
            return task;
        }
        if (task.taskContext) {
            this.blockingTasksInBuffer.incrementAndGet();
        }
        int value = this.producerIndex.getValue() & 127;
        while (this.buffer.get(value) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(value, task);
        this.producerIndex.incrementAndGet();
        return null;
    }

    public final int getSize$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        Object value = this.lastScheduledTask.getValue();
        int bufferSize = getBufferSize();
        return value != null ? bufferSize + 1 : bufferSize;
    }

    public final void offloadAllWorkTo(GlobalQueue globalQueue) {
        Task task = (Task) this.lastScheduledTask.getAndSet(null);
        if (task != null) {
            globalQueue.addLast(task);
        }
        while (true) {
            Task taskPollBuffer = pollBuffer();
            if (taskPollBuffer == null) {
                return;
            } else {
                globalQueue.addLast(taskPollBuffer);
            }
        }
    }

    public final Task poll() {
        Task task = (Task) this.lastScheduledTask.getAndSet(null);
        return task == null ? pollBuffer() : task;
    }

    public final Task pollBlocking() {
        return pollWithExclusiveMode(true);
    }

    public final Task pollBuffer() {
        Task andSet;
        while (true) {
            int value = this.consumerIndex.getValue();
            if (value - this.producerIndex.getValue() == 0) {
                return null;
            }
            int i = value & 127;
            if (this.consumerIndex.compareAndSet(value, value + 1) && (andSet = this.buffer.getAndSet(i, null)) != null) {
                if (andSet.taskContext) {
                    this.blockingTasksInBuffer.decrementAndGet();
                }
                return andSet;
            }
        }
    }

    public final Task pollCpu() {
        return pollWithExclusiveMode(false);
    }

    public final Task pollWithExclusiveMode(boolean z) {
        Task task;
        do {
            task = (Task) this.lastScheduledTask.getValue();
            if (task == null || task.taskContext != z) {
                int value = this.consumerIndex.getValue();
                int value2 = this.producerIndex.getValue();
                while (value != value2 && (!z || this.blockingTasksInBuffer.getValue() != 0)) {
                    value2--;
                    Task taskTryExtractFromTheMiddle = tryExtractFromTheMiddle(value2, z);
                    if (taskTryExtractFromTheMiddle != null) {
                        return taskTryExtractFromTheMiddle;
                    }
                }
                return null;
            }
        } while (!this.lastScheduledTask.compareAndSet(task, null));
        return task;
    }

    public final Task tryExtractFromTheMiddle(int i, boolean z) {
        int i2 = i & 127;
        Task task = this.buffer.get(i2);
        if (task == null || task.taskContext != z || !this.buffer.compareAndSet(i2, task, null)) {
            return null;
        }
        if (z) {
            this.blockingTasksInBuffer.decrementAndGet();
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object, kotlinx.coroutines.scheduling.Task] */
    /* JADX WARN: Type inference failed for: r0v11, types: [kotlinx.coroutines.scheduling.Task] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.coroutines.scheduling.Task] */
    public final long trySteal(int i, Ref$ObjectRef<Task> ref$ObjectRef) {
        T tTryExtractFromTheMiddle;
        ?? r0;
        if (i == 3) {
            tTryExtractFromTheMiddle = pollBuffer();
        } else {
            int value = this.consumerIndex.getValue();
            int value2 = this.producerIndex.getValue();
            boolean z = i == 1;
            while (value != value2 && (!z || this.blockingTasksInBuffer.getValue() != 0)) {
                int i2 = value + 1;
                tTryExtractFromTheMiddle = tryExtractFromTheMiddle(value, z);
                if (tTryExtractFromTheMiddle != 0) {
                    break;
                }
                value = i2;
            }
            tTryExtractFromTheMiddle = 0;
        }
        if (tTryExtractFromTheMiddle != 0) {
            ref$ObjectRef.element = tTryExtractFromTheMiddle;
            return -1L;
        }
        do {
            r0 = (Task) this.lastScheduledTask.getValue();
            if (r0 == 0) {
                return -2L;
            }
            if (((r0.taskContext ? 1 : 2) & i) == 0) {
                return -2L;
            }
            ((NanoTimeSource) TasksKt.schedulerTimeSource).getClass();
            long jNanoTime = System.nanoTime() - r0.submissionTime;
            long j = TasksKt.WORK_STEALING_TIME_RESOLUTION_NS;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
        } while (!this.lastScheduledTask.compareAndSet(r0, null));
        ref$ObjectRef.element = r0;
        return -1L;
    }
}
