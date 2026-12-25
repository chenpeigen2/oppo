package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DropWhileSequence implements Sequence {
    private final Function1 predicate;
    private final Sequence sequence;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.DropWhileSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public int dropState;
        public Iterator iterator;
        public Object nextItem;
        public /* synthetic */ DropWhileSequence this$0;

        public final void drop$1() {
            while (this.iterator.hasNext()) {
                Object next = this.iterator.next();
                if (!((Boolean) this.this$0.predicate.invoke(next)).booleanValue()) {
                    this.nextItem = next;
                    this.dropState = 1;
                    return;
                }
            }
            this.dropState = 0;
        }

        public final int getDropState() {
            return this.dropState;
        }

        public final Iterator<Object> getIterator() {
            return this.iterator;
        }

        public final Object getNextItem() {
            return this.nextItem;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.dropState == -1) {
                drop$1();
            }
            return this.dropState == 1 || this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.dropState == -1) {
                drop$1();
            }
            if (this.dropState != 1) {
                return this.iterator.next();
            }
            Object obj = this.nextItem;
            this.nextItem = null;
            this.dropState = 0;
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setDropState(int i) {
            this.dropState = i;
        }

        public final void setNextItem(Object obj) {
            this.nextItem = obj;
        }
    }

    public DropWhileSequence(Sequence sequence, Function1 function1) {
        this.sequence = sequence;
        this.predicate = function1;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Object> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.iterator = this.sequence.iterator();
        anonymousClass1.dropState = -1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
