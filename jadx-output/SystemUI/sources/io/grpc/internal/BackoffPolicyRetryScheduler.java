package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.SynchronizationContext;
import io.grpc.internal.ExponentialBackoffPolicy;
import io.grpc.internal.RetryingNameResolver;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackoffPolicyRetryScheduler {
    public static final Logger logger = Logger.getLogger(BackoffPolicyRetryScheduler.class.getName());
    public BackoffPolicy policy;
    public ExponentialBackoffPolicy.Provider policyProvider;
    public ScheduledExecutorService scheduledExecutorService;
    public SynchronizationContext.ScheduledHandle scheduledHandle;
    public SynchronizationContext syncContext;

    public final void schedule(RetryingNameResolver.DelayedNameResolverRefresh delayedNameResolverRefresh) {
        SynchronizationContext synchronizationContext = this.syncContext;
        synchronizationContext.throwIfNotInThisSynchronizationContext();
        if (this.policy == null) {
            this.policy = this.policyProvider.get();
        }
        SynchronizationContext.ScheduledHandle scheduledHandle = this.scheduledHandle;
        if (scheduledHandle != null) {
            SynchronizationContext.ManagedRunnable managedRunnable = scheduledHandle.runnable;
            if (!managedRunnable.hasStarted && !managedRunnable.isCancelled) {
                return;
            }
        }
        ExponentialBackoffPolicy exponentialBackoffPolicy = (ExponentialBackoffPolicy) this.policy;
        long j = exponentialBackoffPolicy.nextBackoffNanos;
        double d = j;
        exponentialBackoffPolicy.nextBackoffNanos = Math.min((long) (exponentialBackoffPolicy.multiplier * d), exponentialBackoffPolicy.maxBackoffNanos);
        double d2 = exponentialBackoffPolicy.jitter;
        double d3 = (-d2) * d;
        double d4 = d2 * d;
        Preconditions.checkArgument(d4 >= d3);
        long jNextDouble = j + ((long) ((exponentialBackoffPolicy.random.nextDouble() * (d4 - d3)) + d3));
        ScheduledExecutorService scheduledExecutorService = this.scheduledExecutorService;
        SynchronizationContext.ManagedRunnable managedRunnable2 = new SynchronizationContext.ManagedRunnable();
        managedRunnable2.task = delayedNameResolverRefresh;
        VarHandle.storeStoreFence();
        SynchronizationContext.AnonymousClass1 anonymousClass1 = new SynchronizationContext.AnonymousClass1();
        anonymousClass1.this$0 = synchronizationContext;
        anonymousClass1.val$runnable = managedRunnable2;
        anonymousClass1.val$task = delayedNameResolverRefresh;
        VarHandle.storeStoreFence();
        ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(anonymousClass1, jNextDouble, TimeUnit.NANOSECONDS);
        SynchronizationContext.ScheduledHandle scheduledHandle2 = new SynchronizationContext.ScheduledHandle();
        scheduledHandle2.runnable = managedRunnable2;
        scheduledFutureSchedule.getClass();
        scheduledHandle2.future = scheduledFutureSchedule;
        VarHandle.storeStoreFence();
        this.scheduledHandle = scheduledHandle2;
        logger.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jNextDouble));
    }
}
