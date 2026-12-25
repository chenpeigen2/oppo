package kotlinx.coroutines;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class CancellableContinuationImpl extends DispatchedTask implements CancellableContinuation, CoroutineStackFrame, Waiter {
    private final AtomicInt _decisionAndIndex;
    private final AtomicRef _parentHandle;
    private final AtomicRef _state;
    private final CoroutineContext context;
    private final Continuation delegate;

    public CancellableContinuationImpl(Continuation continuation, int i) {
        super(i);
        this.delegate = continuation;
        this.context = continuation.getContext();
        this._decisionAndIndex = AtomicFU.atomic(536870911);
        this._state = AtomicFU.atomic(Active.INSTANCE);
        this._parentHandle = AtomicFU.atomic((Object) null);
    }

    private final DisposableHandle getParentHandle() {
        return (DisposableHandle) this._parentHandle.getValue();
    }

    private final String getStateDebugRepresentation() {
        Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        return state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof NotCompleted ? WifiNetworkModelKt.TYPE_ACTIVE : state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof CancelledContinuation ? "Cancelled" : "Completed";
    }

    public static void multipleHandlersError(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object resumedState(NotCompleted notCompleted, Object obj, int i, Function3 function3, Object obj2) {
        if (obj instanceof CompletedExceptionally) {
            return obj;
        }
        if ((i == 1 || i == 2 || obj2 != null) && !(function3 == null && !(notCompleted instanceof CancelHandler) && obj2 == null)) {
            return new CompletedContinuation(obj, notCompleted instanceof CancelHandler ? (CancelHandler) notCompleted : null, function3, obj2, null, 16);
        }
        return obj;
    }

    public final void callCancelHandler(CancelHandler cancelHandler, Throwable th) {
        try {
            cancelHandler.invoke(th);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final <R> void callOnCancellation(Function3 function3, Throwable th, R r) {
        try {
            function3.invoke(th, r, getContext());
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void callSegmentOnCancellation(Segment segment, Throwable th) {
        int value = this._decisionAndIndex.getValue() & 536870911;
        if (value == 536870911) {
            Path$$ExternalSyntheticBUOutline0.m$1("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            segment.onCancellation(value, th, getContext());
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean cancel(Throwable th) {
        Object value;
        AtomicRef atomicRef = this._state;
        do {
            value = atomicRef.getValue();
            if (!(value instanceof NotCompleted)) {
                return false;
            }
        } while (!this._state.compareAndSet(value, new CancelledContinuation(this, th, (value instanceof CancelHandler) || (value instanceof Segment))));
        NotCompleted notCompleted = (NotCompleted) value;
        if (notCompleted instanceof CancelHandler) {
            callCancelHandler((CancelHandler) value, th);
        } else if (notCompleted instanceof Segment) {
            callSegmentOnCancellation((Segment) value, th);
        }
        if (!isReusable()) {
            detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        }
        dispatchResume(this.resumeMode);
        return true;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public void cancelCompletedResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj, Throwable th) {
        Throwable th2;
        AtomicRef atomicRef = this._state;
        while (true) {
            Object value = atomicRef.getValue();
            if (value instanceof NotCompleted) {
                Path$$ExternalSyntheticBUOutline0.m$1("Not completed");
                return;
            }
            if (value instanceof CompletedExceptionally) {
                return;
            }
            if (value instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) value;
                if (completedContinuation.getCancelled()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Must be called at most once");
                    return;
                }
                if (this._state.compareAndSet(value, CompletedContinuation.copy$default(completedContinuation, null, th, 15))) {
                    completedContinuation.invokeHandlers(this, th);
                    return;
                }
                th2 = th;
            } else {
                th2 = th;
                if (this._state.compareAndSet(value, new CompletedContinuation(value, null, null, null, th2, 14))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void completeResume(Object obj) {
        dispatchResume(this.resumeMode);
    }

    public final void detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        DisposableHandle parentHandle = getParentHandle();
        if (parentHandle == null) {
            return;
        }
        parentHandle.dispose();
        this._parentHandle.setValue(NonDisposableHandle.INSTANCE);
    }

    public final void dispatchResume(int i) {
        int value;
        AtomicInt atomicInt = this._decisionAndIndex;
        do {
            value = atomicInt.getValue();
            int i2 = value >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    DispatchedTaskKt.dispatch(this, i);
                    return;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m$1("Already resumed");
                    return;
                }
            }
        } while (!this._decisionAndIndex.compareAndSet(value, 1073741824 + (536870911 & value)));
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlinx.coroutines.CancellableContinuation, kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.context;
    }

    public Throwable getContinuationCancellationCause(Job job) {
        return job.getCancellationException();
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Continuation getDelegate$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.delegate;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public Throwable getExceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj) {
        Throwable exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = super.getExceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj);
        if (exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != null) {
            return exceptionalResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        }
        return null;
    }

    public final Object getResult() {
        int value;
        Job job;
        boolean zIsReusable = isReusable();
        AtomicInt atomicInt = this._decisionAndIndex;
        do {
            value = atomicInt.getValue();
            int i = value >> 29;
            if (i != 0) {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Already suspended");
                    return null;
                }
                if (zIsReusable) {
                    releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                }
                Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof CompletedExceptionally) {
                    throw ((CompletedExceptionally) state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host).cause;
                }
                int i2 = this.resumeMode;
                if ((i2 != 1 && i2 != 2) || (job = (Job) getContext().get(Job.Key)) == null || job.isActive()) {
                    return getSuccessfulResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host);
                }
                CancellationException cancellationException = job.getCancellationException();
                cancelCompletedResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, cancellationException);
                throw cancellationException;
            }
        } while (!this._decisionAndIndex.compareAndSet(value, 536870912 + (536870911 & value)));
        if (getParentHandle() == null) {
            installParentHandle();
        }
        if (zIsReusable) {
            releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        }
        return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final Object getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this._state.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.DispatchedTask
    public <T> T getSuccessfulResult$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Object obj) {
        return obj instanceof CompletedContinuation ? (T) ((CompletedContinuation) obj).result : obj;
    }

    public final void initCancellability() {
        DisposableHandle disposableHandleInstallParentHandle = installParentHandle();
        if (disposableHandleInstallParentHandle != null && isCompleted()) {
            disposableHandleInstallParentHandle.dispose();
            this._parentHandle.setValue(NonDisposableHandle.INSTANCE);
        }
    }

    public final DisposableHandle installParentHandle() {
        Job job = (Job) getContext().get(Job.Key);
        if (job == null) {
            return null;
        }
        DisposableHandle disposableHandleInvokeOnCompletion = JobKt.invokeOnCompletion(job, true, new ChildContinuation(this));
        this._parentHandle.compareAndSet(null, disposableHandleInvokeOnCompletion);
        return disposableHandleInvokeOnCompletion;
    }

    @Override // kotlinx.coroutines.Waiter
    public void invokeOnCancellation(Segment segment, int i) {
        int value;
        AtomicInt atomicInt = this._decisionAndIndex;
        do {
            value = atomicInt.getValue();
            if ((value & 536870911) != 536870911) {
                Path$$ExternalSyntheticBUOutline0.m$1("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicInt.compareAndSet(value, ((value >> 29) << 29) + i));
        invokeOnCancellationImpl(segment);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0091, code lost:
    
        multipleHandlersError(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invokeOnCancellationImpl(kotlinx.coroutines.NotCompleted r9) {
        /*
            r8 = this;
            kotlinx.atomicfu.AtomicRef r0 = r8._state
        L2:
            java.lang.Object r2 = r0.getValue()
            boolean r1 = r2 instanceof kotlinx.coroutines.Active
            if (r1 == 0) goto L14
            kotlinx.atomicfu.AtomicRef r1 = r8._state
            boolean r1 = r1.compareAndSet(r2, r9)
            if (r1 == 0) goto L2
            goto L90
        L14:
            boolean r1 = r2 instanceof kotlinx.coroutines.CancelHandler
            r3 = 0
            if (r1 != 0) goto L91
            boolean r1 = r2 instanceof kotlinx.coroutines.internal.Segment
            if (r1 != 0) goto L91
            boolean r1 = r2 instanceof kotlinx.coroutines.CompletedExceptionally
            if (r1 == 0) goto L44
            r0 = r2
            kotlinx.coroutines.CompletedExceptionally r0 = (kotlinx.coroutines.CompletedExceptionally) r0
            boolean r1 = r0.makeHandled()
            if (r1 == 0) goto L40
            boolean r1 = r2 instanceof kotlinx.coroutines.CancelledContinuation
            if (r1 == 0) goto L90
            java.lang.Throwable r0 = r0.cause
            boolean r1 = r9 instanceof kotlinx.coroutines.CancelHandler
            if (r1 == 0) goto L3a
            kotlinx.coroutines.CancelHandler r9 = (kotlinx.coroutines.CancelHandler) r9
            r8.callCancelHandler(r9, r0)
            return
        L3a:
            kotlinx.coroutines.internal.Segment r9 = (kotlinx.coroutines.internal.Segment) r9
            r8.callSegmentOnCancellation(r9, r0)
            return
        L40:
            multipleHandlersError(r9, r2)
            throw r3
        L44:
            boolean r1 = r2 instanceof kotlinx.coroutines.CompletedContinuation
            if (r1 == 0) goto L76
            r1 = r2
            kotlinx.coroutines.CompletedContinuation r1 = (kotlinx.coroutines.CompletedContinuation) r1
            kotlinx.coroutines.CancelHandler r4 = r1.cancelHandler
            if (r4 != 0) goto L72
            boolean r4 = r9 instanceof kotlinx.coroutines.internal.Segment
            if (r4 == 0) goto L54
            return
        L54:
            r4 = r9
            kotlinx.coroutines.CancelHandler r4 = (kotlinx.coroutines.CancelHandler) r4
            boolean r5 = r1.getCancelled()
            if (r5 == 0) goto L63
            java.lang.Throwable r9 = r1.cancelCause
            r8.callCancelHandler(r4, r9)
            return
        L63:
            r5 = 29
            kotlinx.coroutines.CompletedContinuation r1 = kotlinx.coroutines.CompletedContinuation.copy$default(r1, r4, r3, r5)
            kotlinx.atomicfu.AtomicRef r3 = r8._state
            boolean r1 = r3.compareAndSet(r2, r1)
            if (r1 == 0) goto L2
            goto L90
        L72:
            multipleHandlersError(r9, r2)
            throw r3
        L76:
            boolean r1 = r9 instanceof kotlinx.coroutines.internal.Segment
            if (r1 == 0) goto L7b
            return
        L7b:
            r3 = r9
            kotlinx.coroutines.CancelHandler r3 = (kotlinx.coroutines.CancelHandler) r3
            kotlinx.coroutines.CompletedContinuation r1 = new kotlinx.coroutines.CompletedContinuation
            r6 = 0
            r7 = 28
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlinx.atomicfu.AtomicRef r3 = r8._state
            boolean r1 = r3.compareAndSet(r2, r1)
            if (r1 == 0) goto L2
        L90:
            return
        L91:
            multipleHandlersError(r9, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CancellableContinuationImpl.invokeOnCancellationImpl(kotlinx.coroutines.NotCompleted):void");
    }

    public final void invokeOnCancellationInternal$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(CancelHandler cancelHandler) {
        invokeOnCancellationImpl(cancelHandler);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean isActive() {
        return getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted;
    }

    public final boolean isCompleted() {
        return !(getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted);
    }

    public final boolean isReusable() {
        return this.resumeMode == 2 && ((DispatchedContinuation) this.delegate).isReusable$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
    }

    public String nameString() {
        return "CancellableContinuation";
    }

    public final void parentCancelled$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Throwable th) {
        if (!isReusable() ? false : ((DispatchedContinuation) this.delegate).postponeCancellation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(th)) {
            return;
        }
        cancel(th);
        if (isReusable()) {
            return;
        }
        detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
    }

    public final void releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        Throwable thTryReleaseClaimedContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation == null || (thTryReleaseClaimedContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = dispatchedContinuation.tryReleaseClaimedContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(this)) == null) {
            return;
        }
        detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        cancel(thTryReleaseClaimedContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host);
    }

    public final boolean resetStateReusable() {
        Object value = this._state.getValue();
        if ((value instanceof CompletedContinuation) && ((CompletedContinuation) value).idempotentResume != null) {
            detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            return false;
        }
        this._decisionAndIndex.setValue(536870911);
        this._state.setValue(Active.INSTANCE);
        return true;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void resume(Object obj, Function1 function1) {
        CancellableContinuationImpl$$ExternalSyntheticLambda0 cancellableContinuationImpl$$ExternalSyntheticLambda0;
        int i = this.resumeMode;
        if (function1 != null) {
            cancellableContinuationImpl$$ExternalSyntheticLambda0 = new CancellableContinuationImpl$$ExternalSyntheticLambda0();
            cancellableContinuationImpl$$ExternalSyntheticLambda0.f$0 = function1;
            VarHandle.storeStoreFence();
        } else {
            cancellableContinuationImpl$$ExternalSyntheticLambda0 = null;
        }
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj, i, cancellableContinuationImpl$$ExternalSyntheticLambda0);
    }

    public final <R> void resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(R r, int i, Function3 function3) {
        Object value;
        AtomicRef atomicRef = this._state;
        do {
            value = atomicRef.getValue();
            if (!(value instanceof NotCompleted)) {
                if (value instanceof CancelledContinuation) {
                    CancelledContinuation cancelledContinuation = (CancelledContinuation) value;
                    if (cancelledContinuation.makeResumed()) {
                        if (function3 != null) {
                            callOnCancellation(function3, cancelledContinuation.cause, r);
                            return;
                        }
                        return;
                    }
                }
                Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(r, "Already resumed, but proposed with update "));
                return;
            }
        } while (!this._state.compareAndSet(value, resumedState((NotCompleted) value, r, i, function3, null)));
        if (!isReusable()) {
            detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        }
        dispatchResume(i);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void resumeUndispatched(CoroutineDispatcher coroutineDispatcher, Object obj) {
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj, (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void resumeUndispatchedWithException(CoroutineDispatcher coroutineDispatcher, Throwable th) {
        Continuation continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(new CompletedExceptionally(th, false), (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation, kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(CompletionStateKt.toState(obj, this), this.resumeMode, null);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public Object takeState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
    }

    public String toString() {
        String strNameString = nameString();
        String debugString = DebugStringsKt.toDebugString(this.delegate);
        String stateDebugRepresentation = getStateDebugRepresentation();
        return DebugInfo$$ExternalSyntheticOutline0.m(FontRequest$$ExternalSyntheticOutline0.m(strNameString, "(", debugString, "){", stateDebugRepresentation), "}@", DebugStringsKt.getHexAddress(this));
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public Object tryResume(Object obj, Object obj2) {
        return tryResumeImpl(obj, obj2, null);
    }

    public final Symbol tryResumeImpl(Object obj, Object obj2, Function3 function3) {
        Object value;
        AtomicRef atomicRef = this._state;
        do {
            value = atomicRef.getValue();
            if (!(value instanceof NotCompleted)) {
                if ((value instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) value).idempotentResume == obj2) {
                    return CancellableContinuationImplKt.RESUME_TOKEN;
                }
                return null;
            }
        } while (!this._state.compareAndSet(value, resumedState((NotCompleted) value, obj, this.resumeMode, function3, obj2)));
        if (!isReusable()) {
            detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        }
        return CancellableContinuationImplKt.RESUME_TOKEN;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public Object tryResumeWithException(Throwable th) {
        return tryResumeImpl(new CompletedExceptionally(th, false), null, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public <R> Object tryResume(R r, Object obj, Function3 function3) {
        return tryResumeImpl(r, obj, function3);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public <R> void resume(R r, Function3 function3) {
        resumeImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r, this.resumeMode, function3);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void invokeOnCancellation(Function1 function1) {
        CancellableContinuationKt.invokeOnCancellation(this, new CancelHandler.UserSupplied(function1));
    }
}
