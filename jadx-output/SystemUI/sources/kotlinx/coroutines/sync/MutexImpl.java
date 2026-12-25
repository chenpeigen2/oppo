package kotlinx.coroutines.sync;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.NotCompleted;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectInstanceInternal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutexImpl extends SemaphoreAndMutexImpl implements Mutex {
    private final Function3 onSelectCancellationUnlockConstructor;
    private final AtomicRef owner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SelectInstanceWithOwner implements SelectInstanceInternal {
        public final Object owner;
        public final SelectInstanceInternal select;

        public SelectInstanceWithOwner(SelectInstanceInternal selectInstanceInternal, Object obj) {
            this.select = selectInstanceInternal;
            this.owner = obj;
        }

        @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
        public void disposeOnCompletion(DisposableHandle disposableHandle) {
            this.select.disposeOnCompletion(disposableHandle);
        }

        @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
        public CoroutineContext getContext() {
            return this.select.getContext();
        }

        @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.Waiter
        public void invokeOnCancellation(Segment segment, int i) {
            this.select.invokeOnCancellation(segment, i);
        }

        @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
        public void selectInRegistrationPhase(Object obj) {
            MutexImpl.this.owner.setValue(this.owner);
            this.select.selectInRegistrationPhase(obj);
        }

        @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
        public boolean trySelect(Object obj, Object obj2) {
            boolean zTrySelect = this.select.trySelect(obj, obj2);
            if (zTrySelect) {
                MutexImpl.this.owner.setValue(this.owner);
            }
            return zTrySelect;
        }
    }

    public MutexImpl(boolean z) {
        super(1, z ? 1 : 0);
        this.owner = AtomicFU.atomic(z ? null : MutexKt.NO_OWNER);
        MutexImpl$$ExternalSyntheticLambda1 mutexImpl$$ExternalSyntheticLambda1 = new MutexImpl$$ExternalSyntheticLambda1();
        mutexImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.onSelectCancellationUnlockConstructor = mutexImpl$$ExternalSyntheticLambda1;
    }

    public static /* synthetic */ void getOnLock$annotations() {
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public SelectClause2 getOnLock() {
        MutexImpl$onLock$1 mutexImpl$onLock$1 = MutexImpl$onLock$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, mutexImpl$onLock$1);
        MutexImpl$onLock$2 mutexImpl$onLock$2 = MutexImpl$onLock$2.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, mutexImpl$onLock$2);
        return new SelectClause2Impl(this, mutexImpl$onLock$1, mutexImpl$onLock$2, this.onSelectCancellationUnlockConstructor);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean holdsLock(Object obj) {
        char c;
        while (true) {
            if (!isLocked()) {
                c = 0;
                break;
            }
            Object value = this.owner.getValue();
            if (value != MutexKt.NO_OWNER) {
                c = value == obj ? (char) 1 : (char) 2;
            }
        }
        return c == 1;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean isLocked() {
        return getAvailablePermits() == 0;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public Object lock(Object obj, Continuation continuation) {
        if (tryLock(obj)) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        try {
            acquire((CancellableContinuation) new CancellableContinuationWithOwner(orCreateCancellableContinuation, obj));
            Object result = orCreateCancellableContinuation.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                result = Unit.INSTANCE;
            }
            return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            throw th;
        }
    }

    public Object onLockProcessResult(Object obj, Object obj2) {
        if (!Intrinsics.areEqual(obj2, MutexKt.ON_LOCK_ALREADY_LOCKED_BY_OWNER)) {
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(obj, "This mutex is already locked by the specified owner: "));
        return null;
    }

    public void onLockRegFunction(SelectInstance selectInstance, Object obj) {
        if (obj == null || !holdsLock(obj)) {
            onAcquireRegFunction(new SelectInstanceWithOwner((SelectInstanceInternal) selectInstance, obj), obj);
        } else {
            selectInstance.selectInRegistrationPhase(MutexKt.ON_LOCK_ALREADY_LOCKED_BY_OWNER);
        }
    }

    public String toString() {
        String hexAddress = DebugStringsKt.getHexAddress(this);
        boolean zIsLocked = isLocked();
        return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("Mutex@", hexAddress, "[isLocked=", zIsLocked, ",owner="), this.owner.getValue(), "]");
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean tryLock(Object obj) {
        char c;
        while (!tryAcquire()) {
            if (obj != null) {
                while (true) {
                    if (!isLocked()) {
                        c = 0;
                        break;
                    }
                    Object value = this.owner.getValue();
                    if (value != MutexKt.NO_OWNER) {
                        c = value == obj ? (char) 1 : (char) 2;
                    }
                }
                if (c == 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(obj, "This mutex is already locked by the specified owner: "));
                    return false;
                }
                if (c != 2) {
                }
            }
            return false;
        }
        this.owner.setValue(obj);
        return true;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public void unlock(Object obj) {
        while (isLocked()) {
            Object value = this.owner.getValue();
            if (value != MutexKt.NO_OWNER) {
                if (value != obj && obj != null) {
                    MutexImpl$$ExternalSyntheticBUOutline0.m("This mutex is locked by ", value, ", but ", obj, " is expected");
                    return;
                } else if (this.owner.compareAndSet(value, MutexKt.NO_OWNER)) {
                    release();
                    return;
                }
            }
        }
        Path$$ExternalSyntheticBUOutline0.m$1("This mutex is not locked");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CancellableContinuationWithOwner implements CancellableContinuation, Waiter {
        public final CancellableContinuationImpl cont;
        public final Object owner;

        public CancellableContinuationWithOwner(CancellableContinuationImpl cancellableContinuationImpl, Object obj) {
            this.cont = cancellableContinuationImpl;
            this.owner = obj;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean cancel(Throwable th) {
            return this.cont.cancel(th);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void completeResume(Object obj) {
            this.cont.completeResume(obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation, kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return this.cont.getContext();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void invokeOnCancellation(Function1 function1) {
            this.cont.invokeOnCancellation(function1);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean isActive() {
            return this.cont.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public <R extends Unit> void resume(R r, Function3 function3) {
            MutexImpl mutexImpl = MutexImpl.this;
            mutexImpl.owner.setValue(this.owner);
            CancellableContinuationImpl cancellableContinuationImpl = this.cont;
            MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1 mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1 = new MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1();
            mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1.f$0 = mutexImpl;
            mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1.f$1 = this;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.resume(r, mutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void resumeUndispatched(CoroutineDispatcher coroutineDispatcher, Unit unit) {
            this.cont.resumeUndispatched(coroutineDispatcher, unit);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void resumeUndispatchedWithException(CoroutineDispatcher coroutineDispatcher, Throwable th) {
            this.cont.resumeUndispatchedWithException(coroutineDispatcher, th);
        }

        @Override // kotlinx.coroutines.CancellableContinuation, kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            this.cont.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public <R extends Unit> Object tryResume(R r, Object obj, Function3 function3) {
            CancellableContinuationImpl cancellableContinuationImpl = this.cont;
            MutexImpl$$ExternalSyntheticLambda2 mutexImpl$$ExternalSyntheticLambda2 = new MutexImpl$$ExternalSyntheticLambda2(1);
            MutexImpl mutexImpl = MutexImpl.this;
            mutexImpl$$ExternalSyntheticLambda2.f$0 = mutexImpl;
            mutexImpl$$ExternalSyntheticLambda2.f$1 = this;
            VarHandle.storeStoreFence();
            Object objTryResume = cancellableContinuationImpl.tryResume(r, obj, mutexImpl$$ExternalSyntheticLambda2);
            if (objTryResume != null) {
                mutexImpl.owner.setValue(this.owner);
            }
            return objTryResume;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public Object tryResumeWithException(Throwable th) {
            return this.cont.tryResumeWithException(th);
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(Segment segment, int i) {
            this.cont.invokeOnCancellation(segment, i);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        @Deprecated
        public void resume(Unit unit, Function1 function1) {
            this.cont.resume(unit, function1);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public Object tryResume(Unit unit, Object obj) {
            return this.cont.tryResume(unit, obj);
        }
    }
}
