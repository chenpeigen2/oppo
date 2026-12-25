package io.grpc.internal;

import com.google.common.base.Stopwatch;
import io.grpc.SynchronizationContext;
import io.grpc.internal.ManagedChannelImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Rescheduler {
    public boolean enabled;
    public long runAtNanos;
    public ManagedChannelImpl.C1Shutdown runnable;
    public ScheduledExecutorService scheduler;
    public SynchronizationContext serializingExecutor;
    public Stopwatch stopwatch;
    public ScheduledFuture wakeUp;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FutureRunnable implements Runnable {
        public final /* synthetic */ int $r8$classId = 1;

        public FutureRunnable() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Rescheduler rescheduler = Rescheduler.this;
                    SynchronizationContext synchronizationContext = rescheduler.serializingExecutor;
                    FutureRunnable futureRunnable = new FutureRunnable();
                    Rescheduler.this = rescheduler;
                    VarHandle.storeStoreFence();
                    synchronizationContext.executeLater(futureRunnable);
                    synchronizationContext.drain();
                    break;
                default:
                    Rescheduler rescheduler2 = Rescheduler.this;
                    if (!rescheduler2.enabled) {
                        rescheduler2.wakeUp = null;
                        break;
                    } else {
                        Stopwatch stopwatch = rescheduler2.stopwatch;
                        long jNanoTime = stopwatch.isRunning ? System.nanoTime() - stopwatch.startTick : 0L;
                        Rescheduler rescheduler3 = Rescheduler.this;
                        long j = rescheduler3.runAtNanos - jNanoTime;
                        if (j <= 0) {
                            rescheduler3.enabled = false;
                            rescheduler3.wakeUp = null;
                            rescheduler3.runnable.run();
                            break;
                        } else {
                            rescheduler3.wakeUp = rescheduler3.scheduler.schedule(rescheduler3.new FutureRunnable(), j, TimeUnit.NANOSECONDS);
                            break;
                        }
                    }
            }
        }
    }
}
