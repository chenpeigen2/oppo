package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IndexingSequence implements Sequence {
    private final Sequence sequence;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.IndexingSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public int index;
        public Iterator iterator;

        public final int getIndex() {
            return this.index;
        }

        public final Iterator<Object> getIterator() {
            return this.iterator;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.index;
            this.index = i + 1;
            if (i >= 0) {
                return new IndexedValue(i, this.iterator.next());
            }
            CollectionsKt__CollectionsKt.throwIndexOverflow();
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.index = i;
        }
    }

    public IndexingSequence(Sequence sequence) {
        this.sequence = sequence;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<IndexedValue> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.iterator = this.sequence.iterator();
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
