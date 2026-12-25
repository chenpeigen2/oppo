package kotlinx.coroutines.sync;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.selects.SelectInstance;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SemaphoreAndMutexImpl {
    private final AtomicInt _availablePermits;
    private final AtomicLong deqIdx = AtomicFU.atomic(0L);
    private final AtomicLong enqIdx = AtomicFU.atomic(0L);
    private final AtomicRef head;
    private final Function3 onCancellationRelease;
    public final int permits;
    private final AtomicRef tail;

    public SemaphoreAndMutexImpl(int i, int i2) {
        this.permits = i;
        if (i <= 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i2 < 0 || i2 > i) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head = AtomicFU.atomic(semaphoreSegment);
        this.tail = AtomicFU.atomic(semaphoreSegment);
        this._availablePermits = AtomicFU.atomic(i - i2);
        SemaphoreAndMutexImpl$$ExternalSyntheticLambda0 semaphoreAndMutexImpl$$ExternalSyntheticLambda0 = new SemaphoreAndMutexImpl$$ExternalSyntheticLambda0();
        semaphoreAndMutexImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onCancellationRelease = semaphoreAndMutexImpl$$ExternalSyntheticLambda0;
    }

    public final Object acquire(Continuation continuation) {
        int andDecrement;
        do {
            andDecrement = this._availablePermits.getAndDecrement();
        } while (andDecrement > this.permits);
        if (andDecrement > 0) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        try {
            if (!addAcquireToQueue(orCreateCancellableContinuation)) {
                acquire((CancellableContinuation) orCreateCancellableContinuation);
            }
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

    public final boolean addAcquireToQueue(Waiter waiter) {
        Object objFindSegmentInternal;
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) this.tail.getValue();
        long andIncrement = this.enqIdx.getAndIncrement();
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        AtomicRef atomicRef = this.tail;
        long j = andIncrement / SemaphoreKt.SEGMENT_SIZE;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(semaphoreSegment, j, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM11163getSegmentimpl = SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.getValue();
                    if (segment.id >= segmentM11163getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM11163getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (atomicRef.compareAndSet(segment, segmentM11163getSegmentimpl)) {
                        if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment.remove();
                        }
                    } else if (segmentM11163getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segmentM11163getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
        int i = (int) (andIncrement % SemaphoreKt.SEGMENT_SIZE);
        if (semaphoreSegment2.getAcquirers().get(i).compareAndSet(null, waiter)) {
            waiter.invokeOnCancellation(semaphoreSegment2, i);
            return true;
        }
        if (semaphoreSegment2.getAcquirers().get(i).compareAndSet(SemaphoreKt.PERMIT, SemaphoreKt.TAKEN)) {
            if (waiter instanceof CancellableContinuation) {
                ((CancellableContinuation) waiter).resume((CancellableContinuation) Unit.INSTANCE, this.onCancellationRelease);
            } else if (waiter instanceof SelectInstance) {
                ((SelectInstance) waiter).selectInRegistrationPhase(Unit.INSTANCE);
            } else {
                JobSupport$$ExternalSyntheticBUOutline0.m(waiter, "unexpected: ");
            }
            return true;
        }
        return false;
    }

    public final int getAvailablePermits() {
        return Math.max(this._availablePermits.getValue(), 0);
    }

    public final void onAcquireRegFunction(SelectInstance selectInstance, Object obj) {
        while (true) {
            int andDecrement = this._availablePermits.getAndDecrement();
            if (andDecrement <= this.permits) {
                if (andDecrement > 0) {
                    selectInstance.selectInRegistrationPhase(Unit.INSTANCE);
                    return;
                } else if (addAcquireToQueue((Waiter) selectInstance)) {
                    return;
                }
            }
        }
    }

    public final void release() {
        int value;
        Object objFindSegmentInternal;
        boolean zTrySelect;
        do {
            int andIncrement = this._availablePermits.getAndIncrement();
            int i = this.permits;
            if (andIncrement >= i) {
                do {
                    value = this._availablePermits.getValue();
                    if (value <= i) {
                        break;
                    }
                } while (!this._availablePermits.compareAndSet(value, i));
                Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "The number of released permits cannot be greater than "));
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            SemaphoreSegment semaphoreSegment = (SemaphoreSegment) this.head.getValue();
            long andIncrement2 = this.deqIdx.getAndIncrement();
            long j = andIncrement2 / SemaphoreKt.SEGMENT_SIZE;
            SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
            AtomicRef atomicRef = this.head;
            while (true) {
                objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(semaphoreSegment, j, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
                    break;
                }
                Segment segmentM11163getSegmentimpl = SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.getValue();
                    if (segment.id >= segmentM11163getSegmentimpl.id) {
                        break;
                    }
                    if (!segmentM11163getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (atomicRef.compareAndSet(segment, segmentM11163getSegmentimpl)) {
                        if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment.remove();
                        }
                    } else if (segmentM11163getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segmentM11163getSegmentimpl.remove();
                    }
                }
            }
            SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
            semaphoreSegment2.cleanPrev();
            zTrySelect = false;
            zTrySelect = false;
            zTrySelect = false;
            if (semaphoreSegment2.id <= j) {
                int i2 = (int) (andIncrement2 % SemaphoreKt.SEGMENT_SIZE);
                Object andSet = semaphoreSegment2.getAcquirers().get(i2).getAndSet(SemaphoreKt.PERMIT);
                if (andSet == null) {
                    int i3 = SemaphoreKt.MAX_SPIN_CYCLES;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (semaphoreSegment2.getAcquirers().get(i2).getValue() == SemaphoreKt.TAKEN) {
                            zTrySelect = true;
                            break;
                        }
                    }
                    zTrySelect = !semaphoreSegment2.getAcquirers().get(i2).compareAndSet(SemaphoreKt.PERMIT, SemaphoreKt.BROKEN);
                } else if (andSet != SemaphoreKt.CANCELLED) {
                    if (andSet instanceof CancellableContinuation) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                        Object objTryResume = cancellableContinuation.tryResume(Unit.INSTANCE, null, this.onCancellationRelease);
                        if (objTryResume != null) {
                            cancellableContinuation.completeResume(objTryResume);
                            zTrySelect = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof SelectInstance)) {
                            Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(andSet, "unexpected: "));
                            return;
                        }
                        zTrySelect = ((SelectInstance) andSet).trySelect(this, Unit.INSTANCE);
                    }
                }
            }
        } while (!zTrySelect);
    }

    public final boolean tryAcquire() {
        int value;
        while (true) {
            int value2 = this._availablePermits.getValue();
            int i = this.permits;
            if (value2 > i) {
                do {
                    value = this._availablePermits.getValue();
                    if (value > i) {
                    }
                } while (!this._availablePermits.compareAndSet(value, i));
            } else {
                if (value2 <= 0) {
                    return false;
                }
                if (this._availablePermits.compareAndSet(value2, value2 - 1)) {
                    return true;
                }
            }
        }
    }

    public final void acquire(CancellableContinuation cancellableContinuation) {
        while (true) {
            int andDecrement = this._availablePermits.getAndDecrement();
            if (andDecrement <= this.permits) {
                if (andDecrement > 0) {
                    cancellableContinuation.resume((CancellableContinuation) Unit.INSTANCE, this.onCancellationRelease);
                    return;
                } else if (addAcquireToQueue((Waiter) cancellableContinuation)) {
                    return;
                }
            }
        }
    }
}
