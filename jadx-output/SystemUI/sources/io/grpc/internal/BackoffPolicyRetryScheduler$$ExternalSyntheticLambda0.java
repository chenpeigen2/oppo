package io.grpc.internal;

import io.grpc.SynchronizationContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BackoffPolicyRetryScheduler f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BackoffPolicyRetryScheduler backoffPolicyRetryScheduler = this.f$0;
        SynchronizationContext.ScheduledHandle scheduledHandle = backoffPolicyRetryScheduler.scheduledHandle;
        if (scheduledHandle != null) {
            SynchronizationContext.ManagedRunnable managedRunnable = scheduledHandle.runnable;
            if (!managedRunnable.hasStarted && !managedRunnable.isCancelled) {
                managedRunnable.isCancelled = true;
                scheduledHandle.future.cancel(false);
            }
        }
        backoffPolicyRetryScheduler.policy = null;
    }
}
