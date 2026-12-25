package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.ThreadContextKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class DispatchedTaskKt {
    public static final <T> void dispatch(DispatchedTask dispatchedTask, int i) {
        Continuation delegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = dispatchedTask.getDelegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        boolean z = i == 4;
        if (!z && (delegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof DispatchedContinuation)) {
            boolean z2 = i == 1 || i == 2;
            int i2 = dispatchedTask.resumeMode;
            if (z2 == (i2 == 1 || i2 == 2)) {
                DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) delegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
                CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.dispatcher;
                CoroutineContext context = dispatchedContinuation.getContext();
                if (DispatchedContinuationKt.safeIsDispatchNeeded(coroutineDispatcher, context)) {
                    DispatchedContinuationKt.safeDispatch(coroutineDispatcher, context, dispatchedTask);
                    return;
                }
                EventLoop eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ThreadLocalEventLoop.INSTANCE.getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                if (eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.isUnconfinedLoopActive()) {
                    eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.dispatchUnconfined(dispatchedTask);
                    return;
                }
                eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.incrementUseCount(true);
                try {
                    resume(dispatchedTask, dispatchedTask.getDelegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(), true);
                    do {
                    } while (eventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.processUnconfinedEvent());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        }
        resume(dispatchedTask, delegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, z);
    }

    public static /* synthetic */ void getMODE_CANCELLABLE$annotations() {
    }

    public static final <T> void resume(DispatchedTask dispatchedTask, Continuation continuation, boolean z) {
        Object objTakeState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = dispatchedTask.takeState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        Throwable exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = dispatchedTask.getExceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(objTakeState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host);
        Object objM10817constructorimpl = Result.m10817constructorimpl(exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != null ? ResultKt.createFailure(exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host) : dispatchedTask.getSuccessfulResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(objTakeState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host));
        if (!z) {
            continuation.resumeWith(objM10817constructorimpl);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation continuation2 = dispatchedContinuation.continuation;
        Object obj = dispatchedContinuation.countOrElement;
        CoroutineContext context = continuation2.getContext();
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, obj);
        UndispatchedCoroutine undispatchedCoroutineUpdateUndispatchedCompletion = objUpdateThreadContext != ThreadContextKt.NO_THREAD_ELEMENTS ? CoroutineContextKt.updateUndispatchedCompletion(continuation2, context, objUpdateThreadContext) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(objM10817constructorimpl);
            if (undispatchedCoroutineUpdateUndispatchedCompletion == null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        } catch (Throwable th) {
            if (undispatchedCoroutineUpdateUndispatchedCompletion == null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
            throw th;
        }
    }

    public static final void resumeWithStackTrace(Continuation continuation, Throwable th) {
        continuation.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(th)));
    }

    public static final void runUnconfinedEventLoop(DispatchedTask dispatchedTask, EventLoop eventLoop, Function0 function0) {
        eventLoop.incrementUseCount(true);
        try {
            function0.invoke();
            do {
            } while (eventLoop.processUnconfinedEvent());
        } catch (Throwable th) {
            try {
                dispatchedTask.handleFatalException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(th);
            } finally {
                eventLoop.decrementUseCount(true);
            }
        }
    }
}
