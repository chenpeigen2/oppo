package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Latch {
    private final Object lock = new Object();
    private List<Continuation> awaiters = new ArrayList();
    private List<Continuation> spareList = new ArrayList();
    public boolean _isOpen = true;

    public final Object await(Continuation continuation) {
        boolean z;
        synchronized (this.lock) {
            z = this._isOpen;
        }
        if (z) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        synchronized (this.lock) {
            this.awaiters.add(cancellableContinuationImpl);
        }
        Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2();
        latch$await$2$2.this$0 = this;
        latch$await$2$2.$co = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(latch$await$2$2);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void closeLatch() {
        synchronized (this.lock) {
            this._isOpen = false;
        }
    }

    public final void openLatch() {
        boolean z;
        synchronized (this.lock) {
            try {
                synchronized (this.lock) {
                    z = this._isOpen;
                }
                if (z) {
                    return;
                }
                List<Continuation> list = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = list;
                this._isOpen = true;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <R> R withClosed(Function0 function0) {
        closeLatch();
        try {
            return (R) function0.invoke();
        } finally {
            openLatch();
        }
    }
}
