package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LifecycleController {
    private final DispatchQueue dispatchQueue;
    private final Lifecycle lifecycle;
    private final Lifecycle.State minState;
    private final LifecycleEventObserver observer;

    /* renamed from: $r8$lambda$oWRpCg8vH8nSBgktHTqCr-ANl8M, reason: not valid java name */
    public static void m4663$r8$lambda$oWRpCg8vH8nSBgktHTqCrANl8M(LifecycleController lifecycleController, Job job, LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            Job.Key key = Job.Key;
            job.cancel(null);
            lifecycleController.finish();
            return;
        }
        int iCompareTo = lifecycleOwner.getLifecycle().getCurrentState().compareTo(lifecycleController.minState);
        DispatchQueue dispatchQueue = lifecycleController.dispatchQueue;
        if (iCompareTo < 0) {
            dispatchQueue.paused = true;
            return;
        }
        if (dispatchQueue.paused) {
            if (dispatchQueue.finished) {
                Path$$ExternalSyntheticBUOutline0.m$1("Cannot resume a finished dispatcher");
            } else {
                dispatchQueue.paused = false;
                dispatchQueue.drainQueue();
            }
        }
    }

    public LifecycleController(Lifecycle lifecycle, Lifecycle.State state, DispatchQueue dispatchQueue, Job job) {
        this.lifecycle = lifecycle;
        this.minState = state;
        this.dispatchQueue = dispatchQueue;
        LifecycleController$$ExternalSyntheticLambda0 lifecycleController$$ExternalSyntheticLambda0 = new LifecycleController$$ExternalSyntheticLambda0();
        lifecycleController$$ExternalSyntheticLambda0.f$0 = this;
        lifecycleController$$ExternalSyntheticLambda0.f$1 = job;
        VarHandle.storeStoreFence();
        this.observer = lifecycleController$$ExternalSyntheticLambda0;
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            lifecycle.addObserver(lifecycleController$$ExternalSyntheticLambda0);
            return;
        }
        Job.Key key = Job.Key;
        job.cancel(null);
        finish();
    }

    public final void finish() {
        this.lifecycle.removeObserver(this.observer);
        DispatchQueue dispatchQueue = this.dispatchQueue;
        dispatchQueue.finished = true;
        dispatchQueue.drainQueue();
    }
}
