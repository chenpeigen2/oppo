package androidx.compose.runtime.internal;

import androidx.collection.MutableObjectList;
import androidx.compose.runtime.CancellationHandle;
import androidx.compose.runtime.OneShotCancellationHandle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AwaiterQueue {
    private Throwable failureCause;
    private final Object lock = new Object();
    private final AtomicInt pendingAwaitersCountUnlocked = AtomicAwaitersCount.m2685constructorimpl();
    private MutableObjectList awaiters = new MutableObjectList();
    private MutableObjectList spareList = new MutableObjectList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class Awaiter {
        public abstract void cancel();

        public abstract void resumeWithException(Throwable th);
    }

    /* renamed from: $r8$lambda$Kgi8oW_1artQjzUw4_D-wDGeFgE, reason: not valid java name */
    public static Unit m2690$r8$lambda$Kgi8oW_1artQjzUw4_DwDGeFgE(Awaiter awaiter, AwaiterQueue awaiterQueue, Ref$IntRef ref$IntRef) {
        int i;
        awaiter.cancel();
        AtomicInt atomicInt = awaiterQueue.pendingAwaitersCountUnlocked;
        int i2 = ref$IntRef.element;
        do {
            i = atomicInt.get();
        } while (!atomicInt.compareAndSet(i, ((i >>> 27) & 15) == i2 ? i - 1 : i));
        return Unit.INSTANCE;
    }

    public final CancellationHandle addAwaiter(Awaiter awaiter, Function0 function0) {
        int i;
        int i2;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        synchronized (this.lock) {
            Throwable th = this.failureCause;
            if (th != null) {
                awaiter.resumeWithException(th);
                return CancellationHandle.Companion.getEmpty$runtime();
            }
            AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
            do {
                i = atomicInt.get();
                i2 = i + 1;
            } while (!atomicInt.compareAndSet(i, i2));
            boolean z = true;
            if ((134217727 & i2) != 1) {
                z = false;
            }
            ref$IntRef.element = (i2 >>> 27) & 15;
            this.awaiters.add(awaiter);
            if (z && function0 != null) {
                try {
                    function0.invoke();
                } catch (Throwable th2) {
                    fail(th2);
                }
            }
            AwaiterQueue$$ExternalSyntheticLambda0 awaiterQueue$$ExternalSyntheticLambda0 = new AwaiterQueue$$ExternalSyntheticLambda0();
            awaiterQueue$$ExternalSyntheticLambda0.f$0 = awaiter;
            awaiterQueue$$ExternalSyntheticLambda0.f$1 = this;
            awaiterQueue$$ExternalSyntheticLambda0.f$2 = ref$IntRef;
            VarHandle.storeStoreFence();
            return new OneShotCancellationHandle(awaiterQueue$$ExternalSyntheticLambda0);
        }
    }

    public final void fail(Throwable th) {
        int i;
        synchronized (this.lock) {
            try {
                if (this.failureCause != null) {
                    return;
                }
                this.failureCause = th;
                MutableObjectList mutableObjectList = this.awaiters;
                Object[] objArr = mutableObjectList.content;
                int i2 = mutableObjectList._size;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((Awaiter) objArr[i3]).resumeWithException(th);
                }
                this.awaiters.clear();
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i = atomicInt.get();
                } while (!atomicInt.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void flushAndDispatchAwaiters(Function1 function1) {
        int i;
        synchronized (this.lock) {
            try {
                MutableObjectList mutableObjectList = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = mutableObjectList;
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i = atomicInt.get();
                } while (!atomicInt.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int size = mutableObjectList.getSize();
                for (int i2 = 0; i2 < size; i2++) {
                    function1.invoke(mutableObjectList.get(i2));
                }
                mutableObjectList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean getHasAwaiters() {
        return (this.pendingAwaitersCountUnlocked.get() & 134217727) > 0;
    }
}
