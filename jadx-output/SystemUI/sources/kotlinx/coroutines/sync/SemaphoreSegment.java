package kotlinx.coroutines.sync;

import kotlin.coroutines.CoroutineContext;
import kotlinx.atomicfu.AtomicArray;
import kotlinx.atomicfu.AtomicFU_commonKt;
import kotlinx.coroutines.internal.Segment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SemaphoreSegment extends Segment {
    private final AtomicArray acquirers;

    public SemaphoreSegment(long j, SemaphoreSegment semaphoreSegment, int i) {
        super(j, semaphoreSegment, i);
        this.acquirers = AtomicFU_commonKt.atomicArrayOfNulls(SemaphoreKt.SEGMENT_SIZE);
    }

    public final boolean cas(int i, Object obj, Object obj2) {
        return getAcquirers().get(i).compareAndSet(obj, obj2);
    }

    public final Object get(int i) {
        return getAcquirers().get(i).getValue();
    }

    public final AtomicArray getAcquirers() {
        return this.acquirers;
    }

    public final Object getAndSet(int i, Object obj) {
        return getAcquirers().get(i).getAndSet(obj);
    }

    @Override // kotlinx.coroutines.internal.Segment
    public int getNumberOfSlots() {
        return SemaphoreKt.SEGMENT_SIZE;
    }

    @Override // kotlinx.coroutines.internal.Segment
    public void onCancellation(int i, Throwable th, CoroutineContext coroutineContext) {
        getAcquirers().get(i).setValue(SemaphoreKt.CANCELLED);
        onSlotCleaned();
    }

    public final void set(int i, Object obj) {
        getAcquirers().get(i).setValue(obj);
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.id + ", hashCode=" + hashCode() + "]";
    }
}
