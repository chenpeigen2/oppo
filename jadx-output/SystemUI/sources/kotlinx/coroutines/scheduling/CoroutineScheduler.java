package kotlinx.coroutines.scheduling;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    public static final Companion Companion = new Companion();
    public static final Symbol NOT_IN_STACK = new Symbol("NOT_IN_STACK");
    private final AtomicBoolean _isTerminated;
    private final AtomicLong controlState;
    public final int corePoolSize;
    public final GlobalQueue globalBlockingQueue;
    public final GlobalQueue globalCpuQueue;
    public final long idleWorkerKeepAliveNs;
    public final int maxPoolSize;
    private final AtomicLong parkedWorkersStack;
    public final String schedulerName;
    public final ResizableAtomicArray workers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Worker extends Thread {
        private volatile int indexInArray;
        public final WorkQueue localQueue;
        public boolean mayHaveLocalTasks;
        public long minDelayUntilStealableTaskNs;
        private volatile Object nextParkedWorker;
        public int rngState;
        public WorkerState state;
        private final Ref$ObjectRef<Task> stolenTask;
        public long terminationDeadline;
        private final AtomicInt workerCtl;

        public Worker(int i) {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.class.getClassLoader());
            this.localQueue = new WorkQueue();
            this.stolenTask = new Ref$ObjectRef<>();
            this.state = WorkerState.DORMANT;
            this.workerCtl = AtomicFU.atomic(0);
            this.nextParkedWorker = CoroutineScheduler.NOT_IN_STACK;
            int iNanoTime = (int) System.nanoTime();
            this.rngState = iNanoTime == 0 ? 42 : iNanoTime;
            setIndexInArray(i);
        }

        public final Task findTask(boolean z) {
            Task taskPollGlobalQueues;
            Task taskPollGlobalQueues2;
            long value;
            if (this.state != WorkerState.CPU_ACQUIRED) {
                CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                AtomicLong atomicLong = coroutineScheduler.controlState;
                do {
                    value = atomicLong.getValue();
                    if (((int) ((9223367638808264704L & value) >> 42)) == 0) {
                        Task taskPollBlocking = this.localQueue.pollBlocking();
                        return (taskPollBlocking == null && (taskPollBlocking = (Task) CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull()) == null) ? trySteal(1) : taskPollBlocking;
                    }
                } while (!coroutineScheduler.controlState.compareAndSet(value, value - 4398046511104L));
                this.state = WorkerState.CPU_ACQUIRED;
            }
            if (z) {
                boolean z2 = nextInt(CoroutineScheduler.this.corePoolSize * 2) == 0;
                if (z2 && (taskPollGlobalQueues2 = pollGlobalQueues()) != null) {
                    return taskPollGlobalQueues2;
                }
                Task taskPoll = this.localQueue.poll();
                if (taskPoll != null) {
                    return taskPoll;
                }
                if (!z2 && (taskPollGlobalQueues = pollGlobalQueues()) != null) {
                    return taskPollGlobalQueues;
                }
            } else {
                Task taskPollGlobalQueues3 = pollGlobalQueues();
                if (taskPollGlobalQueues3 != null) {
                    return taskPollGlobalQueues3;
                }
            }
            return trySteal(3);
        }

        public final int getIndexInArray() {
            return this.indexInArray;
        }

        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        public final CoroutineScheduler getScheduler() {
            return CoroutineScheduler.this;
        }

        public final AtomicInt getWorkerCtl() {
            return this.workerCtl;
        }

        public final int nextInt(int i) {
            int i2 = this.rngState;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.rngState = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
        }

        public final Task pollGlobalQueues() {
            int iNextInt = nextInt(2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            if (iNextInt == 0) {
                Task task = (Task) coroutineScheduler.globalCpuQueue.removeFirstOrNull();
                return task != null ? task : (Task) CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
            }
            Task task2 = (Task) coroutineScheduler.globalBlockingQueue.removeFirstOrNull();
            return task2 != null ? task2 : (Task) CoroutineScheduler.this.globalCpuQueue.removeFirstOrNull();
        }

        /* JADX WARN: Code restructure failed: missing block: B:94:0x0002, code lost:
        
            continue;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 319
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.run():void");
        }

        public final void setIndexInArray(int i) {
            setName(CoroutineScheduler.this.schedulerName + "-worker-" + (i == 0 ? "TERMINATED" : String.valueOf(i)));
            this.indexInArray = i;
        }

        public final void setNextParkedWorker(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean tryReleaseCpu(WorkerState workerState) {
            WorkerState workerState2 = this.state;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.this.controlState.addAndGet(4398046511104L);
            }
            if (workerState2 != workerState) {
                this.state = workerState;
            }
            return z;
        }

        public final Task trySteal(int i) {
            int value = (int) (CoroutineScheduler.this.controlState.getValue() & 2097151);
            if (value < 2) {
                return null;
            }
            int iNextInt = nextInt(value);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i2 = 0; i2 < value; i2++) {
                iNextInt++;
                if (iNextInt > value) {
                    iNextInt = 1;
                }
                Worker worker = (Worker) coroutineScheduler.workers.get(iNextInt);
                if (worker != null && worker != this) {
                    long jTrySteal = worker.localQueue.trySteal(i, this.stolenTask);
                    if (jTrySteal == -1) {
                        Ref$ObjectRef<Task> ref$ObjectRef = this.stolenTask;
                        Task task = ref$ObjectRef.element;
                        ref$ObjectRef.element = null;
                        return task;
                    }
                    if (jTrySteal > 0) {
                        jMin = Math.min(jMin, jTrySteal);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.minDelayUntilStealableTaskNs = jMin;
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class WorkerState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WorkerState[] $VALUES;
        public static final WorkerState BLOCKING;
        public static final WorkerState CPU_ACQUIRED;
        public static final WorkerState DORMANT;
        public static final WorkerState PARKING;
        public static final WorkerState TERMINATED;

        static {
            WorkerState workerState = new WorkerState("CPU_ACQUIRED", 0);
            CPU_ACQUIRED = workerState;
            WorkerState workerState2 = new WorkerState("BLOCKING", 1);
            BLOCKING = workerState2;
            WorkerState workerState3 = new WorkerState("PARKING", 2);
            PARKING = workerState3;
            WorkerState workerState4 = new WorkerState("DORMANT", 3);
            DORMANT = workerState4;
            WorkerState workerState5 = new WorkerState("TERMINATED", 4);
            TERMINATED = workerState5;
            WorkerState[] workerStateArr = {workerState, workerState2, workerState3, workerState4, workerState5};
            $VALUES = workerStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(workerStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static WorkerState valueOf(String str) {
            return (WorkerState) Enum.valueOf(WorkerState.class, str);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) $VALUES.clone();
        }
    }

    public CoroutineScheduler(int i, int i2, long j, String str) {
        this.corePoolSize = i;
        this.maxPoolSize = i2;
        this.idleWorkerKeepAliveNs = j;
        this.schedulerName = str;
        if (i < 1) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.globalCpuQueue = new GlobalQueue();
        this.globalBlockingQueue = new GlobalQueue();
        this.parkedWorkersStack = AtomicFU.atomic(0L);
        this.workers = new ResizableAtomicArray((i + 1) * 2);
        this.controlState = AtomicFU.atomic(i << 42);
        this._isTerminated = AtomicFU.atomic(false);
    }

    public static /* synthetic */ void dispatch$default(CoroutineScheduler coroutineScheduler, Runnable runnable, int i) {
        coroutineScheduler.dispatch(runnable, false, (i & 4) == 0);
    }

    private final int getAvailableCpuPermits() {
        return (int) ((this.controlState.getValue() & 9223367638808264704L) >> 42);
    }

    private final int getCreatedWorkers() {
        return (int) (this.controlState.getValue() & 2097151);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            kotlinx.atomicfu.AtomicBoolean r0 = r8._isTerminated
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof kotlinx.coroutines.scheduling.CoroutineScheduler.Worker
            r3 = 0
            if (r1 == 0) goto L17
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r0 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L20
            kotlinx.coroutines.scheduling.CoroutineScheduler r1 = kotlinx.coroutines.scheduling.CoroutineScheduler.this
            if (r1 == r8) goto L1f
            goto L20
        L1f:
            r3 = r0
        L20:
            kotlinx.coroutines.internal.ResizableAtomicArray r0 = r8.workers
            monitor-enter(r0)
            kotlinx.atomicfu.AtomicLong r1 = r8.controlState     // Catch: java.lang.Throwable -> L9a
            long r4 = r1.getValue()     // Catch: java.lang.Throwable -> L9a
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r1 = (int) r4
            monitor-exit(r0)
            if (r2 > r1) goto L5c
            r0 = r2
        L32:
            kotlinx.coroutines.internal.ResizableAtomicArray r4 = r8.workers
            java.lang.Object r4 = r4.get(r0)
            r4.getClass()
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r4 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r4
            if (r4 == r3) goto L57
        L3f:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L50
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r5 = 10000(0x2710, double:4.9407E-320)
            r4.join(r5)
            goto L3f
        L50:
            kotlinx.coroutines.scheduling.WorkQueue r4 = r4.localQueue
            kotlinx.coroutines.scheduling.GlobalQueue r5 = r8.globalBlockingQueue
            r4.offloadAllWorkTo(r5)
        L57:
            if (r0 == r1) goto L5c
            int r0 = r0 + 1
            goto L32
        L5c:
            kotlinx.coroutines.scheduling.GlobalQueue r0 = r8.globalBlockingQueue
            r0.close()
            kotlinx.coroutines.scheduling.GlobalQueue r0 = r8.globalCpuQueue
            r0.close()
        L66:
            if (r3 == 0) goto L6e
            kotlinx.coroutines.scheduling.Task r0 = r3.findTask(r2)
            if (r0 != 0) goto L96
        L6e:
            kotlinx.coroutines.scheduling.GlobalQueue r0 = r8.globalCpuQueue
            java.lang.Object r0 = r0.removeFirstOrNull()
            kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
            if (r0 != 0) goto L96
            kotlinx.coroutines.scheduling.GlobalQueue r0 = r8.globalBlockingQueue
            java.lang.Object r0 = r0.removeFirstOrNull()
            kotlinx.coroutines.scheduling.Task r0 = (kotlinx.coroutines.scheduling.Task) r0
            if (r0 != 0) goto L96
            if (r3 == 0) goto L89
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            r3.tryReleaseCpu(r0)
        L89:
            kotlinx.atomicfu.AtomicLong r0 = r8.parkedWorkersStack
            r1 = 0
            r0.setValue(r1)
            kotlinx.atomicfu.AtomicLong r8 = r8.controlState
            r8.setValue(r1)
            return
        L96:
            r8.runSafely(r0)
            goto L66
        L9a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.close():void");
    }

    public final int createNewWorker() {
        synchronized (this.workers) {
            try {
                if (this._isTerminated.getValue()) {
                    return -1;
                }
                long value = this.controlState.getValue();
                int i = (int) (value & 2097151);
                int i2 = i - ((int) ((value & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.corePoolSize) {
                    return 0;
                }
                if (i >= this.maxPoolSize) {
                    return 0;
                }
                int value2 = ((int) (this.controlState.getValue() & 2097151)) + 1;
                if (value2 <= 0 || this.workers.get(value2) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Worker worker = new Worker(value2);
                this.workers.setSynchronized(value2, worker);
                if (value2 != ((int) (2097151 & this.controlState.incrementAndGet()))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i3 = i2 + 1;
                worker.start();
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Task createTask(Runnable runnable, boolean z) {
        ((NanoTimeSource) TasksKt.schedulerTimeSource).getClass();
        long jNanoTime = System.nanoTime();
        if (!(runnable instanceof Task)) {
            return TasksKt.asTask(runnable, jNanoTime, z);
        }
        Task task = (Task) runnable;
        task.submissionTime = jNanoTime;
        task.taskContext = z;
        return task;
    }

    public final void dispatch(Runnable runnable, boolean z, boolean z2) {
        WorkerState workerState;
        Task taskCreateTask = createTask(runnable, z);
        boolean z3 = taskCreateTask.taskContext;
        long jAddAndGet = z3 ? this.controlState.addAndGet(2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        Worker worker = null;
        Worker worker2 = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
        if (worker2 != null && CoroutineScheduler.this == this) {
            worker = worker2;
        }
        if (worker != null && (workerState = worker.state) != WorkerState.TERMINATED && (taskCreateTask.taskContext || workerState != WorkerState.BLOCKING)) {
            worker.mayHaveLocalTasks = true;
            taskCreateTask = worker.localQueue.add(taskCreateTask, z2);
        }
        if (taskCreateTask != null) {
            if (!(taskCreateTask.taskContext ? this.globalBlockingQueue.addLast(taskCreateTask) : this.globalCpuQueue.addLast(taskCreateTask))) {
                throw new RejectedExecutionException(Bundler$$ExternalSyntheticOutline0.m(this.schedulerName, " was terminated"));
            }
        }
        if (!z3) {
            signalCpuWork();
        } else {
            if (tryUnpark() || tryCreateWorker(jAddAndGet)) {
                return;
            }
            tryUnpark();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        dispatch$default(this, runnable, 6);
    }

    public final boolean isTerminated() {
        return this._isTerminated.getValue();
    }

    public final boolean parkedWorkersStackPush(Worker worker) {
        long value;
        int indexInArray;
        if (worker.getNextParkedWorker() != NOT_IN_STACK) {
            return false;
        }
        AtomicLong atomicLong = this.parkedWorkersStack;
        do {
            value = atomicLong.getValue();
            indexInArray = worker.getIndexInArray();
            worker.setNextParkedWorker(this.workers.get((int) (2097151 & value)));
        } while (!this.parkedWorkersStack.compareAndSet(value, ((2097152 + value) & (-2097152)) | indexInArray));
        return true;
    }

    public final void parkedWorkersStackTopUpdate(Worker worker, int i, int i2) {
        AtomicLong atomicLong = this.parkedWorkersStack;
        while (true) {
            long value = atomicLong.getValue();
            int i3 = (int) (2097151 & value);
            long j = (2097152 + value) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object nextParkedWorker = worker.getNextParkedWorker();
                    while (true) {
                        if (nextParkedWorker == NOT_IN_STACK) {
                            i3 = -1;
                            break;
                        }
                        if (nextParkedWorker == null) {
                            i3 = 0;
                            break;
                        }
                        Worker worker2 = (Worker) nextParkedWorker;
                        int indexInArray = worker2.getIndexInArray();
                        if (indexInArray != 0) {
                            i3 = indexInArray;
                            break;
                        }
                        nextParkedWorker = worker2.getNextParkedWorker();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0 && this.parkedWorkersStack.compareAndSet(value, j | i3)) {
                return;
            }
        }
    }

    public final void runSafely(Task task) {
        try {
            task.run();
        } catch (Throwable th) {
            Thread threadCurrentThread = Thread.currentThread();
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
        }
    }

    public final void signalCpuWork() {
        if (tryUnpark() || tryCreateWorker(this.controlState.getValue())) {
            return;
        }
        tryUnpark();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iCurrentLength = this.workers.currentLength();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iCurrentLength; i6++) {
            Worker worker = (Worker) this.workers.get(i6);
            if (worker != null) {
                int size$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = worker.localQueue.getSize$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                int iOrdinal = worker.state.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    arrayList.add(size$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host + "c");
                } else if (iOrdinal == 1) {
                    i2++;
                    arrayList.add(size$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host + HangViewsConstants.JSON_ITEM_BLACK);
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (size$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host > 0) {
                        arrayList.add(size$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host + HangViewsConstants.JSON_ITEM_INTERVAL);
                    }
                } else {
                    if (iOrdinal != 4) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long value = this.controlState.getValue();
        String str = this.schedulerName;
        String hexAddress = DebugStringsKt.getHexAddress(this);
        int i7 = this.corePoolSize;
        int i8 = this.maxPoolSize;
        int size = this.globalCpuQueue.getSize();
        int size2 = this.globalBlockingQueue.getSize();
        int i9 = (int) (value & 2097151);
        int i10 = (int) ((value & 4398044413952L) >> 21);
        int i11 = this.corePoolSize - ((int) ((value & 9223367638808264704L) >> 42));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("@");
        sb.append(hexAddress);
        sb.append("[Pool Size {core = ");
        sb.append(i7);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i8, i, ", max = ", "}, Worker States {CPU = ", sb);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i2, i3, ", blocking = ", ", parked = ", sb);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i4, i5, ", dormant = ", ", terminated = ", sb);
        sb.append("}, running workers queues = ");
        sb.append(arrayList);
        sb.append(", global CPU queue size = ");
        sb.append(size);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(size2, i9, ", global blocking queue size = ", ", Control State {created workers= ", sb);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i10, i11, ", blocking tasks = ", ", CPUs acquired = ", sb);
        sb.append("}]");
        return sb.toString();
    }

    public final boolean tryCreateWorker(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        if (i < this.corePoolSize) {
            int iCreateNewWorker = createNewWorker();
            if (iCreateNewWorker == 1 && this.corePoolSize > 1) {
                createNewWorker();
            }
            if (iCreateNewWorker > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean tryUnpark() {
        Worker worker;
        Symbol symbol;
        int indexInArray;
        do {
            AtomicLong atomicLong = this.parkedWorkersStack;
            while (true) {
                long value = atomicLong.getValue();
                worker = (Worker) this.workers.get((int) (2097151 & value));
                if (worker != null) {
                    long j = (2097152 + value) & (-2097152);
                    Object nextParkedWorker = worker.getNextParkedWorker();
                    while (true) {
                        symbol = NOT_IN_STACK;
                        if (nextParkedWorker == symbol) {
                            indexInArray = -1;
                            break;
                        }
                        if (nextParkedWorker == null) {
                            indexInArray = 0;
                            break;
                        }
                        Worker worker2 = (Worker) nextParkedWorker;
                        indexInArray = worker2.getIndexInArray();
                        if (indexInArray != 0) {
                            break;
                        }
                        nextParkedWorker = worker2.getNextParkedWorker();
                    }
                    if (indexInArray >= 0 && this.parkedWorkersStack.compareAndSet(value, j | indexInArray)) {
                        worker.setNextParkedWorker(symbol);
                        break;
                    }
                } else {
                    worker = null;
                    break;
                }
            }
            if (worker == null) {
                return false;
            }
        } while (!worker.getWorkerCtl().compareAndSet(-1, 0));
        LockSupport.unpark(worker);
        return true;
    }
}
