package kotlinx.coroutines;

import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ThreadState extends JobNode {
    private DisposableHandle cancelHandle;
    private final AtomicInt _state = AtomicFU.atomic(0);
    public final Thread targetThread = Thread.currentThread();

    public static void invalidState(int i) {
        throw new IllegalStateException(ClickableElement$$ExternalSyntheticOutline0.m(i, "Illegal state "));
    }

    public final void clearInterrupt() {
        AtomicInt atomicInt = this._state;
        while (true) {
            int value = atomicInt.getValue();
            if (value != 0) {
                if (value != 2) {
                    if (value == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        invalidState(value);
                        throw null;
                    }
                }
            } else if (this._state.compareAndSet(value, 1)) {
                DisposableHandle disposableHandle = this.cancelHandle;
                if (disposableHandle != null) {
                    disposableHandle.dispose();
                    return;
                }
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.JobNode
    public boolean getOnCancelling() {
        return true;
    }

    @Override // kotlinx.coroutines.JobNode
    public void invoke(Throwable th) {
        int value;
        AtomicInt atomicInt = this._state;
        do {
            value = atomicInt.getValue();
            if (value != 0) {
                if (value == 1 || value == 2 || value == 3) {
                    return;
                }
                invalidState(value);
                throw null;
            }
        } while (!this._state.compareAndSet(value, 2));
        this.targetThread.interrupt();
        this._state.setValue(3);
    }

    public final void setup(Job job) {
        int value;
        this.cancelHandle = JobKt.invokeOnCompletion(job, true, this);
        AtomicInt atomicInt = this._state;
        do {
            value = atomicInt.getValue();
            if (value != 0) {
                if (value == 2 || value == 3) {
                    return;
                }
                invalidState(value);
                throw null;
            }
        } while (!this._state.compareAndSet(value, 0));
    }
}
