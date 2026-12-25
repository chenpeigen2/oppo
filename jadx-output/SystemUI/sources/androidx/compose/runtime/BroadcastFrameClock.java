package androidx.compose.runtime;

import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.internal.AwaiterQueue;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BroadcastFrameClock implements MonotonicFrameClock {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Function0 onNewAwaiters;
    private final AwaiterQueue queue = new AwaiterQueue();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FrameAwaiter extends AwaiterQueue.Awaiter {
        private CancellableContinuation continuation;
        private Function1 onFrame;

        public FrameAwaiter(Function1 function1, CancellableContinuation cancellableContinuation) {
            this.continuation = cancellableContinuation;
            this.onFrame = function1;
        }

        @Override // androidx.compose.runtime.internal.AwaiterQueue.Awaiter
        public final void cancel() {
            this.onFrame = null;
            this.continuation = null;
        }

        public final void resume(long j) {
            CancellableContinuation cancellableContinuation;
            Object objM10817constructorimpl;
            Function1 function1 = this.onFrame;
            if (function1 == null || (cancellableContinuation = this.continuation) == null) {
                return;
            }
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(function1.invoke(Long.valueOf(j)));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            cancellableContinuation.resumeWith(objM10817constructorimpl);
        }

        @Override // androidx.compose.runtime.internal.AwaiterQueue.Awaiter
        public void resumeWithException(Throwable th) {
            CancellableContinuation cancellableContinuation = this.continuation;
            if (cancellableContinuation != null) {
                cancellableContinuation.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(th)));
            }
        }
    }

    public BroadcastFrameClock(Function0 function0) {
        this.onNewAwaiters = function0;
    }

    public final void cancel(CancellationException cancellationException) {
        this.queue.fail(cancellationException);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ <R> R fold(R r, Function2 function2) {
        return (R) MonotonicFrameClock.DefaultImpls.fold(this, r, function2);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ <E extends CoroutineContext.Element> E get(CoroutineContext.Key key) {
        return (E) MonotonicFrameClock.DefaultImpls.get(this, key);
    }

    public final boolean getHasAwaiters() {
        return this.queue.getHasAwaiters();
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.CoroutineContext.Element
    public /* bridge */ /* synthetic */ CoroutineContext.Key getKey() {
        return super.getKey();
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext minusKey(CoroutineContext.Key key) {
        return MonotonicFrameClock.DefaultImpls.minusKey(this, key);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext plus(CoroutineContext coroutineContext) {
        return MonotonicFrameClock.DefaultImpls.plus(this, coroutineContext);
    }

    public final void sendFrame(long j) {
        AwaiterQueue awaiterQueue = this.queue;
        BroadcastFrameClock$$ExternalSyntheticLambda0 broadcastFrameClock$$ExternalSyntheticLambda0 = new BroadcastFrameClock$$ExternalSyntheticLambda0();
        broadcastFrameClock$$ExternalSyntheticLambda0.f$0 = j;
        VarHandle.storeStoreFence();
        awaiterQueue.flushAndDispatchAwaiters(broadcastFrameClock$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public <R> Object withFrameNanos(Function1 function1, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellationHandle cancellationHandleAddAwaiter = this.queue.addAwaiter(new FrameAwaiter(function1, cancellableContinuationImpl), this.onNewAwaiters);
        BroadcastFrameClock$withFrameNanos$2$1 broadcastFrameClock$withFrameNanos$2$1 = new BroadcastFrameClock$withFrameNanos$2$1();
        broadcastFrameClock$withFrameNanos$2$1.$cancellationHandle = cancellationHandleAddAwaiter;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(broadcastFrameClock$withFrameNanos$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
