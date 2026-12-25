package kotlinx.coroutines.internal;

import com.oplus.transition.OplusAnimationController;
import kotlin.coroutines.CoroutineContext;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.coroutines.NotCompleted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Segment extends ConcurrentLinkedListNode implements NotCompleted {
    private final AtomicInt cleanedAndPointers;
    public final long id;

    public Segment(long j, Segment segment, int i) {
        super(segment);
        this.id = j;
        this.cleanedAndPointers = AtomicFU.atomic(i << 16);
    }

    public final boolean decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.cleanedAndPointers.addAndGet() == getNumberOfSlots() && getNext() != null;
    }

    public abstract int getNumberOfSlots();

    @Override // kotlinx.coroutines.internal.ConcurrentLinkedListNode
    public final boolean isRemoved() {
        return this.cleanedAndPointers.getValue() == getNumberOfSlots() && getNext() != null;
    }

    public abstract void onCancellation(int i, Throwable th, CoroutineContext coroutineContext);

    public final void onSlotCleaned() {
        if (this.cleanedAndPointers.incrementAndGet() == getNumberOfSlots()) {
            remove();
        }
    }

    public final boolean tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        int value;
        AtomicInt atomicInt = this.cleanedAndPointers;
        do {
            value = atomicInt.getValue();
            if (value == getNumberOfSlots() && getNext() != null) {
                return false;
            }
        } while (!atomicInt.compareAndSet(value, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS + value));
        return true;
    }
}
