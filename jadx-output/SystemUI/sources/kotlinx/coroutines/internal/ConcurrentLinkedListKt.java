package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlinx.atomicfu.AtomicRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ConcurrentLinkedListKt {
    private static final Symbol CLOSED = new Symbol("CLOSED");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.internal.ConcurrentLinkedListNode] */
    public static final <N extends ConcurrentLinkedListNode> N close(N n) {
        while (true) {
            Object nextOrClosed = n.getNextOrClosed();
            if (nextOrClosed == CLOSED) {
                break;
            }
            ?? r0 = (ConcurrentLinkedListNode) nextOrClosed;
            if (r0 != 0) {
                n = r0;
            } else if (n.markAsClosed()) {
                break;
            }
        }
        return n;
    }

    public static final <S extends Segment> Object findSegmentAndMoveForward(AtomicRef atomicRef, long j, S s, Function2 function2) {
        while (true) {
            Object objFindSegmentInternal = findSegmentInternal(s, j, function2);
            if (SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
                return objFindSegmentInternal;
            }
            Segment segmentM11163getSegmentimpl = SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
            while (true) {
                Segment segment = (Segment) atomicRef.getValue();
                if (segment.id >= segmentM11163getSegmentimpl.id) {
                    return objFindSegmentInternal;
                }
                if (!segmentM11163getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    break;
                }
                if (atomicRef.compareAndSet(segment, segmentM11163getSegmentimpl)) {
                    if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segment.remove();
                    }
                    return objFindSegmentInternal;
                }
                if (segmentM11163getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    segmentM11163getSegmentimpl.remove();
                }
            }
        }
    }

    public static final <S extends Segment> Object findSegmentInternal(S s, long j, Function2 function2) {
        while (true) {
            if (s.id >= j && !s.isRemoved()) {
                return SegmentOrClosed.m11162constructorimpl(s);
            }
            Object nextOrClosed = s.getNextOrClosed();
            Symbol symbol = CLOSED;
            if (nextOrClosed == symbol) {
                return SegmentOrClosed.m11162constructorimpl(symbol);
            }
            ConcurrentLinkedListNode concurrentLinkedListNode = (Segment) ((ConcurrentLinkedListNode) nextOrClosed);
            if (concurrentLinkedListNode == null) {
                concurrentLinkedListNode = (Segment) function2.invoke(Long.valueOf(s.id + 1), s);
                if (s.trySetNext(concurrentLinkedListNode)) {
                    if (s.isRemoved()) {
                        s.remove();
                    }
                }
            }
            s = concurrentLinkedListNode;
        }
    }

    public static final <S extends Segment> boolean moveForward(AtomicRef atomicRef, S s) {
        while (true) {
            Segment segment = (Segment) atomicRef.getValue();
            if (segment.id >= s.id) {
                return true;
            }
            if (!s.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                return false;
            }
            if (atomicRef.compareAndSet(segment, s)) {
                if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    segment.remove();
                }
                return true;
            }
            if (s.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                s.remove();
            }
        }
    }
}
