package okio;

import com.oplus.transition.OplusAnimationController;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SegmentPool {
    public static final int HASH_BUCKET_COUNT;
    public static final SegmentPool INSTANCE = new SegmentPool();
    private static final Segment LOCK = new Segment(new byte[0], 0, 0, false, false);
    private static final AtomicReference<Segment>[] hashBuckets;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        HASH_BUCKET_COUNT = iHighestOneBit;
        AtomicReference<Segment>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        hashBuckets = atomicReferenceArr;
    }

    public static AtomicReference firstRef() {
        return hashBuckets[(int) (Thread.currentThread().getId() & (HASH_BUCKET_COUNT - 1))];
    }

    public static final void recycle(Segment segment) {
        if (segment.next != null || segment.prev != null) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return;
        }
        if (segment.shared) {
            return;
        }
        INSTANCE.getClass();
        AtomicReference atomicReferenceFirstRef = firstRef();
        Segment segment2 = LOCK;
        Segment segment3 = (Segment) atomicReferenceFirstRef.getAndSet(segment2);
        if (segment3 == segment2) {
            return;
        }
        int i = segment3 != null ? segment3.limit : 0;
        if (i >= 65536) {
            atomicReferenceFirstRef.set(segment3);
            return;
        }
        segment.next = segment3;
        segment.pos = 0;
        segment.limit = i + 8192;
        atomicReferenceFirstRef.set(segment);
    }

    public static final Segment take() {
        INSTANCE.getClass();
        AtomicReference atomicReferenceFirstRef = firstRef();
        Segment segment = LOCK;
        Segment segment2 = (Segment) atomicReferenceFirstRef.getAndSet(segment);
        if (segment2 == segment) {
            return new Segment();
        }
        if (segment2 == null) {
            atomicReferenceFirstRef.set(null);
            return new Segment();
        }
        atomicReferenceFirstRef.set(segment2.next);
        segment2.next = null;
        segment2.limit = 0;
        return segment2;
    }

    public final int getByteCount() {
        Segment segment = (Segment) firstRef().get();
        if (segment == null) {
            return 0;
        }
        return segment.limit;
    }

    public final int getMAX_SIZE() {
        return OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
    }
}
