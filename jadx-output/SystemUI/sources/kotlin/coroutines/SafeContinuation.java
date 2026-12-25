package kotlin.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.SafePublicationLazyImplAtomicFieldUpdaterHelper;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SafeContinuation implements Continuation, CoroutineStackFrame {
    private static final Companion Companion = new Companion();
    public static final AtomicReferenceFieldUpdater RESULT = AtomicReferenceFieldUpdater.newUpdater(SafeContinuation.class, Object.class, "result");
    public static final /* synthetic */ long RESULT$offset = SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.objectFieldOffset(SafeContinuation.class.getDeclaredField("result"));
    private final Continuation delegate;
    private volatile Object result;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private static /* synthetic */ void getRESULT$annotations() {
        }
    }

    public SafeContinuation(Continuation continuation, Object obj) {
        this.delegate = continuation;
        this.result = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.delegate.getContext();
    }

    public final Object getOrThrow() {
        Object obj = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
        if (obj == coroutineSingletons) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = RESULT;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            atomicReferenceFieldUpdater.getClass();
            if (SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.compareAndSwapObject(this, RESULT$offset, coroutineSingletons, coroutine_suspended)) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            obj = this.result;
        }
        if (obj == CoroutineSingletons.RESUMED) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        SafeContinuation safeContinuation;
        Object obj2;
        while (true) {
            Object obj3 = this.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
            if (obj3 == coroutineSingletons) {
                RESULT.getClass();
                SafeContinuation safeContinuation2 = this;
                obj2 = obj;
                safeContinuation = safeContinuation2;
                if (SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.compareAndSwapObject(safeContinuation2, RESULT$offset, coroutineSingletons, obj2)) {
                    return;
                }
            } else {
                safeContinuation = this;
                obj2 = obj;
                if (obj3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Already resumed");
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = RESULT;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.RESUMED;
                atomicReferenceFieldUpdater.getClass();
                if (SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.compareAndSwapObject(safeContinuation, RESULT$offset, coroutine_suspended, coroutineSingletons2)) {
                    safeContinuation.delegate.resumeWith(obj2);
                    return;
                }
            }
            this = safeContinuation;
            obj = obj2;
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.delegate;
    }

    public SafeContinuation(Continuation continuation) {
        this(continuation, CoroutineSingletons.UNDECIDED);
    }
}
