package androidx.compose.runtime;

import androidx.compose.runtime.internal.AtomicBoolean;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.AwaiterQueue;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NextFrameEndCallbackQueue {
    private final Function0 onNewAwaiters;
    private final AtomicInt isFrameOngoing = AtomicBoolean.m2689constructorimpl(false);
    private final AwaiterQueue frameEndQueue = new AwaiterQueue();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class NextFrameEndAwaiter extends AwaiterQueue.Awaiter {
        private Function0 onNextFrameEnd;

        public NextFrameEndAwaiter(Function0 function0) {
            this.onNextFrameEnd = function0;
        }

        @Override // androidx.compose.runtime.internal.AwaiterQueue.Awaiter
        public final void cancel() {
            this.onNextFrameEnd = null;
        }

        public final void resume() {
            Function0 function0 = this.onNextFrameEnd;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // androidx.compose.runtime.internal.AwaiterQueue.Awaiter
        public void resumeWithException(Throwable th) throws Throwable {
            throw th;
        }
    }

    /* renamed from: $r8$lambda$9ALo4eig-f1mKRXmzxAti1f6Zlo, reason: not valid java name */
    public static Unit m2593$r8$lambda$9ALo4eigf1mKRXmzxAti1f6Zlo(NextFrameEndCallbackQueue nextFrameEndCallbackQueue, Function0 function0) {
        if (nextFrameEndCallbackQueue.isFrameOngoing.get() == 0) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public NextFrameEndCallbackQueue(Function0 function0) {
        NextFrameEndCallbackQueue$$ExternalSyntheticLambda0 nextFrameEndCallbackQueue$$ExternalSyntheticLambda0 = new NextFrameEndCallbackQueue$$ExternalSyntheticLambda0();
        nextFrameEndCallbackQueue$$ExternalSyntheticLambda0.f$0 = this;
        nextFrameEndCallbackQueue$$ExternalSyntheticLambda0.f$1 = function0;
        VarHandle.storeStoreFence();
        this.onNewAwaiters = nextFrameEndCallbackQueue$$ExternalSyntheticLambda0;
    }

    public final void cancel(CancellationException cancellationException) {
        this.frameEndQueue.fail(cancellationException);
    }

    public final boolean getHasAwaiters() {
        return this.frameEndQueue.getHasAwaiters();
    }

    public final void markFrameComplete() {
        this.isFrameOngoing.set(0);
        this.frameEndQueue.flushAndDispatchAwaiters(new NextFrameEndCallbackQueue$$ExternalSyntheticLambda1());
    }

    public final CancellationHandle scheduleFrameEndCallback(Function0 function0) {
        return this.frameEndQueue.addAwaiter(new NextFrameEndAwaiter(function0), this.onNewAwaiters);
    }
}
