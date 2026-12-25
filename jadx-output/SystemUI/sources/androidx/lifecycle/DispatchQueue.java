package androidx.lifecycle;

import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DispatchQueue {
    public boolean finished;
    public boolean isDraining;
    public boolean paused = true;
    private final Queue<Runnable> queue = new ArrayDeque();

    public final void dispatchAndEnqueue(CoroutineContext coroutineContext, Runnable runnable) {
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        if (!immediate.isDispatchNeeded(coroutineContext) && !this.finished && this.paused) {
            enqueue(runnable);
            return;
        }
        DispatchQueue$$ExternalSyntheticLambda0 dispatchQueue$$ExternalSyntheticLambda0 = new DispatchQueue$$ExternalSyntheticLambda0();
        dispatchQueue$$ExternalSyntheticLambda0.f$0 = this;
        dispatchQueue$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        immediate.mo11160dispatch(coroutineContext, dispatchQueue$$ExternalSyntheticLambda0);
    }

    public final void drainQueue() {
        if (this.isDraining) {
            return;
        }
        try {
            this.isDraining = true;
            while (!this.queue.isEmpty()) {
                if (!(this.finished || !this.paused)) {
                    break;
                }
                Runnable runnablePoll = this.queue.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                }
            }
        } finally {
            this.isDraining = false;
        }
    }

    public final void enqueue(Runnable runnable) {
        if (this.queue.offer(runnable)) {
            drainQueue();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("cannot enqueue any more runnables");
        }
    }
}
