package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.SystemPropsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class TasksKt {
    public static final int CORE_POOL_SIZE;
    public static final long IDLE_WORKER_KEEP_ALIVE_NS;
    public static final int MAX_POOL_SIZE;
    public static SchedulerTimeSource schedulerTimeSource;
    public static final String DEFAULT_SCHEDULER_NAME = SystemPropsKt.systemProp("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long WORK_STEALING_TIME_RESOLUTION_NS = SystemPropsKt.systemProp("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);

    static {
        int available_processors = SystemPropsKt.getAVAILABLE_PROCESSORS();
        if (available_processors < 2) {
            available_processors = 2;
        }
        CORE_POOL_SIZE = SystemPropsKt.systemProp("kotlinx.coroutines.scheduler.core.pool.size", available_processors, 1, (8 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
        MAX_POOL_SIZE = SystemPropsKt.systemProp("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 1, (8 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
        IDLE_WORKER_KEEP_ALIVE_NS = TimeUnit.SECONDS.toNanos(SystemPropsKt.systemProp("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        schedulerTimeSource = NanoTimeSource.INSTANCE;
    }

    public static final Task asTask(Runnable runnable, long j, boolean z) {
        return new TaskImpl(runnable, j, z);
    }

    public static final boolean isBlocking(Task task) {
        return task.taskContext;
    }
}
